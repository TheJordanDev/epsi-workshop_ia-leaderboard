package fr.thejordan.coupedesquatresmaisons.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColors = lightColorScheme(
  primary = GryffindorRed,
  secondary = SlytherinGreen,
  tertiary = RavenclawBlue,
  background = Color(0xFFFFFBF0),
  surface = Color.White,
  onPrimary = Color.White,
  onSecondary = Color.White,
  onTertiary = Color.White,
  onBackground = Color(0xFF1C1B1F),
  onSurface = Color(0xFF1C1B1F),
  onSurfaceVariant = Color(0xFF49454F)
)

private val DarkColors = darkColorScheme(
  primary = GryffindorRed,
  secondary = SlytherinGreen,
  tertiary = RavenclawBlue,
  background = Color(0xFF1C1B1F),
  surface = Color(0xFF1C1B1F),
  onPrimary = Color.White,
  onSecondary = Color.White,
  onTertiary = Color.White,
  onBackground = Color(0xFFE6E1E5),
  onSurface = Color(0xFFE6E1E5),
  onSurfaceVariant = Color(0xFFCAC4D0)
)

@Composable
fun CoupeDesQuatresMaisonsTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) DarkColors else LightColors
  
  val view = LocalView.current
  if (!view.isInEditMode) {
    SideEffect {
      val window = (view.context as Activity).window
      window.statusBarColor = colorScheme.background.toArgb()
      WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
    }
  }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}
