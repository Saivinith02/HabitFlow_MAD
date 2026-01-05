package uk.ac.tees.mad.s3518118.data.notification

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import uk.ac.tees.mad.s3518118.data.repository.HabitRepository
import uk.ac.tees.mad.s3518118.data.repository.NotificationRepository
import kotlinx.coroutines.flow.first

@HiltWorker
class DailyReminderWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val habitRepository: HabitRepository,
    private val notificationRepository: NotificationRepository
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val habits = habitRepository.getHabits().first()

            habits.forEach { habit ->
                val isCheckedIn = habitRepository.isHabitCheckedInToday(habit.habitId)
                if (!isCheckedIn && habit.reminderEnabled) {
                    notificationRepository.sendLocalNotification(
                        habitName = habit.name,
                        habitId = habit.habitId
                    )
                }
            }

            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}