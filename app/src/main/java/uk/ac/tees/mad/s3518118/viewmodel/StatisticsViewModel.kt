package uk.ac.tees.mad.s3518118.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uk.ac.tees.mad.s3518118.data.repository.HabitRepository
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

data class StatisticsState(
    val totalHabits: Int = 0,
    val activeStreak: Int = 0,
    val completionRate: Int = 0,
    val longestStreak: Int = 0,
    val totalCheckIns: Int = 0,
    val perfectDays: Int = 0,
    val weeklyData: List<Pair<String, Int>> = listOf(
        "Mon" to 0, "Tue" to 0, "Wed" to 0,
        "Thu" to 0, "Fri" to 0, "Sat" to 0, "Sun" to 0
    ),
    val categoryBreakdown: Map<String, Int> = emptyMap(),
    val isLoading: Boolean = false
)

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val habitRepository: HabitRepository
) : ViewModel() {

    private val _statsState = MutableStateFlow(StatisticsState())
    val statsState: StateFlow<StatisticsState> = _statsState.asStateFlow()

    init {
        observeStatistics()
        loadWeeklyData()
    }

    private fun observeStatistics() {
        viewModelScope.launch {
            _statsState.value = _statsState.value.copy(isLoading = true)

            habitRepository.getHabits().collect { habits ->
                val totalHabits = habits.size
                val activeStreak = habits.maxOfOrNull { it.currentStreak } ?: 0
                val longestStreak = habits.maxOfOrNull { it.longestStreak } ?: 0
                val totalCheckIns = habits.sumOf { it.totalCompletions }

                val completionRate = if (totalHabits > 0) {
                    val averageCompletions = habits.sumOf { it.totalCompletions } / totalHabits
                    (averageCompletions * 100 / 30).coerceAtMost(100)
                } else 0

                val perfectDays = (totalCheckIns / totalHabits.coerceAtLeast(1)).coerceAtMost(30)

                val categoryBreakdown = habits.groupBy { it.category.displayName }
                    .mapValues { it.value.size }

                _statsState.value = _statsState.value.copy(
                    totalHabits = totalHabits,
                    activeStreak = activeStreak,
                    completionRate = completionRate,
                    longestStreak = longestStreak,
                    totalCheckIns = totalCheckIns,
                    perfectDays = perfectDays,
                    categoryBreakdown = categoryBreakdown,
                    isLoading = false
                )
            }
        }
    }

    private fun loadWeeklyData() {
        viewModelScope.launch {
            try {
                val checkInsMap = habitRepository.getCheckInsForLastWeek()

                val today = LocalDate.now()
                val weeklyData = (0..6).map { daysAgo ->
                    val date = today.minusDays(6 - daysAgo.toLong())
                    val dayName = date.format(DateTimeFormatter.ofPattern("EEE"))
                    val count = checkInsMap[date] ?: 0
                    dayName to count
                }

                _statsState.value = _statsState.value.copy(
                    weeklyData = weeklyData
                )
            } catch (e: Exception) {
            }
        }
    }

    fun refresh() {
        loadWeeklyData()
    }
}