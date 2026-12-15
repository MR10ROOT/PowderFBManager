package pl.powder.fbmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import android.os.Build
import pl.powder.fbmanager.data.PlannerStorage
import pl.powder.fbmanager.ui.PowderRoot
import pl.powder.fbmanager.ui.ThemeMode

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PowderFBManagerApp() }
    }
}

@Composable
private fun PowderFBManagerApp() {
    val context = LocalContext.current
    val storage = remember(context) { PlannerStorage(context.applicationContext) }
    var themeModeName by rememberSaveable { mutableStateOf(storage.loadThemeMode()) }
    val themeMode = runCatching { ThemeMode.valueOf(themeModeName) }.getOrDefault(ThemeMode.SYSTEM)
    val systemDark = isSystemInDarkTheme()
    val useDark = when (themeMode) {
        ThemeMode.SYSTEM -> systemDark
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val useDynamic = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val colorScheme = when {
        useDynamic && useDark -> dynamicDarkColorScheme(context)
        useDynamic -> dynamicLightColorScheme(context)
        useDark -> darkColorScheme()
        else -> lightColorScheme()
    }

    MaterialTheme(colorScheme = colorScheme) {
        Surface(color = MaterialTheme.colorScheme.background) {
            PowderRoot(
                storage = storage,
                themeMode = themeMode,
                onThemeModeChange = {
                    storage.saveThemeMode(it.name)
                    themeModeName = it.name
                }
            )
        }
    }
}
