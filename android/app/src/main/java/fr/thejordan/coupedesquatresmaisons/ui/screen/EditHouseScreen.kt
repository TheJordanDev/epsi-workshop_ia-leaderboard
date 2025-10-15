package fr.thejordan.coupedesquatresmaisons.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import fr.thejordan.coupedesquatresmaisons.viewmodel.EditHouseViewModel

@Composable
fun EditHouseScreen(nav: NavController, houseId: Int, viewModel: EditHouseViewModel = viewModel()) {
    val house by viewModel.house
    val name by viewModel.name
    val emblem by viewModel.emblem
    val color by viewModel.color
    val isLoading by viewModel.isLoading
    val error by viewModel.error
    val success by viewModel.success
    val deleted by viewModel.deleted

    LaunchedEffect(houseId) {
        viewModel.loadHouse(houseId)
    }
    LaunchedEffect(success) {
        if (success) nav.popBackStack()
    }
    LaunchedEffect(deleted) {
        if (deleted) nav.popBackStack()
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(16.dp)
    ) {
        Text(
            text = "Modifier la maison",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(Modifier.height(24.dp))

        // Nom
        Text(text = "Nom", color = Color(0xFFB0B0B0), fontWeight = FontWeight.Medium)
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
                value = name,
                onValueChange = { viewModel.name.value = it },
                textStyle = TextStyle(fontSize = 16.sp, color = Color.White),
                cursorBrush = SolidColor(Color(0xFFE0E0E0)),
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(Modifier.height(16.dp))

        // Emoji
        Text(text = "Emoji", color = Color(0xFFB0B0B0), fontWeight = FontWeight.Medium)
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
                value = emblem,
                onValueChange = { viewModel.emblem.value = it },
                textStyle = TextStyle(fontSize = 16.sp, color = Color.White),
                cursorBrush = SolidColor(Color(0xFFE0E0E0)),
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(Modifier.height(16.dp))

        // Couleur
        Text(text = "Couleur (hex)", color = Color(0xFFB0B0B0), fontWeight = FontWeight.Medium)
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
                value = color,
                onValueChange = { viewModel.color.value = it },
                textStyle = TextStyle(fontSize = 16.sp, color = Color.White),
                cursorBrush = SolidColor(Color(0xFFE0E0E0)),
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(Modifier.height(24.dp))

        // Bouton Valider
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF4CAF50))
                .clickable(enabled = !isLoading) {
                    viewModel.updateHouse(houseId)
                }
                .padding(vertical = 16.dp)
        ) {
            Text(
                text = if (isLoading) "Mise à jour..." else "Valider",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(Modifier.height(16.dp))
        // Bouton Supprimer
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFEF5350))
                .clickable(enabled = !isLoading) {
                    viewModel.deleteHouse(houseId)
                }
                .padding(vertical = 16.dp)
        ) {
            Text(
                text = "Supprimer",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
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
