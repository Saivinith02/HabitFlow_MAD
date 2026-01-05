package uk.ac.tees.mad.s3518118.data.model;

import com.google.firebase.firestore.PropertyName;
import com.google.firebase.firestore.ServerTimestamp;
import java.util.Date;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bB\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\r\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u00a2\u0006\u0002\u0010\"J\t\u0010E\u001a\u00020\u0003H\u00c6\u0003J\t\u0010F\u001a\u00020\u0003H\u00c6\u0003J\t\u0010G\u001a\u00020\u0011H\u00c6\u0003J\t\u0010H\u001a\u00020\u0011H\u00c6\u0003J\t\u0010I\u001a\u00020\u0011H\u00c6\u0003J\t\u0010J\u001a\u00020\rH\u00c6\u0003J\t\u0010K\u001a\u00020\rH\u00c6\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0017H\u00c6\u0003\u00a2\u0006\u0002\u0010<J\u0010\u0010M\u001a\u0004\u0018\u00010\u0017H\u00c6\u0003\u00a2\u0006\u0002\u0010<J\t\u0010N\u001a\u00020\u0011H\u00c6\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010P\u001a\u00020\u0003H\u00c6\u0003J\t\u0010Q\u001a\u00020\rH\u00c6\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003\u00a2\u0006\u0002\u0010AJ\u0010\u0010S\u001a\u0004\u0018\u00010\u0017H\u00c6\u0003\u00a2\u0006\u0002\u0010<J\t\u0010T\u001a\u00020\u001fH\u00c6\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010!H\u00c6\u0003J\t\u0010V\u001a\u00020\u0003H\u00c6\u0003J\t\u0010W\u001a\u00020\u0003H\u00c6\u0003J\t\u0010X\u001a\u00020\bH\u00c6\u0003J\t\u0010Y\u001a\u00020\nH\u00c6\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010[\u001a\u00020\rH\u00c6\u0003J\t\u0010\\\u001a\u00020\u0003H\u00c6\u0003J\u008c\u0002\u0010]\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00112\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u00c6\u0001\u00a2\u0006\u0002\u0010^J\u0013\u0010_\u001a\u00020\r2\b\u0010`\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010a\u001a\u00020\u0011H\u00d6\u0001J\t\u0010b\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u001e\u001a\u00020\u001f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010(R\u0018\u0010 \u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010(R\u0016\u0010\u0014\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u00102R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010(R\u0016\u0010\u0019\u001a\u00020\u00118\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010,R\u0016\u0010\u0015\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00102R\u0016\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u0016\u0010\u001b\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00102R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010(R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u00102R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010(R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010=\u001a\u0004\b;\u0010<R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010=\u001a\u0004\b>\u0010<R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010=\u001a\u0004\b?\u0010<R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010B\u001a\u0004\b@\u0010AR\u0016\u0010\u0013\u001a\u00020\u00118\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010,R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010(\u00a8\u0006c"}, d2 = {"Luk/ac/tees/mad/s3518118/data/model/Habit;", "", "habitId", "", "userId", "name", "description", "category", "Luk/ac/tees/mad/s3518118/data/model/HabitCategory;", "frequency", "Luk/ac/tees/mad/s3518118/data/model/HabitFrequency;", "reminderTime", "reminderEnabled", "", "color", "icon", "currentStreak", "", "longestStreak", "totalCompletions", "isActive", "locationTrackingEnabled", "targetLatitude", "", "targetLongitude", "locationRadius", "locationName", "motionTrackingEnabled", "targetSteps", "targetDistance", "activityType", "Luk/ac/tees/mad/s3518118/data/model/ActivityType;", "createdAt", "Ljava/util/Date;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Luk/ac/tees/mad/s3518118/data/model/HabitCategory;Luk/ac/tees/mad/s3518118/data/model/HabitFrequency;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;IIIZZLjava/lang/Double;Ljava/lang/Double;ILjava/lang/String;ZLjava/lang/Integer;Ljava/lang/Double;Luk/ac/tees/mad/s3518118/data/model/ActivityType;Ljava/util/Date;)V", "getActivityType", "()Luk/ac/tees/mad/s3518118/data/model/ActivityType;", "getCategory", "()Luk/ac/tees/mad/s3518118/data/model/HabitCategory;", "getColor", "()Ljava/lang/String;", "getCreatedAt", "()Ljava/util/Date;", "getCurrentStreak", "()I", "getDescription", "getFrequency", "()Luk/ac/tees/mad/s3518118/data/model/HabitFrequency;", "getHabitId", "getIcon", "()Z", "getLocationName", "getLocationRadius", "getLocationTrackingEnabled", "getLongestStreak", "getMotionTrackingEnabled", "getName", "getReminderEnabled", "getReminderTime", "getTargetDistance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTargetLatitude", "getTargetLongitude", "getTargetSteps", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalCompletions", "getUserId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Luk/ac/tees/mad/s3518118/data/model/HabitCategory;Luk/ac/tees/mad/s3518118/data/model/HabitFrequency;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;IIIZZLjava/lang/Double;Ljava/lang/Double;ILjava/lang/String;ZLjava/lang/Integer;Ljava/lang/Double;Luk/ac/tees/mad/s3518118/data/model/ActivityType;Ljava/util/Date;)Luk/ac/tees/mad/s3518118/data/model/Habit;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class Habit {
    @com.google.firebase.firestore.PropertyName(value = "habitId")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String habitId = null;
    @com.google.firebase.firestore.PropertyName(value = "userId")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String userId = null;
    @com.google.firebase.firestore.PropertyName(value = "name")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String name = null;
    @com.google.firebase.firestore.PropertyName(value = "description")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String description = null;
    @com.google.firebase.firestore.PropertyName(value = "category")
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.data.model.HabitCategory category = null;
    @com.google.firebase.firestore.PropertyName(value = "frequency")
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.data.model.HabitFrequency frequency = null;
    @com.google.firebase.firestore.PropertyName(value = "reminderTime")
    @org.jetbrains.annotations.Nullable
    private final java.lang.String reminderTime = null;
    @com.google.firebase.firestore.PropertyName(value = "reminderEnabled")
    private final boolean reminderEnabled = false;
    @com.google.firebase.firestore.PropertyName(value = "color")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String color = null;
    @com.google.firebase.firestore.PropertyName(value = "icon")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String icon = null;
    @com.google.firebase.firestore.PropertyName(value = "currentStreak")
    private final int currentStreak = 0;
    @com.google.firebase.firestore.PropertyName(value = "longestStreak")
    private final int longestStreak = 0;
    @com.google.firebase.firestore.PropertyName(value = "totalCompletions")
    private final int totalCompletions = 0;
    @com.google.firebase.firestore.PropertyName(value = "isActive")
    private final boolean isActive = false;
    @com.google.firebase.firestore.PropertyName(value = "locationTrackingEnabled")
    private final boolean locationTrackingEnabled = false;
    @com.google.firebase.firestore.PropertyName(value = "targetLatitude")
    @org.jetbrains.annotations.Nullable
    private final java.lang.Double targetLatitude = null;
    @com.google.firebase.firestore.PropertyName(value = "targetLongitude")
    @org.jetbrains.annotations.Nullable
    private final java.lang.Double targetLongitude = null;
    @com.google.firebase.firestore.PropertyName(value = "locationRadius")
    private final int locationRadius = 0;
    @com.google.firebase.firestore.PropertyName(value = "locationName")
    @org.jetbrains.annotations.Nullable
    private final java.lang.String locationName = null;
    @com.google.firebase.firestore.PropertyName(value = "motionTrackingEnabled")
    private final boolean motionTrackingEnabled = false;
    @com.google.firebase.firestore.PropertyName(value = "targetSteps")
    @org.jetbrains.annotations.Nullable
    private final java.lang.Integer targetSteps = null;
    @com.google.firebase.firestore.PropertyName(value = "targetDistance")
    @org.jetbrains.annotations.Nullable
    private final java.lang.Double targetDistance = null;
    @com.google.firebase.firestore.PropertyName(value = "activityType")
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.data.model.ActivityType activityType = null;
    @com.google.firebase.firestore.ServerTimestamp
    @com.google.firebase.firestore.PropertyName(value = "createdAt")
    @org.jetbrains.annotations.Nullable
    private final java.util.Date createdAt = null;
    
    public Habit(@org.jetbrains.annotations.NotNull
    java.lang.String habitId, @org.jetbrains.annotations.NotNull
    java.lang.String userId, @org.jetbrains.annotations.NotNull
    java.lang.String name, @org.jetbrains.annotations.NotNull
    java.lang.String description, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.model.HabitCategory category, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.model.HabitFrequency frequency, @org.jetbrains.annotations.Nullable
    java.lang.String reminderTime, boolean reminderEnabled, @org.jetbrains.annotations.NotNull
    java.lang.String color, @org.jetbrains.annotations.NotNull
    java.lang.String icon, int currentStreak, int longestStreak, int totalCompletions, boolean isActive, boolean locationTrackingEnabled, @org.jetbrains.annotations.Nullable
    java.lang.Double targetLatitude, @org.jetbrains.annotations.Nullable
    java.lang.Double targetLongitude, int locationRadius, @org.jetbrains.annotations.Nullable
    java.lang.String locationName, boolean motionTrackingEnabled, @org.jetbrains.annotations.Nullable
    java.lang.Integer targetSteps, @org.jetbrains.annotations.Nullable
    java.lang.Double targetDistance, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.model.ActivityType activityType, @org.jetbrains.annotations.Nullable
    java.util.Date createdAt) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getHabitId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getUserId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getDescription() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final uk.ac.tees.mad.s3518118.data.model.HabitCategory getCategory() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final uk.ac.tees.mad.s3518118.data.model.HabitFrequency getFrequency() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.String getReminderTime() {
        return null;
    }
    
    public final boolean getReminderEnabled() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getColor() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getIcon() {
        return null;
    }
    
    public final int getCurrentStreak() {
        return 0;
    }
    
    public final int getLongestStreak() {
        return 0;
    }
    
    public final int getTotalCompletions() {
        return 0;
    }
    
    public final boolean isActive() {
        return false;
    }
    
    public final boolean getLocationTrackingEnabled() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Double getTargetLatitude() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Double getTargetLongitude() {
        return null;
    }
    
    public final int getLocationRadius() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.String getLocationName() {
        return null;
    }
    
    public final boolean getMotionTrackingEnabled() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Integer getTargetSteps() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Double getTargetDistance() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final uk.ac.tees.mad.s3518118.data.model.ActivityType getActivityType() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.util.Date getCreatedAt() {
        return null;
    }
    
    public Habit() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component10() {
        return null;
    }
    
    public final int component11() {
        return 0;
    }
    
    public final int component12() {
        return 0;
    }
    
    public final int component13() {
        return 0;
    }
    
    public final boolean component14() {
        return false;
    }
    
    public final boolean component15() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Double component16() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Double component17() {
        return null;
    }
    
    public final int component18() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.String component19() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component2() {
        return null;
    }
    
    public final boolean component20() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Integer component21() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Double component22() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final uk.ac.tees.mad.s3518118.data.model.ActivityType component23() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.util.Date component24() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final uk.ac.tees.mad.s3518118.data.model.HabitCategory component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final uk.ac.tees.mad.s3518118.data.model.HabitFrequency component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.String component7() {
        return null;
    }
    
    public final boolean component8() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final uk.ac.tees.mad.s3518118.data.model.Habit copy(@org.jetbrains.annotations.NotNull
    java.lang.String habitId, @org.jetbrains.annotations.NotNull
    java.lang.String userId, @org.jetbrains.annotations.NotNull
    java.lang.String name, @org.jetbrains.annotations.NotNull
    java.lang.String description, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.model.HabitCategory category, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.model.HabitFrequency frequency, @org.jetbrains.annotations.Nullable
    java.lang.String reminderTime, boolean reminderEnabled, @org.jetbrains.annotations.NotNull
    java.lang.String color, @org.jetbrains.annotations.NotNull
    java.lang.String icon, int currentStreak, int longestStreak, int totalCompletions, boolean isActive, boolean locationTrackingEnabled, @org.jetbrains.annotations.Nullable
    java.lang.Double targetLatitude, @org.jetbrains.annotations.Nullable
    java.lang.Double targetLongitude, int locationRadius, @org.jetbrains.annotations.Nullable
    java.lang.String locationName, boolean motionTrackingEnabled, @org.jetbrains.annotations.Nullable
    java.lang.Integer targetSteps, @org.jetbrains.annotations.Nullable
    java.lang.Double targetDistance, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.model.ActivityType activityType, @org.jetbrains.annotations.Nullable
    java.util.Date createdAt) {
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