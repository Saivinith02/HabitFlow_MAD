package uk.ac.tees.mad.s3518118.data.model;

import com.google.firebase.firestore.PropertyName;
import com.google.firebase.firestore.ServerTimestamp;
import java.util.Date;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\r"}, d2 = {"Luk/ac/tees/mad/s3518118/data/model/ActivityType;", "", "(Ljava/lang/String;I)V", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "NONE", "WALKING", "RUNNING", "CYCLING", "STILL", "Companion", "app_debug"})
public enum ActivityType {
    /*public static final*/ NONE /* = new NONE() */,
    /*public static final*/ WALKING /* = new WALKING() */,
    /*public static final*/ RUNNING /* = new RUNNING() */,
    /*public static final*/ CYCLING /* = new CYCLING() */,
    /*public static final*/ STILL /* = new STILL() */;
    @org.jetbrains.annotations.NotNull
    public static final uk.ac.tees.mad.s3518118.data.model.ActivityType.Companion Companion = null;
    
    ActivityType() {
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getDisplayName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public static kotlin.enums.EnumEntries<uk.ac.tees.mad.s3518118.data.model.ActivityType> getEntries() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Luk/ac/tees/mad/s3518118/data/model/ActivityType$Companion;", "", "()V", "fromString", "Luk/ac/tees/mad/s3518118/data/model/ActivityType;", "value", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final uk.ac.tees.mad.s3518118.data.model.ActivityType fromString(@org.jetbrains.annotations.NotNull
        java.lang.String value) {
            return null;
        }
    }
}