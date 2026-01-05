package uk.ac.tees.mad.s3518118.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import uk.ac.tees.mad.s3518118.data.model.CheckIn;
import uk.ac.tees.mad.s3518118.data.model.Habit;
import uk.ac.tees.mad.s3518118.data.repository.HabitRepository;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001#B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010 \u001a\u00020\u0012J\b\u0010!\u001a\u00020\u0012H\u0002J\u000e\u0010\"\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u00a8\u0006$"}, d2 = {"Luk/ac/tees/mad/s3518118/viewmodel/HabitViewModel;", "Landroidx/lifecycle/ViewModel;", "habitRepository", "Luk/ac/tees/mad/s3518118/data/repository/HabitRepository;", "(Luk/ac/tees/mad/s3518118/data/repository/HabitRepository;)V", "_habitCheckIns", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Luk/ac/tees/mad/s3518118/data/model/CheckIn;", "_habitState", "Luk/ac/tees/mad/s3518118/viewmodel/HabitViewModel$HabitState;", "habitCheckIns", "Lkotlinx/coroutines/flow/StateFlow;", "getHabitCheckIns", "()Lkotlinx/coroutines/flow/StateFlow;", "habitState", "getHabitState", "checkInHabit", "", "habitId", "", "clearError", "clearSuccessMessage", "createHabit", "habit", "Luk/ac/tees/mad/s3518118/data/model/Habit;", "deleteHabit", "isHabitCheckedInToday", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadCheckInsForHabit", "loadHabitById", "loadHabits", "observeHabits", "updateHabit", "HabitState", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class HabitViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.data.repository.HabitRepository habitRepository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<uk.ac.tees.mad.s3518118.viewmodel.HabitViewModel.HabitState> _habitState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<uk.ac.tees.mad.s3518118.viewmodel.HabitViewModel.HabitState> habitState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<uk.ac.tees.mad.s3518118.data.model.CheckIn>> _habitCheckIns = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<uk.ac.tees.mad.s3518118.data.model.CheckIn>> habitCheckIns = null;
    
    @javax.inject.Inject
    public HabitViewModel(@org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.repository.HabitRepository habitRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<uk.ac.tees.mad.s3518118.viewmodel.HabitViewModel.HabitState> getHabitState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<uk.ac.tees.mad.s3518118.data.model.CheckIn>> getHabitCheckIns() {
        return null;
    }
    
    private final void observeHabits() {
    }
    
    public final void loadHabits() {
    }
    
    public final void loadHabitById(@org.jetbrains.annotations.NotNull
    java.lang.String habitId) {
    }
    
    public final void loadCheckInsForHabit(@org.jetbrains.annotations.NotNull
    java.lang.String habitId) {
    }
    
    public final void createHabit(@org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.model.Habit habit) {
    }
    
    public final void updateHabit(@org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.model.Habit habit) {
    }
    
    public final void deleteHabit(@org.jetbrains.annotations.NotNull
    java.lang.String habitId) {
    }
    
    public final void checkInHabit(@org.jetbrains.annotations.NotNull
    java.lang.String habitId) {
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object isHabitCheckedInToday(@org.jetbrains.annotations.NotNull
    java.lang.String habitId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    public final void clearError() {
    }
    
    public final void clearSuccessMessage() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u00c6\u0003JG\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\tH\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00a8\u0006\u001f"}, d2 = {"Luk/ac/tees/mad/s3518118/viewmodel/HabitViewModel$HabitState;", "", "habits", "", "Luk/ac/tees/mad/s3518118/data/model/Habit;", "selectedHabit", "isLoading", "", "error", "", "successMessage", "(Ljava/util/List;Luk/ac/tees/mad/s3518118/data/model/Habit;ZLjava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getHabits", "()Ljava/util/List;", "()Z", "getSelectedHabit", "()Luk/ac/tees/mad/s3518118/data/model/Habit;", "getSuccessMessage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
    public static final class HabitState {
        @org.jetbrains.annotations.NotNull
        private final java.util.List<uk.ac.tees.mad.s3518118.data.model.Habit> habits = null;
        @org.jetbrains.annotations.Nullable
        private final uk.ac.tees.mad.s3518118.data.model.Habit selectedHabit = null;
        private final boolean isLoading = false;
        @org.jetbrains.annotations.Nullable
        private final java.lang.String error = null;
        @org.jetbrains.annotations.Nullable
        private final java.lang.String successMessage = null;
        
        public HabitState(@org.jetbrains.annotations.NotNull
        java.util.List<uk.ac.tees.mad.s3518118.data.model.Habit> habits, @org.jetbrains.annotations.Nullable
        uk.ac.tees.mad.s3518118.data.model.Habit selectedHabit, boolean isLoading, @org.jetbrains.annotations.Nullable
        java.lang.String error, @org.jetbrains.annotations.Nullable
        java.lang.String successMessage) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<uk.ac.tees.mad.s3518118.data.model.Habit> getHabits() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final uk.ac.tees.mad.s3518118.data.model.Habit getSelectedHabit() {
            return null;
        }
        
        public final boolean isLoading() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String getError() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String getSuccessMessage() {
            return null;
        }
        
        public HabitState() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<uk.ac.tees.mad.s3518118.data.model.Habit> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final uk.ac.tees.mad.s3518118.data.model.Habit component2() {
            return null;
        }
        
        public final boolean component3() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final uk.ac.tees.mad.s3518118.viewmodel.HabitViewModel.HabitState copy(@org.jetbrains.annotations.NotNull
        java.util.List<uk.ac.tees.mad.s3518118.data.model.Habit> habits, @org.jetbrains.annotations.Nullable
        uk.ac.tees.mad.s3518118.data.model.Habit selectedHabit, boolean isLoading, @org.jetbrains.annotations.Nullable
        java.lang.String error, @org.jetbrains.annotations.Nullable
        java.lang.String successMessage) {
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
}