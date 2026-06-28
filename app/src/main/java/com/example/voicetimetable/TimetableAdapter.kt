package com.example.voicetimetable

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.Calendar

class TimetableAdapter(private var list: List<TimetableEntity>) :
    RecyclerView.Adapter<TimetableAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTaskName: TextView = view.findViewById(R.id.tvTaskName)
        val tvDateTime: TextView = view.findViewById(R.id.tvDateTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_timetable, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.tvTaskName.text = item.taskName

        // နေ့ရက် ID ကို စာသားပြန်ပြောင်းခြင်း
        val daysArray = arrayOf("Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday")
        val dayName = daysArray[item.dayOfWeek - 1]

        // အချိန်ကို Format ပုံစံလှလှလေးလုပ်ခြင်း (ဥပမာ - 09:05)
        val timeString = String.format("%02d:%02d", item.hour, item.minute)

        holder.tvDateTime.text = "Every $dayName at $timeString"
    }

    override fun getItemCount(): Int = list.size

    // Data အသစ်တွေဝင်လာရင် List ကို Update လုပ်ပေးမယ့် စနစ်
    fun updateData(newList: List<TimetableEntity>) {
        list = newList
        notifyDataSetChanged()
    }
}