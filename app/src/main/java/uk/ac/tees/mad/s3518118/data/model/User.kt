package uk.ac.tees.mad.s3518118.data.model

data class User(
    val userId: String = "",
    val email: String = "",
    val displayName: String = "",
    val photoUrl: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val totalHabits: Int = 0,
    val longestStreak: Int = 0
)
