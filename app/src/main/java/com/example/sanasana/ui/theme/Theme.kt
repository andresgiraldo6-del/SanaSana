
package com.example.sanasana.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(

    primary = VerdePrincipal,
    onPrimary = Color.White,
    primaryContainer = VerdeClaro,
    onPrimaryContainer = VerdeOscuro,

    secondary = TextoSecundario,
    onSecondary = Color.White,
    secondaryContainer = VerdeClaro,
    onSecondaryContainer = TextoOscuro,

    tertiary = VerdeOscuro,
    onTertiary = Color.White,
    tertiaryContainer = VerdeClaro,
    onTertiaryContainer = VerdeOscuro,

    background = FondoClaro,
    onBackground = TextoOscuro,

    surface = SuperficieClara,
    onSurface = TextoOscuro,

    surfaceVariant = VerdeClaro,
    onSurfaceVariant = TextoSecundario,

    surfaceContainer = Color(0xFFEAF2ED),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerHigh = Color(0xFFE2EEE6),
    surfaceContainerHighest = Color(0xFFD7EDE1),

    surfaceTint = VerdePrincipal,

    outline = Color(0xFF8CA69A),
    outlineVariant = Color(0xFFCADBD0),

    error = RojoError,
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002)
)

private val DarkColorScheme = darkColorScheme(

    primary = VerdeMenta,
    onPrimary = VerdeOscuro,
    primaryContainer = VerdeOscuro,
    onPrimaryContainer = VerdeClaro,

    secondary = VerdeMenta,
    onSecondary = VerdeOscuro,
    secondaryContainer = Color(0xFF29473C),
    onSecondaryContainer = VerdeClaro,

    tertiary = VerdeMenta,
    onTertiary = VerdeOscuro,
    tertiaryContainer = Color(0xFF29473C),
    onTertiaryContainer = VerdeClaro,

    background = FondoOscuro,
    onBackground = Color.White,

    surface = SuperficieOscura,
    onSurface = Color.White,

    surfaceVariant = Color(0xFF29473C),
    onSurfaceVariant = VerdeClaro,

    surfaceContainer = Color(0xFF20332B),
    surfaceContainerLow = Color(0xFF192A24),
    surfaceContainerLowest = Color(0xFF101D19),
    surfaceContainerHigh = Color(0xFF29473C),
    surfaceContainerHighest = Color(0xFF345347),

    surfaceTint = VerdeMenta,

    outline = Color(0xFF78998A),
    outlineVariant = Color(0xFF345347),

    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6)
)

@Composable
fun SanaSanaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
