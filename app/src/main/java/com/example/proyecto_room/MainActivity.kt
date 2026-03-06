package com.example.proyecto_room
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: ReminderViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val database = ReminderDatabase.getDatabase(this)
        val dao = database.reminderDao()

        val factory = ReminderViewModel.ReminderViewModelFactory(dao)
        viewModel = ViewModelProvider(this, factory)[ReminderViewModel::class.java]

        val etReminder = findViewById<EditText>(R.id.etReminder)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val tvReminders = findViewById<TextView>(R.id.tvReminders)

        btnSave.setOnClickListener {
            val text = etReminder.text.toString().trim()
            if (text.isNotEmpty()) {
                viewModel.insert(Reminder(text = text, isCompleted = false))
                etReminder.text.clear()
            }
        }

        viewModel.allReminders.observe(this) { reminders ->
            val displayText = reminders.joinToString("\n") { r ->
                "- ${r.text} (${if (r.isCompleted) "Completado" else "Pendiente"})"
            }
            tvReminders.text = displayText
        }
    }
}