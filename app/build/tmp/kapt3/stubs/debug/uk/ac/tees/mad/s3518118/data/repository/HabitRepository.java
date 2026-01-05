package uk.ac.tees.mad.s3518118.data.repository;

import android.util.Log;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import kotlinx.coroutines.flow.Flow;
import uk.ac.tees.mad.s3518118.data.model.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J.\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0002J$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000f\u001a\u00020\bH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0013\u0010\u0014Jj\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b \u0010!J$\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b#\u0010$J$\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000f\u001a\u00020\bH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b&\u0010\u0014J\u001c\u0010\'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010*\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u0010,J\u001a\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0.2\u0006\u0010\u000f\u001a\u00020\bJ,\u0010/\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u00102J\u001a\u00103\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001b0\fH\u0086@\u00a2\u0006\u0002\u00104J\"\u00105\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001b0\f2\u0006\u00106\u001a\u000207H\u0086@\u00a2\u0006\u0002\u00108J\u0018\u00109\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0014J\u0012\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0(0.J\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0(H\u0086@\u00a2\u0006\u0002\u00104J\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000e0(H\u0086@\u00a2\u0006\u0002\u00104J\u0016\u0010=\u001a\u00020>2\u0006\u0010\u000f\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0014J\u0012\u0010?\u001a\u0004\u0018\u00010\u000e2\u0006\u0010@\u001a\u00020AH\u0002J$\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bC\u0010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006D"}, d2 = {"Luk/ac/tees/mad/s3518118/data/repository/HabitRepository;", "", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "(Lcom/google/firebase/firestore/FirebaseFirestore;Lcom/google/firebase/auth/FirebaseAuth;)V", "userId", "", "getUserId", "()Ljava/lang/String;", "buildHabitMap", "", "habit", "Luk/ac/tees/mad/s3518118/data/model/Habit;", "habitId", "checkInHabit", "Lkotlin/Result;", "", "checkInHabit-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkInHabitWithLocation", "latitude", "", "longitude", "locationName", "steps", "", "distance", "duration", "", "activityType", "checkInHabitWithLocation-tZkwj4A", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createHabit", "createHabit-gIAlu-s", "(Luk/ac/tees/mad/s3518118/data/model/Habit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteHabit", "deleteHabit-gIAlu-s", "getCheckInsForDate", "", "Luk/ac/tees/mad/s3518118/data/model/CheckIn;", "date", "Ljava/time/LocalDate;", "(Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCheckInsForHabit", "Lkotlinx/coroutines/flow/Flow;", "getCheckInsForHabitInRange", "startDate", "endDate", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCheckInsForLastWeek", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCheckInsForMonth", "yearMonth", "Ljava/time/YearMonth;", "(Ljava/time/YearMonth;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHabitById", "getHabits", "getLocationBasedHabits", "getMotionBasedHabits", "isHabitCheckedInToday", "", "parseHabitFromDocument", "doc", "Lcom/google/firebase/firestore/DocumentSnapshot;", "updateHabit", "updateHabit-gIAlu-s", "app_debug"})
public final class HabitRepository {
    @org.jetbrains.annotations.NotNull
    private final com.google.firebase.firestore.FirebaseFirestore firestore = null;
    @org.jetbrains.annotations.NotNull
    private final com.google.firebase.auth.FirebaseAuth auth = null;
    
    @javax.inject.Inject
    public HabitRepository(@org.jetbrains.annotations.NotNull
    com.google.firebase.firestore.FirebaseFirestore firestore, @org.jetbrains.annotations.NotNull
    com.google.firebase.auth.FirebaseAuth auth) {
        super();
    }
    
    private final java.lang.String getUserId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<uk.ac.tees.mad.s3518118.data.model.Habit>> getHabits() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getHabitById(@org.jetbrains.annotations.NotNull
    java.lang.String habitId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super uk.ac.tees.mad.s3518118.data.model.Habit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object isHabitCheckedInToday(@org.jetbrains.annotations.NotNull
    java.lang.String habitId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<uk.ac.tees.mad.s3518118.data.model.CheckIn>> getCheckInsForHabit(@org.jetbrains.annotations.NotNull
    java.lang.String habitId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getCheckInsForMonth(@org.jetbrains.annotations.NotNull
    java.time.YearMonth yearMonth, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.Map<java.time.LocalDate, java.lang.Integer>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getCheckInsForDate(@org.jetbrains.annotations.NotNull
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<uk.ac.tees.mad.s3518118.data.model.CheckIn>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getCheckInsForLastWeek(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.Map<java.time.LocalDate, java.lang.Integer>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getCheckInsForHabitInRange(@org.jetbrains.annotations.NotNull
    java.lang.String habitId, @org.jetbrains.annotations.NotNull
    java.time.LocalDate startDate, @org.jetbrains.annotations.NotNull
    java.time.LocalDate endDate, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<uk.ac.tees.mad.s3518118.data.model.CheckIn>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getLocationBasedHabits(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<uk.ac.tees.mad.s3518118.data.model.Habit>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getMotionBasedHabits(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<uk.ac.tees.mad.s3518118.data.model.Habit>> $completion) {
        return null;
    }
    
    private final uk.ac.tees.mad.s3518118.data.model.Habit parseHabitFromDocument(com.google.firebase.firestore.DocumentSnapshot doc) {
        return null;
    }
    
    private final java.util.Map<java.lang.String, java.lang.Object> buildHabitMap(uk.ac.tees.mad.s3518118.data.model.Habit habit, java.lang.String habitId, java.lang.String userId) {
        return null;
    }
}