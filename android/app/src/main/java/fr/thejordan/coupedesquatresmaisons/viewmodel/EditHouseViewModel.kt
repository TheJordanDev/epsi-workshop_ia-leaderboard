package fr.thejordan.coupedesquatresmaisons.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.thejordan.coupedesquatresmaisons.data.model.House
import fr.thejordan.coupedesquatresmaisons.data.remote.CreateHouseRequest
import fr.thejordan.coupedesquatresmaisons.data.repository.HouseRepository
import fr.thejordan.coupedesquatresmaisons.util.ApiErrorParser
import kotlinx.coroutines.launch

class EditHouseViewModel(private val repo: HouseRepository = HouseRepository()): ViewModel() {
    var house = mutableStateOf<House?>(null)
    var name = mutableStateOf("")
    var emblem = mutableStateOf("")
    var color = mutableStateOf("")
    var isLoading = mutableStateOf(false)
    var error = mutableStateOf<String?>(null)
    var success = mutableStateOf<Boolean>(false)
    var deleted = mutableStateOf<Boolean>(false)

    fun loadHouse(id: Int) {
        viewModelScope.launch {
            isLoading.value = true
            error.value = null
            try {
                val h = repo.fetchHouse(id)
                house.value = h
                name.value = h.name
                emblem.value = h.emblem
                color.value = h.color
            } catch (e: Exception) {
                error.value = ApiErrorParser.parseError(e)
            } finally {
                isLoading.value = false
            }
        }
    }

    fun updateHouse(id: Int) {
        viewModelScope.launch {
            isLoading.value = true
            error.value = null
            try {
                val h = repo.updateHouse(id, name.value.trim(), emblem.value.trim(), color.value.trim())
                house.value = h
                success.value = true
            } catch (e: Exception) {
                error.value = ApiErrorParser.parseError(e)
            } finally {
                isLoading.value = false
            }
        }
    }

    fun deleteHouse(id: Int) {
        viewModelScope.launch {
            isLoading.value = true
            error.value = null
            try {
                repo.deleteHouse(id)
                deleted.value = true
            } catch (e: Exception) {
                error.value = ApiErrorParser.parseError(e)
            } finally {
                isLoading.value = false
            }
        }
    }
}
