package pl.powder.fbmanager.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pl.powder.fbmanager.data.PlannerPost
import pl.powder.fbmanager.data.PlannerStorage

/** Appearance preference for the whole application. */
enum class ThemeMode(val label: String) {
    SYSTEM("Systemowy"), LIGHT("Jasny"), DARK("Ciemny")
}

private enum class Destination(val title: String) {
    HOME("Pulpit"), ANALYTICS("Statystyki"), PLANNER("Planer"), COMMUNITY("Społeczność"),
    MORE("Więcej"), SECURITY("Bezpieczeństwo"), SETTINGS("Ustawienia")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PowderRoot(
    storage: PlannerStorage,
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    var currentName by rememberSaveable { mutableStateOf(Destination.HOME.name) }
    val current = runCatching { Destination.valueOf(currentName) }.getOrDefault(Destination.HOME)
    var plannerPosts by remember { mutableStateOf(storage.load()) }
    var showClearDialog by remember { mutableStateOf(false) }

    fun navigate(destination: Destination) {
        currentName = destination.name
    }

    fun addPost(post: PlannerPost) {
        plannerPosts = listOf(post) + plannerPosts
        storage.save(plannerPosts)
    }

    fun deletePost(id: Long) {
        plannerPosts = plannerPosts.filterNot { it.id == id }
        storage.save(plannerPosts)
    }

    BackHandler(enabled = current == Destination.SECURITY || current == Destination.SETTINGS) {
        navigate(Destination.MORE)
    }

    val isMainDestination = current in listOf(
        Destination.HOME, Destination.ANALYTICS, Destination.PLANNER,
        Destination.COMMUNITY, Destination.MORE
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                        Text("POWDER", style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary)
                        Text(current.title, style = MaterialTheme.typography.titleLarge)
                    }
                },
                navigationIcon = {
                    if (!isMainDestination) {
                        IconButton(onClick = { navigate(Destination.MORE) }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Wróć")
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (isMainDestination) {
                NavigationBar {
                    NavigationBarItem(
                        selected = current == Destination.HOME,
                        onClick = { navigate(Destination.HOME) },
                        icon = { Icon(Icons.Default.Home, contentDescription = null) },
                        label = { Text("Start") }
                    )
                    NavigationBarItem(
                        selected = current == Destination.ANALYTICS,
                        onClick = { navigate(Destination.ANALYTICS) },
                        icon = { Icon(Icons.Default.Analytics, contentDescription = null) },
                        label = { Text("Wyniki") }
                    )
                    NavigationBarItem(
                        selected = current == Destination.PLANNER,
                        onClick = { navigate(Destination.PLANNER) },
                        icon = { Icon(Icons.Default.CalendarMonth, contentDescription = null) },
                        label = { Text("Planer") }
                    )
                    NavigationBarItem(
                        selected = current == Destination.COMMUNITY,
                        onClick = { navigate(Destination.COMMUNITY) },
                        icon = { Icon(Icons.Default.Groups, contentDescription = null) },
                        label = { Text("Społeczność") }
                    )
                    NavigationBarItem(
                        selected = current == Destination.MORE,
                        onClick = { navigate(Destination.MORE) },
                        icon = { Icon(Icons.Default.MoreHoriz, contentDescription = null) },
                        label = { Text("Więcej") }
                    )
                }
            }
        }
    ) { innerPadding ->
        when (current) {
            Destination.HOME -> HomeScreen(
                padding = innerPadding,
                plannerCount = plannerPosts.size,
                onNavigate = { route ->
                    navigate(
                        when (route) {
                            DestinationRoute.ANALYTICS -> Destination.ANALYTICS
                            DestinationRoute.PLANNER -> Destination.PLANNER
                            DestinationRoute.COMMUNITY -> Destination.COMMUNITY
                            DestinationRoute.SECURITY -> Destination.SECURITY
                        }
                    )
                }
            )
            Destination.ANALYTICS -> AnalyticsScreen(innerPadding)
            Destination.PLANNER -> PlannerScreen(
                padding = innerPadding,
                posts = plannerPosts,
                onAdd = ::addPost,
                onDelete = ::deletePost
            )
            Destination.COMMUNITY -> CommunityScreen(innerPadding)
            Destination.MORE -> MoreScreen(
                padding = innerPadding,
                onSecurity = { navigate(Destination.SECURITY) },
                onSettings = { navigate(Destination.SETTINGS) }
            )
            Destination.SECURITY -> SecurityScreen(
                padding = innerPadding,
                onClearPlanner = { showClearDialog = true }
            )
            Destination.SETTINGS -> SettingsScreen(
                padding = innerPadding,
                themeMode = themeMode,
                onThemeModeChange = onThemeModeChange
            )
        }
    }

    if (showClearDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text("Usunąć lokalny planer?") },
            text = { Text("Ta operacja usunie zapisane w tej aplikacji pomysły i terminy. Nie wpływa na Facebooka.") },
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = {
                    storage.clear()
                    plannerPosts = emptyList()
                    showClearDialog = false
                }) { Text("Usuń dane planera") }
            },
            dismissButton = {
                androidx.compose.material3.TextButton(onClick = { showClearDialog = false }) {
                    Text("Anuluj")
                }
            }
        )
    }
}
