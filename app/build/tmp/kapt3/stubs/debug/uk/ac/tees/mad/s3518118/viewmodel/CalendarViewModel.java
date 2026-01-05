package uk.ac.tees.mad.s3518118.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import uk.ac.tees.mad.s3518118.data.repository.HabitRepository;
import java.time.LocalDate;
import java.time.YearMonth;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0002J\u0006\u0010\u000e\u001a\u00020\rJ\b\u0010\u000f\u001a\u00020\rH\u0002J\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\rH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Luk/ac/tees/mad/s3518118/viewmodel/CalendarViewModel;", "Landroidx/lifecycle/ViewModel;", "habitRepository", "Luk/ac/tees/mad/s3518118/data/repository/HabitRepository;", "(Luk/ac/tees/mad/s3518118/data/repository/HabitRepository;)V", "_calendarState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Luk/ac/tees/mad/s3518118/viewmodel/CalendarState;", "calendarState", "Lkotlinx/coroutines/flow/StateFlow;", "getCalendarState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadCheckInsForMonth", "", "nextMonth", "observeHabits", "previousMonth", "selectDate", "date", "Ljava/time/LocalDate;", "updateCalendar", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class CalendarViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.data.repository.HabitRepository habitRepository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<uk.ac.tees.mad.s3518118.viewmodel.CalendarState> _calendarState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<uk.ac.tees.mad.s3518118.viewmodel.CalendarState> calendarState = null;
    
    @javax.inject.Inject
    public CalendarViewModel(@org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.repository.HabitRepository habitRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<uk.ac.tees.mad.s3518118.viewmodel.CalendarState> getCalendarState() {
        return null;
    }
    
    private final void observeHabits() {
    }
    
    private final void updateCalendar() {
    }
    
    private final void loadCheckInsForMonth() {
    }
    
    public final void previousMonth() {
    }
    
    public final void nextMonth() {
    }
    
    public final void selectDate(@org.jetbrains.annotations.NotNull
    java.time.LocalDate date) {
    }
}