package uk.ac.tees.mad.s3518118.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import uk.ac.tees.mad.s3518118.data.repository.HabitRepository;
import java.time.LocalDate;
import java.time.YearMonth;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010 \u001a\u00020\bH\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010#\u001a\u00020\bH\u00c6\u0003J\t\u0010$\u001a\u00020\bH\u00c6\u0003J\t\u0010%\u001a\u00020\u000fH\u00c6\u0003Jg\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u00c6\u0001J\u0013\u0010\'\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010)\u001a\u00020\bH\u00d6\u0001J\t\u0010*\u001a\u00020+H\u00d6\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\f\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014\u00a8\u0006,"}, d2 = {"Luk/ac/tees/mad/s3518118/viewmodel/CalendarState;", "", "currentMonth", "Ljava/time/YearMonth;", "daysInMonth", "", "Ljava/time/LocalDate;", "daysBeforeMonth", "", "completedDates", "", "selectedDate", "completedHabitsForDate", "totalHabitsForDate", "isLoading", "", "(Ljava/time/YearMonth;Ljava/util/List;ILjava/util/Set;Ljava/time/LocalDate;IIZ)V", "getCompletedDates", "()Ljava/util/Set;", "getCompletedHabitsForDate", "()I", "getCurrentMonth", "()Ljava/time/YearMonth;", "getDaysBeforeMonth", "getDaysInMonth", "()Ljava/util/List;", "()Z", "getSelectedDate", "()Ljava/time/LocalDate;", "getTotalHabitsForDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "", "app_debug"})
public final class CalendarState {
    @org.jetbrains.annotations.NotNull
    private final java.time.YearMonth currentMonth = null;
    @org.jetbrains.annotations.NotNull
    private final java.util.List<java.time.LocalDate> daysInMonth = null;
    private final int daysBeforeMonth = 0;
    @org.jetbrains.annotations.NotNull
    private final java.util.Set<java.time.LocalDate> completedDates = null;
    @org.jetbrains.annotations.Nullable
    private final java.time.LocalDate selectedDate = null;
    private final int completedHabitsForDate = 0;
    private final int totalHabitsForDate = 0;
    private final boolean isLoading = false;
    
    public CalendarState(@org.jetbrains.annotations.NotNull
    java.time.YearMonth currentMonth, @org.jetbrains.annotations.NotNull
    java.util.List<java.time.LocalDate> daysInMonth, int daysBeforeMonth, @org.jetbrains.annotations.NotNull
    java.util.Set<java.time.LocalDate> completedDates, @org.jetbrains.annotations.Nullable
    java.time.LocalDate selectedDate, int completedHabitsForDate, int totalHabitsForDate, boolean isLoading) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.time.YearMonth getCurrentMonth() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<java.time.LocalDate> getDaysInMonth() {
        return null;
    }
    
    public final int getDaysBeforeMonth() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.Set<java.time.LocalDate> getCompletedDates() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.time.LocalDate getSelectedDate() {
        return null;
    }
    
    public final int getCompletedHabitsForDate() {
        return 0;
    }
    
    public final int getTotalHabitsForDate() {
        return 0;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    public CalendarState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.time.YearMonth component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<java.time.LocalDate> component2() {
        return null;
    }
    
    public final int component3() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.Set<java.time.LocalDate> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.time.LocalDate component5() {
        return null;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final boolean component8() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull
    public final uk.ac.tees.mad.s3518118.viewmodel.CalendarState copy(@org.jetbrains.annotations.NotNull
    java.time.YearMonth currentMonth, @org.jetbrains.annotations.NotNull
    java.util.List<java.time.LocalDate> daysInMonth, int daysBeforeMonth, @org.jetbrains.annotations.NotNull
    java.util.Set<java.time.LocalDate> completedDates, @org.jetbrains.annotations.Nullable
    java.time.LocalDate selectedDate, int completedHabitsForDate, int totalHabitsForDate, boolean isLoading) {
        return null;
    }
    
    @java.lang.Override
    public boolean equals(@org.jetbrains.annotations.Nullable
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return null;
    }
}