package fr.thejordan.coupedesquatresmaisons.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import fr.thejordan.coupedesquatresmaisons.ui.screen.AddPointsScreen
import fr.thejordan.coupedesquatresmaisons.ui.screen.HouseDetailScreen
import fr.thejordan.coupedesquatresmaisons.ui.screen.LeaderboardScreen
import fr.thejordan.coupedesquatresmaisons.ui.screen.CreateHouseScreen
import fr.thejordan.coupedesquatresmaisons.ui.screen.EditHouseScreen

@Composable
fun AppNav() {
  val navController = rememberNavController()
  NavHost(navController, startDestination = "leaderboard") {
    composable("leaderboard") { LeaderboardScreen(navController) }
    composable(
      "house/{id}",
      arguments = listOf(navArgument("id") { type = NavType.IntType })
    ) { entry ->
      val id = entry.arguments?.getInt("id") ?: 0
      HouseDetailScreen(navController, id)
    }
    composable(
      "form/{id}",
      arguments = listOf(navArgument("id") { type = NavType.IntType })
    ) { entry ->
      val id = entry.arguments?.getInt("id") ?: 0
      AddPointsScreen(navController, id)
    }
    composable("createHouse") { CreateHouseScreen(navController) }
    composable(
      "editHouse/{id}",
      arguments = listOf(navArgument("id") { type = NavType.IntType })
    ) { entry ->
      val id = entry.arguments?.getInt("id") ?: 0
      EditHouseScreen(navController, id)
    }
  }
}
