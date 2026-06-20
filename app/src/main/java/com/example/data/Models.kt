package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "lawyers")
data class LawyerEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val specialty: String,
    val fees: Double,
    val rating: Double,
    val reviewCount: Int,
    val experienceYears: Int,
    val location: String, // e.g. "Downtown Legal Center" or "West District"
    val bio: String,
    val phone: String,
    val email: String,
    val isVerified: Boolean = true,
    val isSaved: Boolean = false,
    val availableDays: String? = null,
    val availableTimes: String? = null
) : Serializable

@Entity(tableName = "consultations")
data class ConsultationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val lawyerId: Int,
    val lawyerName: String,
    val lawyerSpecialty: String,
    val appointmentDate: String,
    val appointmentTime: String,
    val notes: String,
    val status: String = "Scheduled", // "Scheduled", "Completed", "Cancelled"
    val feePaid: Double,
    val timestamp: Long = System.currentTimeMillis()
) : Serializable
