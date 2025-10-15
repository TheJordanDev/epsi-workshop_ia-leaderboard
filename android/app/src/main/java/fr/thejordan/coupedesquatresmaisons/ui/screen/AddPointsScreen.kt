package fr.thejordan.coupedesquatresmaisons.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import fr.thejordan.coupedesquatresmaisons.viewmodel.HouseDetailViewModel

@Composable
fun AddPointsScreen(nav: NavController, houseId: Int, viewModel: HouseDetailViewModel = viewModel()) {
  var points by remember { mutableStateOf("") }
  var desc by remember { mutableStateOf("") }
  val error by remember { viewModel.error }
  val addPointsSuccess by remember { viewModel.addPointsSuccess }
  
  // Réinitialiser les états quand on entre dans l'écran
  LaunchedEffect(Unit) {
    viewModel.error.value = null
    viewModel.addPointsSuccess.value = false
  }
  
  // Retourner en arrière si le succès
  LaunchedEffect(addPointsSuccess) {
    if (addPointsSuccess) {
      nav.popBackStack()
    }
  }

  Column(
    Modifier
      .fillMaxSize()
      .background(Color(0xFF121212))
      .padding(16.dp)
  ) {
    Text(
      text = "Attribuer des points",
      fontSize = 28.sp,
      fontWeight = FontWeight.Bold,
      color = Color.White
    )
    Spacer(Modifier.height(24.dp))
    
    // Champ Points
    Text(
      text = "Points",
      fontSize = 14.sp,
      fontWeight = FontWeight.Medium,
      color = Color(0xFFB0B0B0)
    )
    Spacer(Modifier.height(4.dp))
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(8.dp))
        .background(Color(0xFF1E1E1E))
        .border(1.dp, Color(0xFF2C2C2C), RoundedCornerShape(8.dp))
        .padding(16.dp)
    ) {
      BasicTextField(
        value = points,
        onValueChange = { points = it },
        textStyle = TextStyle(fontSize = 16.sp, color = Color.White),
        cursorBrush = SolidColor(Color(0xFFE0E0E0)),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
      )
      if (points.isEmpty()) {
        Text(
          text = "Entrez le nombre de points",
          fontSize = 16.sp,
          color = Color(0xFF757575)
        )
      }
    }
    
    Spacer(Modifier.height(16.dp))
    
    // Champ Description
    Text(
      text = "Description",
      fontSize = 14.sp,
      fontWeight = FontWeight.Medium,
      color = Color(0xFFB0B0B0)
    )
    Spacer(Modifier.height(4.dp))
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(8.dp))
        .background(Color(0xFF1E1E1E))
        .border(1.dp, Color(0xFF2C2C2C), RoundedCornerShape(8.dp))
        .padding(16.dp)
    ) {
      BasicTextField(
        value = desc,
        onValueChange = { desc = it },
        textStyle = TextStyle(fontSize = 16.sp, color = Color.White),
        cursorBrush = SolidColor(Color(0xFFE0E0E0)),
        modifier = Modifier.fillMaxWidth()
      )
      if (desc.isEmpty()) {
        Text(
          text = "Entrez une description",
          fontSize = 16.sp,
          color = Color(0xFF757575)
        )
      }
    }
    
    Spacer(Modifier.height(24.dp))
    
    // Bouton Valider
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(8.dp))
        .background(Color(0xFF4CAF50))
        .clickable {
          val pointsValue = points.toIntOrNull() ?: 0
          if (pointsValue != 0 && desc.isNotBlank()) {
            viewModel.addPoints(houseId, pointsValue, desc)
          }
        }
        .padding(vertical = 16.dp)
    ) {
      Text(
        text = "Valider",
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White,
        modifier = Modifier.fillMaxWidth(),
        textAlign = androidx.compose.ui.text.style.TextAlign.Center
      )
    }
    
    error?.let {
      Spacer(Modifier.height(16.dp))
      Text(
        text = "Erreur : $it",
        color = Color(0xFFEF5350),
        fontSize = 14.sp
      )
    }
  }
}
