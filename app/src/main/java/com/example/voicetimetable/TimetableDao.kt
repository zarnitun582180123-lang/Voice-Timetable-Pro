package com.example.voicetimetable

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// Room Compiler မလိုဘဲ အလုပ်လုပ်မည့် လက်လုပ် Dao OpenHelper Class
class TimetableDao(context: Context) : SQLiteOpenHelper(context, "timetable_database", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        // Table ကို ကိုယ်တိုင် Query ထုတ်ပြီး ဆောက်ခိုင်းခြင်း
        db.execSQL("CREATE TABLE timetable_table (id INTEGER PRIMARY KEY AUTOINCREMENT, taskName TEXT, dayOfWeek INTEGER, hour INTEGER, minute INTEGER)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS timetable_table")
        onCreate(db)
    }

    // Data အသစ်သွင်းသည့် Function
    fun insertTimetable(timetable: TimetableEntity): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("taskName", timetable.taskName)
            put("dayOfWeek", timetable.dayOfWeek)
            put("hour", timetable.hour)
            put("minute", timetable.minute)
        }
        val id = db.insert("timetable_table", null, values)
        db.close()
        return id
    }

    // Data အကုန် ပြန်ထုတ်သည့် Function
    fun getAllTimetables(): List<TimetableEntity> {
        val list = ArrayList<TimetableEntity>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM timetable_table ORDER BY id DESC", null)

        if (cursor.moveToFirst()) {
            do {
                val item = TimetableEntity(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                    taskName = cursor.getString(cursor.getColumnIndexOrThrow("taskName")),
                    dayOfWeek = cursor.getInt(cursor.getColumnIndexOrThrow("dayOfWeek")),
                    hour = cursor.getInt(cursor.getColumnIndexOrThrow("hour")),
                    minute = cursor.getInt(cursor.getColumnIndexOrThrow("minute"))
                )
                list.add(item)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }
}