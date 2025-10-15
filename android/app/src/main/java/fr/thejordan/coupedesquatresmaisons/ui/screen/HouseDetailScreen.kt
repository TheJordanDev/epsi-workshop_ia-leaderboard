package fr.thejordan.coupedesquatresmaisons.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import fr.thejordan.coupedesquatresmaisons.viewmodel.HouseDetailViewModel

@Composable
fun HouseDetailScreen(nav: NavController, id: Int, viewModel: HouseDetailViewModel = viewModel()) {
  LaunchedEffect(id) { viewModel.loadDetail(id) }
  val house by remember { viewModel.house }
  val events by remember { viewModel.events }
  val error by remember { viewModel.error }
  val isLoading by remember { viewModel.isLoading }
  
  SwipeRefresh(
    state = rememberSwipeRefreshState(isLoading),
    onRefresh = { viewModel.loadDetail(id) }
  ) {
    Column(
      Modifier
        .fillMaxSize()
        .background(Color(0xFF121212))
        .verticalScroll(rememberScrollState())
        .padding(16.dp)
    ) {
      house?.let {
        Text(
          text = "${it.emblem} ${it.name}",
          fontSize = 28.sp,
          fontWeight = FontWeight.Bold,
          color = Color.White
        )
        Spacer(Modifier.height(8.dp))
        Text(
          text = "Points : ${it.points}",
          fontSize = 20.sp,
          color = Color(0xFF64B5F6)
        )
        Spacer(Modifier.height(16.dp))
        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF2196F3))
            .clickable { nav.navigate("form/${it.id}") }
            .padding(horizontal = 24.dp, vertical = 12.dp)
        ) {
          Text(
            text = "Attribuer des points",
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            color = Color.White
          )
        }
      }
      Spacer(Modifier.height(24.dp))
      Text(
        text = "Historique",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White
      )
      Spacer(Modifier.height(8.dp))
      events.forEach {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFF1E1E1E))
            .padding(12.dp)
        ) {
          Column {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(
                text = it.description,
                fontSize = 16.sp,
                color = Color.White
              )
              Text(
                text = if (it.points > 0) "+${it.points}" else "${it.points}",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (it.points > 0) Color(0xFF66BB6A) else Color(0xFFEF5350)
              )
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
