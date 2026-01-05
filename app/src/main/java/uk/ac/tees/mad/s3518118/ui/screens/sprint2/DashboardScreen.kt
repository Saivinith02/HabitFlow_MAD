package uk.ac.tees.mad.s3518118.ui.screens.sprint2

import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import uk.ac.tees.mad.s3518118.ui.components.HabitCard
import uk.ac.tees.mad.s3518118.ui.navigation.Screen
import uk.ac.tees.mad.s3518118.viewmodel.HabitViewModel
import uk.ac.tees.mad.s3518118.viewmodel.HabitViewModel.HabitState
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import androidx.compose.ui.text.style.TextAlign

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavHostController,
    viewModel: HabitViewModel = hiltViewModel()
) {
    val habitState by viewModel.habitState.collectAsState()
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val currentDestination = navController.currentBackStackEntryAsState().value?.destination?.route

    val bottomNavItems = listOf(
        Screen.Dashboard to Icons.Default.Home,
        Screen.Calendar to Icons.Default.CalendarToday,
        Screen.Statistics to Icons.Default.BarChart
    )

    LaunchedEffect(habitState.successMessage) {
        habitState.successMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearSuccessMessage()
        }
    }

    LaunchedEffect(habitState.error) {
        habitState.error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearError()
        }
    }

    var isRefreshing by remember { mutableStateOf(false) }
    var pullOffset by remember { mutableStateOf(0f) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE")),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM d, yyyy")),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.Profile.route) }) {
                        Icon(Icons.Default.Person, "Profile")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Screen.AddEditHabit.createRoute("new")) }) {
                Icon(Icons.Default.Add, "Add Habit")
            }
        },
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { (screen, icon) ->
                    val selected = currentDestination == screen.route
                    NavigationBarItem(
                        icon = { Icon(icon, null) },
                        label = { Text(screen.route.split("/").first().replaceFirstChar { it.uppercase() }) },
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->

        Box(modifier = Modifier.fillMaxSize()) {
            if (isRefreshing || pullOffset > 100f) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .offset(y = 80.dp)
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(42.dp),
                        strokeWidth = 4.dp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            PullToRefreshContent(
                padding = innerPadding,
                habitState = habitState,
                viewModel = viewModel,
                scope = scope,
                onNavigateToAddHabit = { navController.navigate(Screen.AddEditHabit.createRoute("new")) },
                onNavigateToHabitDetail = { id -> navController.navigate(Screen.HabitDetail.createRoute(id)) },
                isRefreshing = isRefreshing,
                pullOffset = pullOffset,
                onPull = { offset -> pullOffset = offset },
                onRefresh = {
                    scope.launch {
                        isRefreshing = true
                        kotlinx.coroutines.delay(500)
                        isRefreshing = false
                    }
                }
            )
        }
    }
}

@Composable
private fun PullToRefreshContent(
    padding: PaddingValues,
    habitState: HabitState,
    viewModel: HabitViewModel,
    scope: CoroutineScope,
    onNavigateToAddHabit: () -> Unit,
    onNavigateToHabitDetail: (String) -> Unit,
    isRefreshing: Boolean,
    pullOffset: Float,
    onPull: (Float) -> Unit,
    onRefresh: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                var dragStartY = 0f

                detectVerticalDragGestures(
                    onDragStart = { offset ->
                        dragStartY = offset.y
                    },
                    onDragEnd = {
                        if (pullOffset > 160f) onRefresh()
                        onPull(0f)
                    },
                    onDragCancel = {
                        onPull(0f)
                    },
                    onVerticalDrag = { change, dragAmount ->
                        change.consume()
                        val newOffset = (pullOffset + dragAmount).coerceAtLeast(0f)
                        onPull(newOffset)
                    }
                )
            }
            .offset(y = (pullOffset / 8).dp)
    ) {
        if (habitState.isLoading && habitState.habits.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (habitState.habits.isEmpty()) {
            EmptyState(padding, onNavigateToAddHabit)
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "Today's Habits",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                items(habitState.habits) { habit ->
                    var isCheckedIn by remember { mutableStateOf(false) }
                    LaunchedEffect(habit.habitId) {
                        isCheckedIn = viewModel.isHabitCheckedInToday(habit.habitId)
                    }
                    HabitCard(
                        habit = habit,
                        isCheckedIn = isCheckedIn,
                        onCheckIn = {
                            scope.launch {
                                viewModel.checkInHabit(habit.habitId)
                                isCheckedIn = true
                            }
                        },
                        onClick = { onNavigateToHabitDetail(habit.habitId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyState(padding: PaddingValues, onNavigateToAddHabit: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "No Habits Yet",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Start building better habits today!",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onNavigateToAddHabit,
            modifier = Modifier.height(56.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Create Your First Habit",
                fontSize = 16.sp
            )
        }
    }
}