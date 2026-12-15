package pl.powder.fbmanager.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PostAdd
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pl.powder.fbmanager.data.PlannerPost

private val DemoBlue = Color(0xFF4776E6)
private val DemoPurple = Color(0xFF8E54E9)

@Composable
fun HomeScreen(
    padding: PaddingValues,
    plannerCount: Int,
    onNavigate: (DestinationRoute) -> Unit
) {
    ScreenContainer(padding) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(
                                MaterialTheme.colorScheme.primaryContainer,
                                MaterialTheme.colorScheme.tertiaryContainer
                            )
                        )
                    )
                    .padding(22.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    AssistChip(onClick = { onNavigate(DestinationRoute.COMMUNITY) },
                        label = { Text("WERSJA 0.2.0 · TRYB LOKALNY") },
                        leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) })
                    Text(
                        "Twoje centrum\nzarządzania stroną.",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        "Planuj, analizuj i trzymaj najważniejsze rzeczy w jednym miejscu.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { onNavigate(DestinationRoute.PLANNER) }) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Zaplanuj post")
                        }
                        OutlinedButton(onClick = { onNavigate(DestinationRoute.ANALYTICS) }) {
                            Text("Analityka")
                        }
                    }
                }
            }

            SectionHeading("Szybki podgląd", "Wartości przykładowe, niepobrane z Meta")
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricCard("1 284", "Obserwujący", "+8,4%", Modifier.weight(1f))
                MetricCard("24", "Publikacje", "30 dni", Modifier.weight(1f))
                MetricCard("6,2%", "Aktywność", "Demo", Modifier.weight(1f))
            }

            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Security, tint = MaterialTheme.colorScheme.primary, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Połączenie z Meta", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Spacer(Modifier.size(9.dp).clip(CircleShape).background(MaterialTheme.colorScheme.error))
                        Text("Niepołączono", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                    }
                    Text(
                        "Aplikacja działa obecnie lokalnie. Żadne dane Facebooka nie są pobierane ani publikowane.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedButton(onClick = { onNavigate(DestinationRoute.SECURITY) }, modifier = Modifier.fillMaxWidth()) {
                        Text("Zobacz status i wymagania integracji")
                    }
                }
            }

            SectionHeading("Twoje narzędzia", "Wybierz moduł, aby przejść dalej")
            ActionTile(
                icon = Icons.Default.Analytics,
                title = "Statystyki i wyniki",
                description = "Wskaźniki, wykres aktywności i porównanie okresów.",
                onClick = { onNavigate(DestinationRoute.ANALYTICS) }
            )
            ActionTile(
                icon = Icons.Default.CalendarMonth,
                title = "Planer publikacji",
                description = "$plannerCount zapisanych pomysłów i terminów na tym urządzeniu.",
                onClick = { onNavigate(DestinationRoute.PLANNER) }
            )
            ActionTile(
                icon = Icons.Default.Groups,
                title = "Społeczność",
                description = "Miejsce na przyszły panel komentarzy i wiadomości.",
                onClick = { onNavigate(DestinationRoute.COMMUNITY) }
            )
            SmallNote("Ważne: dane z kart pulpitu są wyłącznie przykładowe. Nie należy traktować ich jako statystyk prawdziwej strony.")
        }
    }
}

@Composable
fun AnalyticsScreen(padding: PaddingValues) {
    var period by rememberSaveable { mutableStateOf("7 dni") }
    val values = when (period) {
        "30 dni" -> listOf(22, 30, 26, 42, 38, 56, 49, 65, 58, 76, 69, 84)
        "90 dni" -> listOf(18, 24, 21, 33, 37, 31, 48, 45, 54, 61, 58, 78)
        else -> listOf(24, 38, 32, 54, 47, 72, 64)
    }
    ScreenContainer(padding) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionHeading("Przegląd wyników", "Panel demonstracyjny z przykładowymi danymi")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("7 dni", "30 dni", "90 dni").forEach { option ->
                    FilterChip(
                        selected = period == option,
                        onClick = { period = option },
                        label = { Text(option) }
                    )
                }
            }
            Card {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("Aktywność w czasie", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text("Wizualizacja poglądowa · $period", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    DemoBarChart(values)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Początek okresu", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("Koniec okresu", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricCard("1 284", "Obserwujący", "+8,4%", Modifier.weight(1f))
                MetricCard("3 820", "Zasięg", "+12%", Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MetricCard("246", "Interakcje", "Demo", Modifier.weight(1f))
                MetricCard("6,2%", "Wskaźnik", "Demo", Modifier.weight(1f))
            }
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Default.TipsAndUpdates, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondaryContainer)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Jak czytać te dane?", fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer)
                        Text(
                            "To przykładowy układ analityki. Po zatwierdzeniu integracji można go podłączyć do danych, do których Meta przyzna aplikacji dostęp.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PlannerScreen(
    padding: PaddingValues,
    posts: List<PlannerPost>,
    onAdd: (PlannerPost) -> Unit,
    onDelete: (Long) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    ScreenContainer(padding) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Plan publikacji", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Zapisuj pomysły i planowane terminy lokalnie.", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Button(onClick = { showDialog = true }) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Dodaj")
                }
            }
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)) {
                Row(Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.onTertiaryContainer)
                    Text(
                        "Planer nie publikuje postów automatycznie i nie wysyła ich do Facebooka. To prywatna lista robocza zapisana na tym urządzeniu.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }
            if (posts.isEmpty()) {
                EmptyState(
                    icon = Icons.Default.PostAdd,
                    title = "Plan jest jeszcze pusty",
                    description = "Dodaj pierwszy pomysł. Możesz zapisać treść i orientacyjny termin publikacji."
                )
                OutlinedButton(onClick = { showDialog = true }, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Utwórz pierwszy wpis")
                }
            } else {
                Text("Zapisane wpisy · ${posts.size}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                posts.forEach { post ->
                    Card {
                        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(post.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(14.dp),
                                            tint = MaterialTheme.colorScheme.primary)
                                        Spacer(Modifier.width(5.dp))
                                        Text(post.plannedFor, style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                                IconButton(onClick = { onDelete(post.id) }) {
                                    Icon(Icons.Default.DeleteOutline, contentDescription = "Usuń wpis", tint = MaterialTheme.colorScheme.error)
                                }
                            }
                            if (post.body.isNotBlank()) {
                                Text(post.body, style = MaterialTheme.typography.bodyMedium, maxLines = 5,
                                    overflow = TextOverflow.Ellipsis)
                            }
                            AssistChip(onClick = { }, label = { Text("Lokalna notatka") })
                        }
                    }
                }
            }
        }
    }

    if (showDialog) {
        AddPlannerDialog(
            onDismiss = { showDialog = false },
            onSave = { title, body, date ->
                onAdd(PlannerPost(System.currentTimeMillis(), title.trim(), body.trim(), date.trim().ifBlank { "Termin do ustalenia" }))
                showDialog = false
            }
        )
    }
}

@Composable
private fun AddPlannerDialog(
    onDismiss: () -> Unit,
    onSave: (String, String, String) -> Unit
) {
    var title by rememberSaveable { mutableStateOf("") }
    var body by rememberSaveable { mutableStateOf("") }
    var date by rememberSaveable { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nowy wpis w planerze") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Tytuł / temat") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = body,
                    onValueChange = { body = it },
                    label = { Text("Treść lub pomysł") },
                    minLines = 3,
                    maxLines = 5,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = date,
                    onValueChange = { date = it },
                    label = { Text("Termin, np. 20.12.2026, 18:00") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onSave(title, body, date) }, enabled = title.isNotBlank()) {
                Text("Zapisz lokalnie")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Anuluj") } }
    )
}

@Composable
fun CommunityScreen(padding: PaddingValues) {
    ScreenContainer(padding) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionHeading("Centrum społeczności", "Przygotowane pod przyszłe funkcje Meta")
            EmptyState(
                icon = Icons.Default.Groups,
                title = "Brak połączenia ze stroną",
                description = "Po skonfigurowaniu oficjalnej integracji i uzyskaniu odpowiednich uprawnień będzie można wyświetlać dostępne komentarze, wiadomości i informacje o odbiorcach."
            )
            ActionTile(
                icon = Icons.Default.PostAdd,
                title = "Komentarze",
                description = "Moduł oczekuje na bezpieczne źródło danych z API.",
                onClick = { }
            )
            ActionTile(
                icon = Icons.Default.Groups,
                title = "Odbiorcy i społeczność",
                description = "Zakres danych będzie zależał od uprawnień przyznanych aplikacji.",
                onClick = { }
            )
            ActionTile(
                icon = Icons.Default.NotificationsActive,
                title = "Przypomnienia",
                description = "W tej wersji można korzystać z lokalnego planera. Powiadomienia systemowe to kolejny etap.",
                onClick = { }
            )
            SmallNote("Aplikacja nie odczytuje prywatnych wiadomości ani komentarzy bez oficjalnego dostępu i odpowiednich uprawnień.")
        }
    }
}

@Composable
fun MoreScreen(padding: PaddingValues, onSecurity: () -> Unit, onSettings: () -> Unit) {
    ScreenContainer(padding) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionHeading("Więcej", "Konfiguracja i informacje o aplikacji")
            ActionTile(Icons.Default.Security, "Centrum bezpieczeństwa", "Status integracji, prywatność i dane lokalne.", onSecurity)
            ActionTile(Icons.Default.Settings, "Ustawienia", "Motyw aplikacji i preferencje wyglądu.", onSettings)
            Card {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Powder FB Manager", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Wersja 0.2.0 · Android · Kotlin · Jetpack Compose", style = MaterialTheme.typography.bodySmall)
                    Text("Projekt rozwijany jako osobisty panel do organizacji pracy nad stroną.",
                        style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            SmallNote("Nazwa Facebook i Meta należą do ich właścicieli. Powder FB Manager jest niezależnym projektem i nie jest oficjalną aplikacją Meta.")
        }
    }
}

@Composable
fun SecurityScreen(padding: PaddingValues, onClearPlanner: () -> Unit) {
    ScreenContainer(padding) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            SectionHeading("Bezpieczeństwo i prywatność", "Stan funkcji w wersji 0.2.0")
            StatusRow("Połączenie z Meta", "Nie skonfigurowano", false)
            StatusRow("Token dostępu", "Nie zapisano", true)
            StatusRow("Planer lokalny", "Dane zapisane na urządzeniu", true)
            StatusRow("Automatyczna publikacja", "Niedostępna", false)
            Card {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Icon(Icons.Default.Shield, contentDescription = null, tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(30.dp))
                    Text("Zasady bezpieczeństwa projektu", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    BulletLine("Nie wpisuj hasła do Facebooka w tej aplikacji.")
                    BulletLine("Logowanie powinno odbywać się przez oficjalny przepływ OAuth.")
                    BulletLine("Aplikacja powinna żądać tylko uprawnień niezbędnych do konkretnej funkcji.")
                    BulletLine("Tokeny należy chronić i obsługiwać ich wygaśnięcie oraz cofnięcie dostępu.")
                    BulletLine("Nie wysyłaj tokenów, haseł ani danych prywatnych do logów.")
                }
            }
            Card {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Dane lokalne", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text("Planer przechowuje tylko tytuły, treści notatek i terminy w pamięci aplikacji na tym urządzeniu.",
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    OutlinedButton(onClick = onClearPlanner, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Default.DeleteOutline, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Usuń wszystkie wpisy planera")
                    }
                }
            }
            SmallNote("Przed publikacją aplikacji należy dodać politykę prywatności, przetestować przechowywanie danych i skonfigurować bezpieczną obsługę logowania.")
        }
    }
}

@Composable
fun SettingsScreen(
    padding: PaddingValues,
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    ScreenContainer(padding) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionHeading("Wygląd", "Wybierz sposób wyświetlania aplikacji")
            Card {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Motyw aplikacji", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    ThemeMode.entries.forEach { option ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(option.label, style = MaterialTheme.typography.bodyLarge)
                            FilterChip(
                                selected = themeMode == option,
                                onClick = { onThemeModeChange(option) },
                                label = { Text(if (themeMode == option) "Wybrano" else "Wybierz") }
                            )
                        }
                    }
                }
            }
            Card {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Informacje", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text("Wersja: 0.2.0 (versionCode 3)", style = MaterialTheme.typography.bodyMedium)
                    Text("Minimalny Android: 8.0 (API 26)", style = MaterialTheme.typography.bodyMedium)
                    Text("Interfejs: Jetpack Compose + Material 3", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

enum class DestinationRoute { ANALYTICS, PLANNER, COMMUNITY, SECURITY }

@Composable
private fun ScreenContainer(padding: PaddingValues, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) { content() }
}

@Composable
private fun SectionHeading(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun MetricCard(value: String, label: String, hint: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(hint, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun ActionTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(onClick = onClick) {
        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier.size(44.dp).clip(RoundedCornerShape(14.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondaryContainer)
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(description, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun DemoBarChart(values: List<Int>) {
    val barColor = MaterialTheme.colorScheme.primary
    val trackColor = MaterialTheme.colorScheme.surfaceContainerHighest
    Canvas(Modifier.fillMaxWidth().height(150.dp)) {
        val max = (values.maxOrNull() ?: 1).toFloat().coerceAtLeast(1f)
        val slotWidth = size.width / values.size
        val barWidth = slotWidth * 0.48f
        values.forEachIndexed { index, value ->
            val left = index * slotWidth + (slotWidth - barWidth) / 2f
            drawRoundRect(
                color = trackColor,
                topLeft = Offset(left, 0f),
                size = Size(barWidth, size.height),
                cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f)
            )
            val barHeight = (value / max) * size.height * 0.92f
            drawRoundRect(
                color = barColor,
                topLeft = Offset(left, size.height - barHeight),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f)
            )
        }
    }
}

@Composable
private fun EmptyState(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String
) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
        Column(
            Modifier.fillMaxWidth().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(Modifier.size(62.dp).clip(CircleShape).background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(30.dp),
                    tint = MaterialTheme.colorScheme.onSecondaryContainer)
            }
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(description, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun StatusRow(title: String, status: String, positive: Boolean) {
    Card {
        Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                if (positive) Icons.Default.CheckCircle else Icons.Default.Info,
                contentDescription = null,
                tint = if (positive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(status, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun BulletLine(text: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
        Text("•", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text(text, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun SmallNote(text: String) {
    Text(
        text,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp, vertical = 2.dp),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}
