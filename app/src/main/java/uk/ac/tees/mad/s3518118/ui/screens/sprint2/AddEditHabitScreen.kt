package uk.ac.tees.mad.s3518118.ui.screens.sprint2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.launch
import uk.ac.tees.mad.s3518118.data.model.ActivityType
import uk.ac.tees.mad.s3518118.data.model.Habit
import uk.ac.tees.mad.s3518118.data.model.HabitCategory
import uk.ac.tees.mad.s3518118.utils.LocationTracker
import uk.ac.tees.mad.s3518118.utils.MotionTracker
import uk.ac.tees.mad.s3518118.viewmodel.HabitViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AddEditHabitScreen(
    habitId: String,
    onNavigateBack: () -> Unit,
    viewModel: HabitViewModel = hiltViewModel(),
    locationTracker: LocationTracker = hiltViewModel<HabitViewModel>().let { LocationTracker(LocalContext.current) },
    motionTracker: MotionTracker = hiltViewModel<HabitViewModel>().let { MotionTracker(LocalContext.current) }
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(HabitCategory.HEALTH) }

    var locationTrackingEnabled by remember { mutableStateOf(false) }
    var currentLat by remember { mutableStateOf<Double?>(null) }
    var currentLon by remember { mutableStateOf<Double?>(null) }
    var locationName by remember { mutableStateOf<String?>(null) }
    var locationRadius by remember { mutableStateOf(100) }

    var motionTrackingEnabled by remember { mutableStateOf(false) }
    var targetSteps by remember { mutableStateOf<String>("") }
    var targetDistance by remember { mutableStateOf<String>("") }
    var activityType by remember { mutableStateOf(ActivityType.WALKING) }

    var showLocationDialog by remember { mutableStateOf(false) }

    val habitState by viewModel.habitState.collectAsState()
    val isEditMode = habitId != "new"
    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    LaunchedEffect(habitId) {
        if (isEditMode) {
            viewModel.loadHabitById(habitId)
        }
    }

    LaunchedEffect(habitState.selectedHabit) {
        habitState.selectedHabit?.let { habit ->
            name = habit.name
            description = habit.description
            selectedCategory = habit.category
            locationTrackingEnabled = habit.locationTrackingEnabled
            currentLat = habit.targetLatitude
            currentLon = habit.targetLongitude
            locationName = habit.locationName
            locationRadius = habit.locationRadius
            motionTrackingEnabled = habit.motionTrackingEnabled
            targetSteps = habit.targetSteps?.toString() ?: ""
            targetDistance = habit.targetDistance?.toString() ?: ""
            activityType = habit.activityType
        }
    }

    LaunchedEffect(habitState.successMessage) {
        habitState.successMessage?.let {
            viewModel.clearSuccessMessage()
            onNavigateBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditMode) "Edit Habit" else "New Habit") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Habit Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("e.g., Morning Run") }
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 5,
                placeholder = { Text("What does this habit involve?") }
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Category",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    HabitCategory.values().forEach { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            label = { Text(category.displayName) }
                        )
                    }
                }
            }

            Divider()

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.LocationOn, null, Modifier.size(20.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Location Tracking", style = MaterialTheme.typography.titleMedium)
                            }
                            Text(
                                "Reminder when you arrive at a location",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = locationTrackingEnabled,
                            onCheckedChange = { locationTrackingEnabled = it }
                        )
                    }

                    if (locationTrackingEnabled) {
                        Spacer(Modifier.height(12.dp))

                        Button(
                            onClick = {
                                scope.launch {
                                    val location = locationTracker.getCurrentLocation()
                                    location?.let {
                                        currentLat = it.latitude
                                        currentLon = it.longitude
                                        locationName = locationTracker.getAddressFromLocation(
                                            it.latitude,
                                            it.longitude
                                        )
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.MyLocation, null)
                            Spacer(Modifier.width(8.dp))
                            Text("Set Current Location")
                        }

                        if (locationName != null) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "📍 $locationName",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = locationRadius.toString(),
                            onValueChange = { locationRadius = it.toIntOrNull() ?: 100 },
                            label = { Text("Radius (meters)") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.DirectionsRun, null, Modifier.size(20.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Motion Tracking", style = MaterialTheme.typography.titleMedium)
                            }
                            Text(
                                "Track steps, distance, and activity",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = motionTrackingEnabled,
                            onCheckedChange = { motionTrackingEnabled = it }
                        )
                    }

                    if (motionTrackingEnabled) {
                        Spacer(Modifier.height(12.dp))

                        OutlinedTextField(
                            value = targetSteps,
                            onValueChange = { targetSteps = it },
                            label = { Text("Target Steps") },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("e.g., 10000") },
                            singleLine = true
                        )

                        Spacer(Modifier.height(8.dp))

                        OutlinedTextField(
                            value = targetDistance,
                            onValueChange = { targetDistance = it },
                            label = { Text("Target Distance (km)") },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("e.g., 5.0") },
                            singleLine = true
                        )

                        Spacer(Modifier.height(12.dp))

                        Text("Activity Type", style = MaterialTheme.typography.titleSmall)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(ActivityType.WALKING, ActivityType.RUNNING, ActivityType.CYCLING).forEach { type ->
                                FilterChip(
                                    selected = activityType == type,
                                    onClick = { activityType = type },
                                    label = { Text(type.displayName) }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val habit = Habit(
                        habitId = if (isEditMode) habitId else "",
                        name = name.trim(),
                        description = description.trim(),
                        category = selectedCategory,
                        locationTrackingEnabled = locationTrackingEnabled,
                        targetLatitude = currentLat,
                        targetLongitude = currentLon,
                        locationName = locationName,
                        locationRadius = locationRadius,
                        motionTrackingEnabled = motionTrackingEnabled,
                        targetSteps = targetSteps.toIntOrNull(),
                        targetDistance = targetDistance.toDoubleOrNull(),
                        activityType = activityType
                    )
                    if (isEditMode) {
                        viewModel.updateHabit(habit)
                    } else {
                        viewModel.createHabit(habit)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = name.trim().isNotBlank()
            ) {
                Text(
                    text = if (isEditMode) "Update Habit" else "Create Habit",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}