package com.example.bancofalabellaventas.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView

private val DarkColorScheme = darkColorScheme(
    primary = VerdeFalabella,
    secondary = VerdeClaro,
    background = FondoOscuro,
    surface = FondoCard,
    onPrimary = Blanco,
    onSecondary = FondoOscuro,
    onBackground = TextoPrincipal,
    onSurface = TextoPrincipal,
    error = RojoBanco
)

@Composable
fun BancoFalabellaVentasTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = FondoOscuro.toArgb()
        }
    }

    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}