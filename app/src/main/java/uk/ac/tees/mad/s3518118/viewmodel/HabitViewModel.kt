package uk.ac.tees.mad.s3518118.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import uk.ac.tees.mad.s3518118.data.model.CheckIn
import uk.ac.tees.mad.s3518118.data.model.Habit
import uk.ac.tees.mad.s3518118.data.repository.HabitRepository
import javax.inject.Inject

@HiltViewModel
class HabitViewModel @Inject constructor(
    private val habitRepository: HabitRepository
) : ViewModel() {

    data class HabitState(
        val habits: List<Habit> = emptyList(),
        val selectedHabit: Habit? = null,
        val isLoading: Boolean = false,
        val error: String? = null,
        val successMessage: String? = null
    )

    private val _habitState = MutableStateFlow(HabitState())
    val habitState: StateFlow<HabitState> = _habitState.asStateFlow()

    private val _habitCheckIns = MutableStateFlow<List<CheckIn>>(emptyList())
    val habitCheckIns: StateFlow<List<CheckIn>> = _habitCheckIns.asStateFlow()

    init {
        observeHabits()
    }

    private fun observeHabits() {
        viewModelScope.launch {
            _habitState.value = _habitState.value.copy(isLoading = true)

            habitRepository.getHabits()
                .catch { e ->
                    _habitState.value = _habitState.value.copy(
                        isLoading = false,
                        error = "Failed to load habits: ${e.message}"
                    )
                }
                .collect { habits ->
                    _habitState.value = _habitState.value.copy(
                        habits = habits,
                        isLoading = false,
                        error = null
                    )
                }
        }
    }

    fun loadHabits() {
    }

    fun loadHabitById(habitId: String) {
        viewModelScope.launch {
            _habitState.value = _habitState.value.copy(isLoading = true)
            try {
                val habit = habitRepository.getHabitById(habitId)
                _habitState.value = _habitState.value.copy(
                    selectedHabit = habit,
                    isLoading = false
                )
            } catch (e: Exception) {
                _habitState.value = _habitState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load habit"
                )
            }
        }
    }

    fun loadCheckInsForHabit(habitId: String) {
        viewModelScope.launch {
            habitRepository.getCheckInsForHabit(habitId)
                .catch { e ->
                    // Handle error silently or log
                }
                .collect { checkIns ->
                    _habitCheckIns.value = checkIns
                }
        }
    }

    fun createHabit(habit: Habit) {
        viewModelScope.launch {
            _habitState.value = _habitState.value.copy(isLoading = true, error = null)
            val result = habitRepository.createHabit(habit)
            _habitState.value = if (result.isSuccess) {
                _habitState.value.copy(isLoading = false, successMessage = "Habit created!")
            } else {
                _habitState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Failed to create habit"
                )
            }
        }
    }

    fun updateHabit(habit: Habit) {
        viewModelScope.launch {
            _habitState.value = _habitState.value.copy(isLoading = true, error = null)
            val result = habitRepository.updateHabit(habit)
            _habitState.value = if (result.isSuccess) {
                _habitState.value.copy(isLoading = false, successMessage = "Habit updated!")
            } else {
                _habitState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Failed to update habit"
                )
            }
        }
    }

    fun deleteHabit(habitId: String) {
        viewModelScope.launch {
            _habitState.value = _habitState.value.copy(isLoading = true, error = null)
            val result = habitRepository.deleteHabit(habitId)
            _habitState.value = if (result.isSuccess) {
                _habitState.value.copy(isLoading = false, successMessage = "Habit deleted!")
            } else {
                _habitState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Failed to delete habit"
                )
            }
        }
    }

    fun checkInHabit(habitId: String) {
        viewModelScope.launch {
            val result = habitRepository.checkInHabit(habitId)
            _habitState.value = if (result.isSuccess) {
                _habitState.value.copy(successMessage = "Great job! Keep the streak going!")
            } else {
                _habitState.value.copy(
                    error = result.exceptionOrNull()?.message ?: "Failed to check in"
                )
            }
        }
    }

    suspend fun isHabitCheckedInToday(habitId: String): Boolean {
        return habitRepository.isHabitCheckedInToday(habitId)
    }

    fun clearError() {
        _habitState.value = _habitState.value.copy(error = null)
    }

    fun clearSuccessMessage() {
        _habitState.value = _habitState.value.copy(successMessage = null)
    }
}