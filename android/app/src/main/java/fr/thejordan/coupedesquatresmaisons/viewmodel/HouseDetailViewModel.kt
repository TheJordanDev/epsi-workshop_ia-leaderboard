package fr.thejordan.coupedesquatresmaisons.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.thejordan.coupedesquatresmaisons.data.model.Event
import fr.thejordan.coupedesquatresmaisons.data.model.House
import fr.thejordan.coupedesquatresmaisons.data.remote.EventPostRequest
import fr.thejordan.coupedesquatresmaisons.data.repository.HouseRepository
import fr.thejordan.coupedesquatresmaisons.util.ApiErrorParser
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HouseDetailViewModel(private val repo: HouseRepository = HouseRepository()): ViewModel() {
  var house = mutableStateOf<House?>(null)
  var events = mutableStateOf<List<Event>>(emptyList())
  var error = mutableStateOf<String?>(null)
  var isLoading = mutableStateOf(false)
  var addPointsSuccess = mutableStateOf(false)

  fun loadDetail(id: Int) {
    viewModelScope.launch {
      try {
        isLoading.value = true
        val startTime = System.currentTimeMillis()
        
        house.value = repo.fetchHouse(id)
        events.value = repo.fetchEvents(id)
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

  fun addPoints(houseId: Int, points: Int, desc: String) {
    viewModelScope.launch {
      try {
        error.value = null
        addPointsSuccess.value = false
        val response = repo.addEventRaw(EventPostRequest(houseId, points, desc))
        if (response.isSuccessful) {
          house.value = repo.fetchHouse(houseId)
          events.value = repo.fetchEvents(houseId)
          addPointsSuccess.value = true
        } else {
          val errorMsg = response.errorBody()?.string()
          error.value = ApiErrorParser.parseRaw(errorMsg ?: "") ?: "Erreur inconnue"
          addPointsSuccess.value = false
        }
      } catch (e: Exception) {
        error.value = ApiErrorParser.parseError(e)
        addPointsSuccess.value = false
      }
    }
  }
}