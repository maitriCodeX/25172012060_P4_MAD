package com.example.a25172012060_p4_mad

import android.app.AlarmManager
import android.app.PendingIntent
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.card.MaterialCardView
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    lateinit var textAlarm: TextView
    lateinit var cardSetAlarm: MaterialCardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars =
                insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
        textAlarm = findViewById(R.id.txt1)
        cardSetAlarm = findViewById(R.id.cardSetAlarm)
        cardSetAlarm.visibility = View.GONE
        findViewById<Button>(R.id.btn1).setOnClickListener {
            showTimeDialog()
        }
        findViewById<Button>(R.id.btn2).setOnClickListener {
            cancelAlarm()
        }
    }

    private fun showTimeDialog() {
        val cldr = Calendar.getInstance()
        val h = cldr.get(Calendar.HOUR_OF_DAY)
        val m = cldr.get(Calendar.MINUTE)
        val picker = TimePickerDialog(
            this,
            { _, hourOfDay, minute ->
                val calendar = Calendar.getInstance()
                calendar.set(Calendar.HOUR_OF_DAY, hourOfDay)
                calendar.set(Calendar.MINUTE, minute)
                calendar.set(Calendar.SECOND, 0)
                calendar.set(Calendar.MILLISECOND, 0)
                if (calendar.timeInMillis <= System.currentTimeMillis()) {
                    calendar.add(Calendar.DAY_OF_YEAR, 1)
                }
                setAlarm(calendar.timeInMillis)
                cardSetAlarm.visibility = View.VISIBLE

                Toast.makeText(
                    this,
                    "Alarm Created",
                    Toast.LENGTH_SHORT
                ).show()

            },
            h,
            m,
            false
        )
        picker.show()
    }
    private fun setAlarm(timeInMillis: Long) {
        val alarmManager =
            getSystemService(Context.ALARM_SERVICE) as AlarmManager
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
            if (!alarmManager.canScheduleExactAlarms()) {
                Toast.makeText(
                    this,
                    "Please allow exact alarm permission",
                    Toast.LENGTH_LONG
                ).show()
                val intent = Intent(
                    Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM
                )
                startActivity(intent)
                return
            }
        }
        val intent = Intent(
            this,
            AlarmBroadcastReceiver::class.java
        )
        intent.putExtra(
            AlarmBroadcastReceiver.SERVICE_KEY,
            AlarmBroadcastReceiver.START_VAL
        )
        val pendingIntent = PendingIntent.getBroadcast(
            this,
            100,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            timeInMillis,
            pendingIntent
        )
    }
    private fun cancelAlarm() {
        val alarmManager =
            getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(
            this,
            AlarmBroadcastReceiver::class.java
        )
        intent.putExtra(
            AlarmBroadcastReceiver.SERVICE_KEY,
            AlarmBroadcastReceiver.START_VAL
        )
        val pendingIntent = PendingIntent.getBroadcast(
            this,
            100,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
        val stopIntent = Intent(
            this,
            AlarmBroadcastReceiver::class.java
        )
        stopIntent.putExtra(
            AlarmBroadcastReceiver.SERVICE_KEY,
            AlarmBroadcastReceiver.STOP_VAL
        )
        sendBroadcast(stopIntent)
        cardSetAlarm.visibility = View.GONE
        textAlarm.text = "No Alarm Set"
        Toast.makeText(
            this,
            "Alarm Cancelled",
            Toast.LENGTH_SHORT
        ).show()
    }
}