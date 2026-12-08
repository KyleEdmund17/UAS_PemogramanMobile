package com.example.uas.model

import java.util.UUID

enum class MedicineStatus(val label: String) {
    MISSED("Missed"),
    UPCOMING("Upcoming"),
    INTAKE("Intake")
}

data class Medicine(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val time: String,
    val status: MedicineStatus = MedicineStatus.INTAKE,
    val isTaken: Boolean = false
)
