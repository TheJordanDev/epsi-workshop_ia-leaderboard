package fr.thejordan.coupedesquatresmaisons.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import fr.thejordan.coupedesquatresmaisons.viewmodel.HousesViewModel

@Composable
fun LeaderboardScreen(nav: NavController, viewModel: HousesViewModel = viewModel()) {
  LaunchedEffect(Unit) { viewModel.loadHouses() }
  val houses by remember { viewModel.houses }
  val isLoading by remember { viewModel.isLoading }
  val error by remember { viewModel.error }
  
  SwipeRefresh(
    state = rememberSwipeRefreshState(isLoading),
    onRefresh = { viewModel.loadHouses() }
  ) {
    Column(
      Modifier
        .fillMaxSize()
        .background(Color(0xFF121212))
        .verticalScroll(rememberScrollState())
        .padding(16.dp)
    ) {
      Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "Classement des Maisons",
          fontSize = 28.sp,
          fontWeight = FontWeight.Bold,
          color = Color.White,
          modifier = Modifier.weight(1f)
        )
        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF4CAF50))
            .clickable { nav.navigate("createHouse") }
            .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
          Text(
            text = "+ Maison",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
          )
        }
      }
      Spacer(Modifier.height(16.dp))
      houses.forEach { house ->
        key(house.id) {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 8.dp)
              .clip(RoundedCornerShape(8.dp))
              .background(Color(0xFF1E1E1E))
              .border(1.dp, Color(0xFF2C2C2C), RoundedCornerShape(8.dp))
              .padding(16.dp)
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.fillMaxWidth()
            ) {
              Text(
                text = house.emblem,
                fontSize = 32.sp,
                color = Color.White,
                modifier = Modifier.clickable { nav.navigate("house/${house.id}") }
              )
              Spacer(Modifier.width(12.dp))
              Text(
                text = house.name,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White,
                modifier = Modifier.clickable { nav.navigate("house/${house.id}") }
              )
              Spacer(Modifier.weight(1f))
              Text(
                text = "${house.points} pts",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF64B5F6),
                modifier = Modifier.clickable { nav.navigate("house/${house.id}") }
              )
              Spacer(Modifier.width(8.dp))
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(6.dp))
                  .background(Color(0xFF1976D2))
                  .clickable { nav.navigate("editHouse/${house.id}") }
                  .padding(horizontal = 10.dp, vertical = 6.dp)
              ) {
                Text(
                  text = "✏️",
                  color = Color.White,
                  fontSize = 16.sp
                )
              }
            }
          }
        }
      }
      error?.let {
        Text(
          text = "Erreur : $it",
          color = Color(0xFFEF5350),
          modifier = Modifier.padding(top = 16.dp)
        )
      }
    }
  }
}
