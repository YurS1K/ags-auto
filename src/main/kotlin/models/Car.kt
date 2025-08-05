package ags.auto.software.models

import java.time.Year
import java.util.UUID

class Car(
    val id: UUID,
    val vin: String,
    val model: String,
    val year: Year,
    val plate: String,
)
