package fr.thejordan.coupedesquatresmaisons.data.remote

import fr.thejordan.coupedesquatresmaisons.data.model.Event
import fr.thejordan.coupedesquatresmaisons.data.model.House
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
  @GET("/houses")
  suspend fun getHouses(): Response<List<House>>

  @GET("/houses/{id}")
  suspend fun getHouse(@Path("id") id: Int): Response<House>

  @GET("/houses/{id}/events")
  suspend fun getEvents(@Path("id") id: Int): Response<List<Event>>

  @POST("/events")
  suspend fun postEvent(@Body body: EventPostRequest): Response<Event>

  @POST("/houses")
  suspend fun createHouse(@Body body: CreateHouseRequest): Response<House>

  @PUT("/houses/{id}")
  suspend fun updateHouse(@Path("id") id: Int, @Body body: CreateHouseRequest): Response<House>

  @DELETE("/houses/{id}")
  suspend fun deleteHouse(@Path("id") id: Int): Response<Unit>
}

data class EventPostRequest(
  val house_id: Int,
  val points: Int,
  val description: String
)

data class CreateHouseRequest(
  val name: String,
  val emblem: String,
  val color: String
)
