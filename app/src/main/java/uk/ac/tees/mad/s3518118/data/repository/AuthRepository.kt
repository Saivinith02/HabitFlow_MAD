package uk.ac.tees.mad.s3518118.data.repository

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import uk.ac.tees.mad.s3518118.data.model.User
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    val currentUser: FirebaseUser? get() = auth.currentUser

    suspend fun signUp(email: String, password: String, displayName: String): Result<FirebaseUser> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val user = result.user ?: throw Exception("User creation failed")

            val userDoc = User(
                userId = user.uid,
                email = email,
                displayName = displayName,
                createdAt = System.currentTimeMillis()
            )
            firestore.collection("users").document(user.uid).set(userDoc).await()

            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signIn(email: String, password: String): Result<FirebaseUser> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val user = result.user ?: throw Exception("Sign in failed")
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signInWithGoogle(idToken: String): Result<FirebaseUser> {
        return try {
            val credential = GoogleAuthProvider.getCredential(idToken, null)
            val result = auth.signInWithCredential(credential).await()
            val user = result.user ?: throw Exception("Google sign in failed")

            val userDoc = User(
                userId = user.uid,
                email = user.email ?: "",
                displayName = user.displayName ?: "",
                photoUrl = user.photoUrl?.toString() ?: "",
                createdAt = System.currentTimeMillis()
            )
            firestore.collection("users").document(user.uid).set(userDoc).await()

            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun signOut() {
        auth.signOut()
    }

    suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            auth.sendPasswordResetEmail(email).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteUserAccount(userId: String): Result<Unit> {
        return try {
            Log.d("AuthRepository", "Starting GDPR-compliant account deletion for user: $userId")

            val habitsQuery = firestore.collection("habits")
                .whereEqualTo("userId", userId)
                .get()
                .await()

            habitsQuery.documents.forEach { doc ->
                doc.reference.delete().await()
            }
            Log.d("AuthRepository", "Deleted ${habitsQuery.size()} habits")

            val checkInsQuery = firestore.collection("checkIns")
                .whereEqualTo("userId", userId)
                .get()
                .await()

            checkInsQuery.documents.forEach { doc ->
                doc.reference.delete().await()
            }
            Log.d("AuthRepository", "Deleted ${checkInsQuery.size()} check-ins")

            firestore.collection("users")
                .document(userId)
                .delete()
                .await()
            Log.d("AuthRepository", "Deleted user document")

            auth.currentUser?.delete()?.await()
            Log.d("AuthRepository", "Deleted authentication account")

            Log.d("AuthRepository", "Successfully completed GDPR-compliant account deletion")
            Result.success(Unit)
        } catch (e: Exception) {
            Log.e("AuthRepository", "Error during account deletion", e)
            Result.failure(e)
        }
    }

    fun isUserLoggedIn(): Boolean = currentUser != null
}