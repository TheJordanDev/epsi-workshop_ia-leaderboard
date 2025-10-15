package fr.thejordan.coupedesquatresmaisons.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.thejordan.coupedesquatresmaisons.data.model.House
import fr.thejordan.coupedesquatresmaisons.data.repository.HouseRepository
import fr.thejordan.coupedesquatresmaisons.util.ApiErrorParser
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HousesViewModel(private val repo: HouseRepository = HouseRepository()): ViewModel() {
  var houses = mutableStateOf<List<House>>(emptyList())
  var error = mutableStateOf<String?>(null)
  var isLoading = mutableStateOf(false)

  fun loadHouses() {
    viewModelScope.launch {
      try {
        isLoading.value = true
        val startTime = System.currentTimeMillis()
        
        houses.value = repo.fetchHouses().sortedByDescending { house: House -> house.points }
        error.value = null
        
        // Délai minimum de 500ms pour une meilleure UX
        val elapsed = System.currentTimeMillis() - startTime
        if (elapsed < 500) {
          delay(500 - elapsed)
        }
      } catch (e: Exception) {
        error.value = ApiErrorParser.parseError(e)
      } finally {
        isLoading.value = false
      }
    }
  }
}
