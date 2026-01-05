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
import java.time.YearMonth
import javax.inject.Inject

data class CalendarState(
    val currentMonth: YearMonth = YearMonth.now(),
    val daysInMonth: List<LocalDate> = emptyList(),
    val daysBeforeMonth: Int = 0,
    val completedDates: Set<LocalDate> = emptySet(),
    val selectedDate: LocalDate? = null,
    val completedHabitsForDate: Int = 0,
    val totalHabitsForDate: Int = 0,
    val isLoading: Boolean = false
)

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val habitRepository: HabitRepository
) : ViewModel() {

    private val _calendarState = MutableStateFlow(CalendarState())
    val calendarState: StateFlow<CalendarState> = _calendarState.asStateFlow()

    init {
        updateCalendar()
        observeHabits()
        loadCheckInsForMonth()
    }

    private fun observeHabits() {
        viewModelScope.launch {
            habitRepository.getHabits().collect { habits ->
                _calendarState.value = _calendarState.value.copy(
                    totalHabitsForDate = habits.size
                )
            }
        }
    }

    private fun updateCalendar() {
        val month = _calendarState.value.currentMonth
        val firstDayOfMonth = month.atDay(1)
        val daysInMonth = (1..month.lengthOfMonth()).map { month.atDay(it) }
        val daysBeforeMonth = firstDayOfMonth.dayOfWeek.value % 7

        _calendarState.value = _calendarState.value.copy(
            daysInMonth = daysInMonth,
            daysBeforeMonth = daysBeforeMonth
        )
    }

    private fun loadCheckInsForMonth() {
        viewModelScope.launch {
            _calendarState.value = _calendarState.value.copy(isLoading = true)

            try {
                val checkInsMap = habitRepository.getCheckInsForMonth(_calendarState.value.currentMonth)

                val completedDates = checkInsMap.keys.toSet()

                _calendarState.value = _calendarState.value.copy(
                    completedDates = completedDates,
                    isLoading = false
                )
            } catch (e: Exception) {
                _calendarState.value = _calendarState.value.copy(isLoading = false)
            }
        }
    }

    fun previousMonth() {
        val newMonth = _calendarState.value.currentMonth.minusMonths(1)
        _calendarState.value = _calendarState.value.copy(
            currentMonth = newMonth,
            selectedDate = null
        )
        updateCalendar()
        loadCheckInsForMonth()
    }

    fun nextMonth() {
        val newMonth = _calendarState.value.currentMonth.plusMonths(1)
        _calendarState.value = _calendarState.value.copy(
            currentMonth = newMonth,
            selectedDate = null
        )
        updateCalendar()
        loadCheckInsForMonth()
    }

    fun selectDate(date: LocalDate) {
        viewModelScope.launch {
            val checkIns = habitRepository.getCheckInsForDate(date)
            val completedCount = checkIns.size

            _calendarState.value = _calendarState.value.copy(
                selectedDate = date,
                completedHabitsForDate = completedCount
            )
        }
    }
}