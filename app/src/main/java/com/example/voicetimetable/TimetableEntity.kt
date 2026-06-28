package com.example.voicetimetable

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "timetable_table")
data class TimetableEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,               // Auto တိုးသွားမယ့် ID (Alarm Request Code အဖြစ်ပါ သုံးမယ်)
    val taskName: String,          // ဘာသာရပ်/အလုပ်အမည်
    val dayOfWeek: Int,            // ဘယ်နေ့လဲ (Calendar.MONDAY စသည်ဖြင့်)
    val hour: Int,                 // နာရီ
    val minute: Int                // မိနစ်
)