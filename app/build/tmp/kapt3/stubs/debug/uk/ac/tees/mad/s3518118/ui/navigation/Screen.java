package uk.ac.tees.mad.s3518118.ui.navigation;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\f\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u000b\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u00a8\u0006\u001e"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "", "route", "", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "AddEditHabit", "Calendar", "Companion", "Dashboard", "HabitDetail", "Login", "Onboarding", "Profile", "Register", "Settings", "Splash", "Statistics", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$AddEditHabit;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Calendar;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Dashboard;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$HabitDetail;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Login;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Onboarding;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Profile;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Register;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Settings;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Splash;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Statistics;", "app_debug"})
public abstract class Screen {
    @org.jetbrains.annotations.NotNull
    private final java.lang.String route = null;
    @org.jetbrains.annotations.NotNull
    private static final java.util.List<uk.ac.tees.mad.s3518118.ui.navigation.Screen> bottomNavScreens = null;
    @org.jetbrains.annotations.NotNull
    public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.Companion Companion = null;
    
    private Screen(java.lang.String route) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRoute() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$AddEditHabit;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "routeWithSlash", "", "createRoute", "habitId", "app_debug"})
    public static final class AddEditHabit extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final java.lang.String routeWithSlash = "add_edit_habit/";
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.AddEditHabit INSTANCE = null;
        
        private AddEditHabit() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull
        java.lang.String habitId) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Calendar;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Calendar extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.Calendar INSTANCE = null;
        
        private Calendar() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000b"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Companion;", "", "()V", "bottomNavScreens", "", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "getBottomNavScreens", "()Ljava/util/List;", "fromRoute", "route", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.util.List<uk.ac.tees.mad.s3518118.ui.navigation.Screen> getBottomNavScreens() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final uk.ac.tees.mad.s3518118.ui.navigation.Screen fromRoute(@org.jetbrains.annotations.Nullable
        java.lang.String route) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Dashboard;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "routeWithSlash", "", "app_debug"})
    public static final class Dashboard extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final java.lang.String routeWithSlash = "dashboard/";
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.Dashboard INSTANCE = null;
        
        private Dashboard() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$HabitDetail;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "routeWithSlash", "", "createRoute", "habitId", "app_debug"})
    public static final class HabitDetail extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final java.lang.String routeWithSlash = "habit_detail/";
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.HabitDetail INSTANCE = null;
        
        private HabitDetail() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull
        java.lang.String habitId) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Login;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Login extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.Login INSTANCE = null;
        
        private Login() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Onboarding;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Onboarding extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.Onboarding INSTANCE = null;
        
        private Onboarding() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Profile;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Profile extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.Profile INSTANCE = null;
        
        private Profile() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Register;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Register extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.Register INSTANCE = null;
        
        private Register() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Settings;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Settings extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.Settings INSTANCE = null;
        
        private Settings() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Splash;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Splash extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.Splash INSTANCE = null;
        
        private Splash() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Luk/ac/tees/mad/s3518118/ui/navigation/Screen$Statistics;", "Luk/ac/tees/mad/s3518118/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Statistics extends uk.ac.tees.mad.s3518118.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final uk.ac.tees.mad.s3518118.ui.navigation.Screen.Statistics INSTANCE = null;
        
        private Statistics() {
        }
    }
}