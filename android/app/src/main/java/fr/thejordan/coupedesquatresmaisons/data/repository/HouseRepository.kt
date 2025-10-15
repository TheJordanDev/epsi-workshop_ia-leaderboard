package fr.thejordan.coupedesquatresmaisons.data.repository

import fr.thejordan.coupedesquatresmaisons.data.remote.EventPostRequest
import fr.thejordan.coupedesquatresmaisons.data.remote.CreateHouseRequest
import fr.thejordan.coupedesquatresmaisons.data.remote.RetrofitClient
import fr.thejordan.coupedesquatresmaisons.util.unwrap

class HouseRepository {
  suspend fun fetchHouses() = RetrofitClient.api.getHouses().unwrap()
  suspend fun fetchHouse(id: Int) = RetrofitClient.api.getHouse(id).unwrap()
  suspend fun fetchEvents(houseId: Int) = RetrofitClient.api.getEvents(houseId).unwrap()
  suspend fun addEvent(req: EventPostRequest) = RetrofitClient.api.postEvent(req).unwrap()
  suspend fun addEventRaw(req: EventPostRequest) = RetrofitClient.api.postEvent(req)
  suspend fun createHouse(req: CreateHouseRequest) = RetrofitClient.api.createHouse(req).unwrap()
  suspend fun updateHouse(id: Int, name: String, emblem: String, color: String) =
    RetrofitClient.api.updateHouse(id, CreateHouseRequest(name, emblem, color)).unwrap()
  suspend fun deleteHouse(id: Int) = RetrofitClient.api.deleteHouse(id).unwrap()
}
