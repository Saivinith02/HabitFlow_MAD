package uk.ac.tees.mad.s3518118.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uk.ac.tees.mad.s3518118.data.repository.AuthRepository
import uk.ac.tees.mad.s3518118.data.repository.HabitRepository
import uk.ac.tees.mad.s3518118.ui.screens.sprint5.Achievement
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

data class ProfileState(
    val displayName: String = "",
    val email: String = "",
    val memberSince: String = "",
    val totalHabits: Int = 0,
    val longestStreak: Int = 0,
    val totalCheckIns: Int = 0,
    val achievements: List<Achievement> = emptyList()
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val habitRepository: HabitRepository
) : ViewModel() {

    private val _profileState = MutableStateFlow(ProfileState())
    val profileState: StateFlow<ProfileState> = _profileState.asStateFlow()

    init {
        loadProfile()
    }

    private fun loadProfile() {
        viewModelScope.launch {
            val user = authRepository.currentUser
            user?.let {
                val dateFormat = SimpleDateFormat("MMM yyyy", Locale.getDefault())
                val memberSince = dateFormat.format(Date(it.metadata?.creationTimestamp ?: 0))
                
                _profileState.value = _profileState.value.copy(
                    displayName = it.displayName ?: "User",
                    email = it.email ?: "",
                    memberSince = memberSince
                )
            }
            
            habitRepository.getHabits().collect { habits ->
                val totalHabits = habits.size
                val longestStreak = habits.maxOfOrNull { it.longestStreak } ?: 0
                val totalCheckIns = habits.sumOf { it.totalCompletions }
                
                val achievements = listOf(
                    Achievement("🎯", "First Habit", "Create your first habit", totalHabits >= 1),
                    Achievement("🔥", "Week Warrior", "Maintain a 7-day streak", longestStreak >= 7),
                    Achievement("💪", "Habit Builder", "Create 5 habits", totalHabits >= 5),
                    Achievement("⭐", "Century Club", "100 total check-ins", totalCheckIns >= 100),
                    Achievement("👑", "Habit Master", "30-day streak on any habit", longestStreak >= 30),
                    Achievement("🏆", "Consistency King", "Check in 30 days in a row", false)
                )
                
                _profileState.value = _profileState.value.copy(
                    totalHabits = totalHabits,
                    longestStreak = longestStreak,
                    totalCheckIns = totalCheckIns,
                    achievements = achievements
                )
            }
        }
    }

    fun editProfile() {

    }

    fun shareProgress() {
    }

    fun exportData() {
    }
}
