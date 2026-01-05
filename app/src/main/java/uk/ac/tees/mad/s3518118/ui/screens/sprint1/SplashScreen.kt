package uk.ac.tees.mad.s3518118.ui.screens.sprint1

import android.content.Context
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.FragmentActivity
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.delay
import uk.ac.tees.mad.s3518118.utils.BiometricHelper
import uk.ac.tees.mad.s3518118.viewmodel.AuthViewModel

@Composable
fun SplashScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel(),
    biometricHelper: BiometricHelper = androidx.hilt.navigation.compose.hiltViewModel<AuthViewModel>().let {
        BiometricHelper(LocalContext.current)
    }
) {
    val authState by viewModel.authState.collectAsState()
    val context = LocalContext.current
    val activity = context as? FragmentActivity

    val scale = remember { Animatable(0f) }
    var biometricChecked by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        scale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
        delay(1500)

        if (authState.isAuthenticated) {
            val sharedPrefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
            val biometricEnabled = sharedPrefs.getBoolean("biometric_enabled", false)

            if (biometricEnabled && biometricHelper.isBiometricAvailable() && activity != null) {
                biometricHelper.showBiometricPrompt(
                    activity = activity,
                    title = "Welcome Back",
                    subtitle = "Authenticate to access your habits",
                    onSuccess = {
                        biometricChecked = true
                        onNavigateToDashboard()
                    },
                    onError = { error ->
                        biometricChecked = true
                        onNavigateToLogin()
                    },
                    onFailed = {
                    }
                )
            } else {
                biometricChecked = true
                onNavigateToDashboard()
            }
        } else {
            biometricChecked = true
            onNavigateToLogin()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.scale(scale.value)
        ) {
            Text(
                text = "🎯",
                fontSize = 80.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "HabitFlow",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Build Better Habits",
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}