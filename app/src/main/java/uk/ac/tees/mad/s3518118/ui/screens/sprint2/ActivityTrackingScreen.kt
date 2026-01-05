package uk.ac.tees.mad.s3518118.ui.screens.sprint2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.delay
import uk.ac.tees.mad.s3518118.data.model.Habit
import uk.ac.tees.mad.s3518118.utils.LocationTracker
import uk.ac.tees.mad.s3518118.utils.MotionTracker
import uk.ac.tees.mad.s3518118.viewmodel.HabitViewModel
import kotlin.time.Duration.Companion.seconds

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityTrackingScreen(
    habit: Habit,
    onComplete: () -> Unit,
    onCancel: () -> Unit,
    locationTracker: LocationTracker,
    motionTracker: MotionTracker,
    viewModel: HabitViewModel = hiltViewModel()
) {
    var isTracking by remember { mutableStateOf(false) }
    var elapsedSeconds by remember { mutableStateOf(0) }
    val steps by motionTracker.stepCount.collectAsState()
    var startLocation by remember { mutableStateOf<Pair<Double, Double>?>(null) }
    var currentLocation by remember { mutableStateOf<Pair<Double, Double>?>(null) }

    LaunchedEffect(isTracking) {
        if (isTracking) {
            motionTracker.startStepCounting()
            while (isTracking) {
                delay(1.seconds)
                elapsedSeconds++
            }
        } else {
            motionTracker.stopStepCounting()
        }
    }

    LaunchedEffect(Unit) {
        locationTracker.getLocationUpdates().collect { location ->
            if (startLocation == null) {
                startLocation = Pair(location.latitude, location.longitude)
            }
            currentLocation = Pair(location.latitude, location.longitude)
        }
    }

    val distance = remember(currentLocation) {
        if (startLocation != null && currentLocation != null) {
            locationTracker.calculateDistance(
                startLocation!!.first, startLocation!!.second,
                currentLocation!!.first, currentLocation!!.second
            ) / 1000.0
        } else {
            0.0
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(habit.name) },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.Default.Close, "Cancel")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Duration", style = MaterialTheme.typography.titleMedium)
                    Text(
                        formatTime(elapsedSeconds),
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatCard(
                    icon = Icons.Default.DirectionsWalk,
                    value = steps.toString(),
                    label = "Steps",
                    color = Color(0xFF4CAF50)
                )
                StatCard(
                    icon = Icons.Default.Route,
                    value = String.format("%.2f", distance),
                    label = "km",
                    color = Color(0xFF2196F3)
                )
            }

            if (habit.motionTrackingEnabled) {
                habit.targetSteps?.let { target ->
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Steps Goal Progress")
                        LinearProgressIndicator(
                            progress = (steps.toFloat() / target).coerceAtMost(1f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(16.dp)
                                .padding(vertical = 8.dp)
                        )
                        Text("$steps / $target steps")
                    }
                }
            }

            FloatingActionButton(
                onClick = {
                    if (isTracking) {
                        isTracking = false
                        onComplete()
                    } else {
                        isTracking = true
                        motionTracker.resetStepCount()
                    }
                },
                modifier = Modifier.size(80.dp),
                shape = CircleShape,
                containerColor = if (isTracking) Color.Red else Color(0xFF4CAF50)
            ) {
                Icon(
                    if (isTracking) Icons.Default.Stop else Icons.Default.PlayArrow,
                    contentDescription = if (isTracking) "Stop" else "Start",
                    modifier = Modifier.size(40.dp)
                )
            }

            Text(
                if (isTracking) "Stop & Complete" else "Start Activity",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
fun StatCard(icon: androidx.compose.ui.graphics.vector.ImageVector, value: String, label: String, color: Color) {
    Card {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(32.dp))
            Spacer(Modifier.height(8.dp))
            Text(value, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = color)
            Text(label, style = MaterialTheme.typography.bodySmall)
        }
    }
}

fun formatTime(seconds: Int): String {
    val hours = seconds / 3600
    val minutes = (seconds % 3600) / 60
    val secs = seconds % 60
    return if (hours > 0) {
        String.format("%02d:%02d:%02d", hours, minutes, secs)
    } else {
        String.format("%02d:%02d", minutes, secs)
    }
}