package com.example.apptotests.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "people")
data class PersonEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val firstName: String,
    val lastName: String,
    val birthDate: String,   // prosto: "YYYY-MM-DD" (bez komplikacji)
    val phone: String,
    val email: String,
    val address: String
)