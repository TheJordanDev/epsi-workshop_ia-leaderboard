package fr.thejordan.coupedesquatresmaisons.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.thejordan.coupedesquatresmaisons.data.model.House
import fr.thejordan.coupedesquatresmaisons.data.remote.CreateHouseRequest
import fr.thejordan.coupedesquatresmaisons.data.repository.HouseRepository
import fr.thejordan.coupedesquatresmaisons.util.ApiErrorParser
import kotlinx.coroutines.launch

class CreateHouseViewModel(private val repo: HouseRepository = HouseRepository()): ViewModel() {
    var name = mutableStateOf("")
    var emblem = mutableStateOf("")
    var color = mutableStateOf("")
    var isLoading = mutableStateOf(false)
    var error = mutableStateOf<String?>(null)
    var success = mutableStateOf<House?>(null)

    fun createHouse() {
        viewModelScope.launch {
            isLoading.value = true
            error.value = null
            success.value = null
            try {
                val house = repo.createHouse(
                    CreateHouseRequest(
                        name.value.trim(),
                        emblem.value.trim(),
                        color.value.trim()
                    )
                )
                success.value = house
            } catch (e: Exception) {
                error.value = ApiErrorParser.parseError(e)
            } finally {
                isLoading.value = false
            }
        }
    }
}
