package uk.ac.tees.mad.s3518118.data.repository

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import uk.ac.tees.mad.s3518118.data.model.*
import java.time.LocalDate
import java.time.YearMonth
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HabitRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth
) {
    private val userId: String get() = auth.currentUser?.uid ?: ""

    fun getHabits(): Flow<List<Habit>> = callbackFlow {
        val currentUserId = userId

        if (currentUserId.isEmpty()) {
            trySend(emptyList())
            close()
            return@callbackFlow
        }

        val listener = firestore.collection("habits")
            .whereEqualTo("userId", currentUserId)
            .whereEqualTo("isActive", true)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val habits = snapshot?.documents?.mapNotNull { doc ->
                    try {
                        parseHabitFromDocument(doc)
                    } catch (e: Exception) {
                        null
                    }
                }?.sortedByDescending { it.createdAt } ?: emptyList()

                trySend(habits)
            }

        awaitClose { listener.remove() }
    }

    suspend fun getHabitById(habitId: String): Habit? {
        return try {
            val doc = firestore.collection("habits").document(habitId).get().await()
            parseHabitFromDocument(doc)
        } catch (e: Exception) {
            null
        }
    }

    suspend fun createHabit(habit: Habit): Result<Unit> {
        return try {
            val currentUserId = userId
            if (currentUserId.isEmpty()) {
                return Result.failure(Exception("User not logged in"))
            }

            val habitId = UUID.randomUUID().toString()

            val habitData = buildHabitMap(habit, habitId, currentUserId)
            firestore.collection("habits").document(habitId).set(habitData).await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateHabit(habit: Habit): Result<Unit> {
        return try {
            val habitData = buildHabitMap(habit, habit.habitId, habit.userId)
            firestore.collection("habits").document(habit.habitId).set(habitData).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteHabit(habitId: String): Result<Unit> {
        return try {
            firestore.collection("habits").document(habitId).update("isActive", false).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun checkInHabit(habitId: String): Result<Unit> {
        return checkInHabitWithLocation(habitId, null, null, null, null, null, null, null)
    }

    suspend fun checkInHabitWithLocation(
        habitId: String,
        latitude: Double?,
        longitude: Double?,
        locationName: String?,
        steps: Int?,
        distance: Double?,
        duration: Long?,
        activityType: String?
    ): Result<Unit> {
        return try {
            val today = LocalDate.now().toString()

            val existing = firestore.collection("checkIns")
                .whereEqualTo("habitId", habitId)
                .whereEqualTo("date", today)
                .get().await()

            if (!existing.isEmpty) {
                return Result.failure(Exception("Already checked in today"))
            }

            val checkIn = CheckIn(
                checkInId = UUID.randomUUID().toString(),
                habitId = habitId,
                userId = userId,
                date = today,
                timestamp = System.currentTimeMillis(),
                latitude = latitude,
                longitude = longitude,
                locationName = locationName,
                steps = steps,
                distance = distance,
                duration = duration,
                activityType = activityType
            )
            firestore.collection("checkIns").document(checkIn.checkInId).set(checkIn).await()

            val habit = getHabitById(habitId) ?: return Result.failure(Exception("Habit not found"))
            val updated = habit.copy(
                currentStreak = habit.currentStreak + 1,
                longestStreak = maxOf(habit.longestStreak, habit.currentStreak + 1),
                totalCompletions = habit.totalCompletions + 1
            )
            updateHabit(updated)

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun isHabitCheckedInToday(habitId: String): Boolean {
        return try {
            val today = LocalDate.now().toString()
            val result = firestore.collection("checkIns")
                .whereEqualTo("habitId", habitId)
                .whereEqualTo("date", today)
                .get().await()
            !result.isEmpty
        } catch (e: Exception) {
            false
        }
    }

    fun getCheckInsForHabit(habitId: String): Flow<List<CheckIn>> = callbackFlow {
        val listener = firestore.collection("checkIns")
            .whereEqualTo("habitId", habitId)
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val checkIns = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(CheckIn::class.java)?.copy(checkInId = doc.id)
                } ?: emptyList()
                trySend(checkIns)
            }
        awaitClose { listener.remove() }
    }

    suspend fun getCheckInsForMonth(yearMonth: YearMonth): Map<LocalDate, Int> {
        return try {
            val currentUserId = userId
            if (currentUserId.isEmpty()) return emptyMap()

            val startDate = yearMonth.atDay(1).toString()
            val endDate = yearMonth.atEndOfMonth().toString()

            val result = firestore.collection("checkIns")
                .whereEqualTo("userId", currentUserId)
                .whereGreaterThanOrEqualTo("date", startDate)
                .whereLessThanOrEqualTo("date", endDate)
                .get().await()

            result.documents
                .mapNotNull { it.getString("date") }
                .mapNotNull { dateStr ->
                    try {
                        LocalDate.parse(dateStr)
                    } catch (e: Exception) {
                        null
                    }
                }
                .groupBy { it }
                .mapValues { it.value.size }
        } catch (e: Exception) {
            emptyMap()
        }
    }

    suspend fun getCheckInsForDate(date: LocalDate): List<CheckIn> {
        return try {
            val currentUserId = userId
            if (currentUserId.isEmpty()) return emptyList()

            val dateStr = date.toString()
            val result = firestore.collection("checkIns")
                .whereEqualTo("userId", currentUserId)
                .whereEqualTo("date", dateStr)
                .get().await()

            result.documents.mapNotNull { doc ->
                doc.toObject(CheckIn::class.java)?.copy(checkInId = doc.id)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getCheckInsForLastWeek(): Map<LocalDate, Int> {
        return try {
            val currentUserId = userId
            if (currentUserId.isEmpty()) return emptyMap()

            val today = LocalDate.now()
            val sevenDaysAgo = today.minusDays(6)

            val result = firestore.collection("checkIns")
                .whereEqualTo("userId", currentUserId)
                .whereGreaterThanOrEqualTo("date", sevenDaysAgo.toString())
                .whereLessThanOrEqualTo("date", today.toString())
                .get().await()

            result.documents
                .mapNotNull { it.getString("date") }
                .mapNotNull { dateStr ->
                    try {
                        LocalDate.parse(dateStr)
                    } catch (e: Exception) {
                        null
                    }
                }
                .groupBy { it }
                .mapValues { it.value.size }
        } catch (e: Exception) {
            emptyMap()
        }
    }

    suspend fun getCheckInsForHabitInRange(habitId: String, startDate: LocalDate, endDate: LocalDate): List<CheckIn> {
        return try {
            val result = firestore.collection("checkIns")
                .whereEqualTo("habitId", habitId)
                .whereGreaterThanOrEqualTo("date", startDate.toString())
                .whereLessThanOrEqualTo("date", endDate.toString())
                .orderBy("date", Query.Direction.ASCENDING)
                .get().await()

            result.documents.mapNotNull { doc ->
                doc.toObject(CheckIn::class.java)?.copy(checkInId = doc.id)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getLocationBasedHabits(): List<Habit> {
        return try {
            val currentUserId = userId
            if (currentUserId.isEmpty()) return emptyList()

            val result = firestore.collection("habits")
                .whereEqualTo("userId", currentUserId)
                .whereEqualTo("isActive", true)
                .whereEqualTo("locationTrackingEnabled", true)
                .get().await()

            result.documents.mapNotNull { doc ->
                try {
                    parseHabitFromDocument(doc)
                } catch (e: Exception) {
                    null
                }
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getMotionBasedHabits(): List<Habit> {
        return try {
            val currentUserId = userId
            if (currentUserId.isEmpty()) return emptyList()

            val result = firestore.collection("habits")
                .whereEqualTo("userId", currentUserId)
                .whereEqualTo("isActive", true)
                .whereEqualTo("motionTrackingEnabled", true)
                .get().await()

            result.documents.mapNotNull { doc ->
                try {
                    parseHabitFromDocument(doc)
                } catch (e: Exception) {
                    null
                }
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun parseHabitFromDocument(doc: com.google.firebase.firestore.DocumentSnapshot): Habit? {
        val data = doc.data ?: return null

        val createdAtValue = data["createdAt"]
        val createdAtDate = when (createdAtValue) {
            is com.google.firebase.Timestamp -> createdAtValue.toDate()
            is Long -> java.util.Date(createdAtValue)
            is Number -> java.util.Date(createdAtValue.toLong())
            else -> null
        }

        return Habit(
            habitId = doc.id,
            userId = data["userId"] as? String ?: "",
            name = data["name"] as? String ?: "",
            description = data["description"] as? String ?: "",
            category = HabitCategory.fromString(data["category"] as? String ?: "OTHER"),
            frequency = HabitFrequency.fromString(data["frequency"] as? String ?: "DAILY"),
            reminderTime = data["reminderTime"] as? String,
            reminderEnabled = data["reminderEnabled"] as? Boolean ?: true,
            color = data["color"] as? String ?: "#4CAF50",
            icon = data["icon"] as? String ?: "star",
            createdAt = createdAtDate,
            currentStreak = (data["currentStreak"] as? Long)?.toInt() ?: 0,
            longestStreak = (data["longestStreak"] as? Long)?.toInt() ?: 0,
            totalCompletions = (data["totalCompletions"] as? Long)?.toInt() ?: 0,
            isActive = data["isActive"] as? Boolean ?: true,
            locationTrackingEnabled = data["locationTrackingEnabled"] as? Boolean ?: false,
            targetLatitude = data["targetLatitude"] as? Double,
            targetLongitude = data["targetLongitude"] as? Double,
            locationRadius = (data["locationRadius"] as? Long)?.toInt() ?: 100,
            locationName = data["locationName"] as? String,
            motionTrackingEnabled = data["motionTrackingEnabled"] as? Boolean ?: false,
            targetSteps = (data["targetSteps"] as? Long)?.toInt(),
            targetDistance = data["targetDistance"] as? Double,
            activityType = ActivityType.fromString(data["activityType"] as? String ?: "NONE")
        )
    }

    private fun buildHabitMap(habit: Habit, habitId: String, userId: String): Map<String, Any?> {
        return mapOf(
            "habitId" to habitId,
            "userId" to userId,
            "name" to habit.name,
            "description" to habit.description,
            "category" to habit.category.name,
            "frequency" to habit.frequency.name,
            "reminderTime" to habit.reminderTime,
            "reminderEnabled" to habit.reminderEnabled,
            "color" to habit.color,
            "icon" to habit.icon,
            "createdAt" to (habit.createdAt?.let { com.google.firebase.Timestamp(it) } ?: com.google.firebase.Timestamp.now()),
            "currentStreak" to habit.currentStreak,
            "longestStreak" to habit.longestStreak,
            "totalCompletions" to habit.totalCompletions,
            "isActive" to habit.isActive,
            "locationTrackingEnabled" to habit.locationTrackingEnabled,
            "targetLatitude" to habit.targetLatitude,
            "targetLongitude" to habit.targetLongitude,
            "locationRadius" to habit.locationRadius,
            "locationName" to habit.locationName,
            "motionTrackingEnabled" to habit.motionTrackingEnabled,
            "targetSteps" to habit.targetSteps,
            "targetDistance" to habit.targetDistance,
            "activityType" to habit.activityType.name
        )
    }
}