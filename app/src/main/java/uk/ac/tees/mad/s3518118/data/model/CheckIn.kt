package uk.ac.tees.mad.s3518118.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "check_ins")
data class CheckIn(
    @PrimaryKey
    val checkInId: String = "",
    val habitId: String = "",
    val userId: String = "",
    val date: String = LocalDate.now().toString(),
    val timestamp: Long = System.currentTimeMillis(),
    val notes: String = "",

    val latitude: Double? = null,
    val longitude: Double? = null,
    val locationName: String? = null,

    val steps: Int? = null,
    val distance: Double? = null,
    val duration: Long? = null,
    val activityType: String? = null
)