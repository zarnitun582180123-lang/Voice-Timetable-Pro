package com.example.voicetimetable

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TimePicker
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    private lateinit var etTaskInput: EditText
    private lateinit var spDayPicker: Spinner
    private lateinit var timePicker: TimePicker
    private lateinit var btnSpeak: Button

    private lateinit var recyclerView: RecyclerView
    private lateinit var timetableAdapter: TimetableAdapter

    private val databaseDao by lazy { TimetableDao(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etTaskInput = findViewById(R.id.etTaskInput)
        spDayPicker = findViewById(R.id.spDayPicker)
        timePicker = findViewById(R.id.timePicker)
        btnSpeak = findViewById(R.id.btnSpeak)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        timetableAdapter = TimetableAdapter(emptyList())
        recyclerView.adapter = timetableAdapter

        val daysArray = arrayOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, daysArray)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spDayPicker.adapter = adapter

        loadTimetables()

        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager

        btnSpeak.setOnClickListener {
            val taskName = etTaskInput.text.toString()
            if (taskName.isEmpty()) {
                Toast.makeText(this, "ဘာသာရပ်အမည် အရင်ရိုက်ပါဦး", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                if (!alarmManager.canScheduleExactAlarms()) {
                    Toast.makeText(this, "ခွင့်ပြုချက် လိုအပ်ပါသည်", Toast.LENGTH_SHORT).show()
                    val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM)
                    startActivity(intent)
                    return@setOnClickListener
                }
            }

            val calendar = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, timePicker.hour)
                set(Calendar.MINUTE, timePicker.minute)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }

            val selectedDayPosition = spDayPicker.selectedItemPosition
            val dayOfWeek = when (selectedDayPosition) {
                0 -> Calendar.MONDAY
                1 -> Calendar.TUESDAY
                2 -> Calendar.WEDNESDAY
                3 -> Calendar.THURSDAY
                4 -> Calendar.FRIDAY
                5 -> Calendar.SATURDAY
                else -> Calendar.SUNDAY
            }
            calendar.set(Calendar.DAY_OF_WEEK, dayOfWeek)

            if (calendar.before(Calendar.getInstance())) {
                calendar.add(Calendar.WEEK_OF_YEAR, 1)
            }

            val timetableEntry = TimetableEntity(
                taskName = taskName,
                dayOfWeek = dayOfWeek,
                hour = timePicker.hour,
                minute = timePicker.minute
            )

            // Database ထဲ ထည့်တဲ့အပိုင်းကို ပိုမိုလုံခြုံအောင် ပြင်ဆင်ခြင်း
            lifecycleScope.launch(Dispatchers.IO) {
                try {
                    // ၁။ ဒေတာသွင်းပြီး ရလာတဲ့ ID ကို တန်းယူတယ်
                    val insertedIdLong = databaseDao.insertTimetable(timetableEntry)

                    // Request Code အတွက် စိတ်ချရမယ့် ID တစ်ခု ပုံသေတွက်ချက်ခြင်း
                    val alarmRequestCode = (insertedIdLong % Integer.MAX_VALUE).toInt()

                    // ၂။ UI ပိုင်းနဲ့ Alarm စိုက်တဲ့အပိုင်းကို Main Thread ပေါ်မှာပဲ သေချာလုပ်ပေးခြင်း
                    withContext(Dispatchers.Main) {
                        val intent = Intent(this@MainActivity, AlarmReceiver::class.java).apply {
                            putExtra("TASK_NAME", "It is time for $taskName")
                            putExtra("DAY_OF_WEEK", dayOfWeek)
                            putExtra("HOUR", timePicker.hour)
                            putExtra("MINUTE", timePicker.minute)
                        }

                        val flags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                        } else {
                            PendingIntent.FLAG_UPDATE_CURRENT
                        }

                        val pendingIntent = PendingIntent.getBroadcast(this@MainActivity, alarmRequestCode, intent, flags)

                        // Alarm စိုက်ခြင်း
                        alarmManager.setExactAndAllowWhileIdle(
                            AlarmManager.RTC_WAKEUP,
                            calendar.timeInMillis,
                            pendingIntent
                        )

                        val dayName = daysArray[selectedDayPosition]
                        Toast.makeText(this@MainActivity, "အပတ်စဉ် $dayName တိုင်း $taskName ကို သတ်မှတ်ပြီးပါပြီ", Toast.LENGTH_LONG).show()

                        etTaskInput.text.clear()

                        // စာရင်းဟောင်းကို ပြန်ဖွင့်ပြီး အသစ်ထည့်တာပြခြင်း
                        loadTimetables()
                    }
                } catch (e: Exception) {
                    // အကယ်၍ Background မှာ တစ်ခုခုမှားရင်တောင် App မကျဘဲ Toast နဲ့ ပြပေးမယ်
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }

    private fun loadTimetables() {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val list = databaseDao.getAllTimetables()
                withContext(Dispatchers.Main) {
                    timetableAdapter.updateData(list)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}