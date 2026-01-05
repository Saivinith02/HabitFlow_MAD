package uk.ac.tees.mad.s3518118.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")

    object Dashboard : Screen("dashboard") {
        const val routeWithSlash = "dashboard/"
    }

    object AddEditHabit : Screen("add_edit_habit/{habitId}") {
        fun createRoute(habitId: String = "new") = "add_edit_habit/$habitId"
        const val routeWithSlash = "add_edit_habit/"
    }

    object HabitDetail : Screen("habit_detail/{habitId}") {
        fun createRoute(habitId: String) = "habit_detail/$habitId"
        const val routeWithSlash = "habit_detail/"
    }


    object Settings : Screen("settings")


    object Calendar : Screen("calendar")
    object Statistics : Screen("statistics")


    object Profile : Screen("profile")

    companion object {
        val bottomNavScreens = listOf(
            Dashboard,
            Calendar,
            Statistics
        )

        fun fromRoute(route: String?): Screen? = when (route?.substringBefore("/")) {
            Splash.route -> Splash
            Onboarding.route -> Onboarding
            Login.route -> Login
            Register.route -> Register
            Dashboard.route -> Dashboard
            AddEditHabit.route.substringBefore("/") -> AddEditHabit
            HabitDetail.route.substringBefore("/") -> HabitDetail
            Settings.route -> Settings
            Calendar.route -> Calendar
            Statistics.route -> Statistics
            Profile.route -> Profile
            else -> null
        }
    }
}