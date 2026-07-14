package com.example.voicetimetable

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.speech.tts.TextToSpeech
import androidx.core.app.NotificationCompat
import java.util.Locale

class AlarmReceiver : BroadcastReceiver() {

    private var tts: TextToSpeech? = null

    override fun onReceive(context: Context, intent: Intent) {
        val taskName = intent.getStringExtra("TASK_NAME") ?: "Time for study!"

        // ၁။ ဖုန်း Screen ပေါ်မှာ Notification ပြသပေးခြင်း
        showNotification(context, taskName)

        // ၂။ Text To Speech အသံထွက်ပြောပေးခြင်း
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale.US
                tts?.speak(taskName, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }
    }

    private fun showNotification(context: Context, message: String) {
        val channelId = "timetable_notifications"
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Android Oreo (8.0) နှင့်အထက်အတွက် Channel ဆောက်ပေးရန်
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Timetable Reminder",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Shows alarms for Voice Timetable App"
            }
            notificationManager.createNotificationChannel(channel)
        }

        // Notification နှိပ်လိုက်ရင် App ပွင့်လာစေမည့် Intent
        val notificationIntent = Intent(context, MainActivity::class.java)
        val flags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        } else {
            PendingIntent.FLAG_UPDATE_CURRENT
        }
        val pendingIntent = PendingIntent.getActivity(context, 0, notificationIntent, flags)

        // Notification တည်ဆောက်ခြင်း
        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm) // ပြသမည့်ပုံစံ Icon
            .setContentTitle("အချိန်ဇယား သတိပေးချက်")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent) // နှိပ်ရင် App ပွင့်မယ်
            .setAutoCancel(true) // နှိပ်ပြီးရင် စာတန်းအလိုလိုပျောက်သွားမယ်

        notificationManager.notify(1001, builder.build())
    }
}