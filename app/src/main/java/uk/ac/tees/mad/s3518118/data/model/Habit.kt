package uk.ac.tees.mad.s3518118.data.model

import com.google.firebase.firestore.PropertyName
import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class Habit(
    @PropertyName("habitId")
    val habitId: String = "",

    @PropertyName("userId")
    val userId: String = "",

    @PropertyName("name")
    val name: String = "",

    @PropertyName("description")
    val description: String = "",

    @PropertyName("category")
    val category: HabitCategory = HabitCategory.OTHER,

    @PropertyName("frequency")
    val frequency: HabitFrequency = HabitFrequency.DAILY,

    @PropertyName("reminderTime")
    val reminderTime: String? = null,

    @PropertyName("reminderEnabled")
    val reminderEnabled: Boolean = true,

    @PropertyName("color")
    val color: String = "#4CAF50",

    @PropertyName("icon")
    val icon: String = "star",

    @PropertyName("currentStreak")
    val currentStreak: Int = 0,

    @PropertyName("longestStreak")
    val longestStreak: Int = 0,

    @PropertyName("totalCompletions")
    val totalCompletions: Int = 0,

    @PropertyName("isActive")
    val isActive: Boolean = true,

    @PropertyName("locationTrackingEnabled")
    val locationTrackingEnabled: Boolean = false,

    @PropertyName("targetLatitude")
    val targetLatitude: Double? = null,

    @PropertyName("targetLongitude")
    val targetLongitude: Double? = null,

    @PropertyName("locationRadius")
    val locationRadius: Int = 100,

    @PropertyName("locationName")
    val locationName: String? = null,

    @PropertyName("motionTrackingEnabled")
    val motionTrackingEnabled: Boolean = false,

    @PropertyName("targetSteps")
    val targetSteps: Int? = null,

    @PropertyName("targetDistance")
    val targetDistance: Double? = null,

    @PropertyName("activityType")
    val activityType: ActivityType = ActivityType.NONE,

    @ServerTimestamp
    @PropertyName("createdAt")
    val createdAt: Date? = null
)

enum class HabitCategory {
    HEALTH, FITNESS, PRODUCTIVITY, LEARNING, MINDFULNESS, FINANCE, SOCIAL, OTHER;

    val displayName: String
        get() = when (this) {
            HEALTH -> "Health"
            FITNESS -> "Fitness"
            PRODUCTIVITY -> "Productivity"
            LEARNING -> "Learning"
            MINDFULNESS -> "Mindfulness"
            FINANCE -> "Finance"
            SOCIAL -> "Social"
            OTHER -> "Other"
        }

    companion object {
        fun fromString(value: String): HabitCategory =
            values().find { it.name.equals(value, ignoreCase = true) } ?: OTHER
    }
}

enum class HabitFrequency {
    DAILY, WEEKLY;

    val displayName: String
        get() = when (this) {
            DAILY -> "Daily"
            WEEKLY -> "Weekly"
        }

    companion object {
        fun fromString(value: String): HabitFrequency =
            values().find { it.name.equals(value, ignoreCase = true) } ?: DAILY
    }
}

enum class ActivityType {
    NONE, WALKING, RUNNING, CYCLING, STILL;

    val displayName: String
        get() = when (this) {
            NONE -> "None"
            WALKING -> "Walking"
            RUNNING -> "Running"
            CYCLING -> "Cycling"
            STILL -> "Still"
        }

    companion object {
        fun fromString(value: String): ActivityType =
            values().find { it.name.equals(value, ignoreCase = true) } ?: NONE
    }
}