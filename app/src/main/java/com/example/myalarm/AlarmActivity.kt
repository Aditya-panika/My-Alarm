package com.example.myalarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.Ringtone
import android.media.RingtoneManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class AlarmActivity : AppCompatActivity() {

    companion object {
        private var ringtone: Ringtone? = null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alarm)


        if (ringtone == null) {
            val ringtoneUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
            ringtone = RingtoneManager.getRingtone(applicationContext, ringtoneUri)
        }
        ringtone?.play()

        val tvTime: TextView = findViewById(R.id.tvAlarmRingingTime)
        val btnSnooze: Button = findViewById(R.id.btnSnooze)
        val btnDismiss: Button = findViewById(R.id.btnDismiss)

        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        tvTime.text = sdf.format(Date())

        btnDismiss.setOnClickListener {
            ringtone?.stop()
            ringtone = null
            finish()
        }

        btnSnooze.setOnClickListener {
            ringtone?.stop()
            ringtone = null
            val alarmId = intent.getIntExtra("ALARM_ID", -1)
            if (alarmId != -1) {
                snoozeAlarm(alarmId)
            }
            finish()
        }
    }

    private fun snoozeAlarm(alarmId: Int) {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, AlarmReceiver::class.java).apply {
            putExtra("ALARM_ID", alarmId)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            this, alarmId, intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val snoozeTime = System.currentTimeMillis() + 10 * 60 * 1000
        alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, snoozeTime, pendingIntent)
    }
}
