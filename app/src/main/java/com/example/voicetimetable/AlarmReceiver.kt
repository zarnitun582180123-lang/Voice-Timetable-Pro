package com.example.voicetimetable

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.speech.tts.TextToSpeech
import android.widget.Toast
import java.util.Calendar
import java.util.Locale

class AlarmReceiver : BroadcastReceiver() {

    companion object {
        private var tts: TextToSpeech? = null
        private var isTtsInitialized = false
        private var pendingText: String? = null
    }

    override fun onReceive(context: Context, intent: Intent) {
        val taskName = intent.getStringExtra("TASK_NAME") ?: "It is time for your class"

        // နောက်တစ်ပတ်အတွက် Alarm အသစ် ထပ်စိုက်ရန် Data များ ယူခြင်း
        val dayOfWeek = intent.getIntExtra("DAY_OF_WEEK", -1)
        val hour = intent.getIntExtra("HOUR", -1)
        val minute = intent.getIntExtra("MINUTE", -1)

        Toast.makeText(context, "Timetable Alert: $taskName", Toast.LENGTH_LONG).show()

        // ၁။ အသံထွက်ခိုင်းခြင်းအပိုင်း
        val appContext = context.applicationContext
        if (tts == null) {
            pendingText = taskName
            tts = TextToSpeech(appContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    tts?.language = Locale.US
                    isTtsInitialized = true
                    pendingText?.let {
                        tts?.speak(it, TextToSpeech.QUEUE_FLUSH, null, "TimetableId")
                        pendingText = null
                    }
                }
            }
        } else {
            if (isTtsInitialized) {
                tts?.speak(taskName, TextToSpeech.QUEUE_FLUSH, null, "TimetableId")
            } else {
                pendingText = taskName
            }
        }

        // ၂။ အရေးကြီးဆုံးအပိုင်း - နောက်တစ်ပတ် (၇ ရက်အကြာ) အတွက် အလံပြန်စိုက်ခြင်း
        if (dayOfWeek != -1 && hour != -1 && minute != -1) {
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

            val nextCalendar = Calendar.getInstance().apply {
                set(Calendar.DAY_OF_WEEK, dayOfWeek)
                set(Calendar.HOUR_OF_DAY, hour)
                set(Calendar.MINUTE, minute)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
                // လက်ရှိအချိန်ထက် ၇ ရက် (နောက်တစ်ပတ်) ပေါင်းထည့်လိုက်တာပါ
                add(Calendar.WEEK_OF_YEAR, 1)
            }

            val nextIntent = Intent(context, AlarmReceiver::class.java).apply {
                putExtra("TASK_NAME", taskName)
                putExtra("DAY_OF_WEEK", dayOfWeek)
                putExtra("HOUR", hour)
                putExtra("MINUTE", minute)
            }

            val flags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            } else {
                PendingIntent.FLAG_UPDATE_CURRENT
            }
            val pendingIntent = PendingIntent.getBroadcast(context, dayOfWeek, nextIntent, flags)

            // ကွက်တိမြည်တဲ့ စနစ်နဲ့ပဲ နောက်တစ်ပတ်အတွက် ထပ်စွဲပေးလိုက်ခြင်း
            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                nextCalendar.timeInMillis,
                pendingIntent
            )
        }
    }
}