package com.example.proyecto_room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reminders")
data class Reminder(
    @PrimaryKey(autoGenerate = true)
    val id: Int=0,
    val text: String,
    val isCompleted: Boolean
)
//@Entity(tableName = "reminders"): aasigna el nombre de la tabla
//@PrimaryKey(autoGenerate = true):Le dice a Room que id es la clave principal y que debe generar un número único para cada nuevo recordatorio.
