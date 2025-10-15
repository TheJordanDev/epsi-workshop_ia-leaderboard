package fr.thejordan.coupedesquatresmaisons

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import fr.thejordan.coupedesquatresmaisons.ui.navigation.AppNav
import fr.thejordan.coupedesquatresmaisons.ui.theme.CoupeDesQuatresMaisonsTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      CoupeDesQuatresMaisonsTheme(darkTheme = false) {
        AppNav()
      }
    }
  }
}
