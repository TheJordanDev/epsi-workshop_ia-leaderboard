package fr.thejordan.coupedesquatresmaisons.data.repository

import fr.thejordan.coupedesquatresmaisons.data.model.Event
import fr.thejordan.coupedesquatresmaisons.data.model.House
import fr.thejordan.coupedesquatresmaisons.data.remote.ApiService
import fr.thejordan.coupedesquatresmaisons.data.remote.CreateHouseRequest
import fr.thejordan.coupedesquatresmaisons.data.remote.EventPostRequest
import fr.thejordan.coupedesquatresmaisons.data.remote.RetrofitClient
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkObject
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import retrofit2.Response

class HouseRepositoryTest {

  private lateinit var apiService: ApiService
  private lateinit var repository: HouseRepository

  @Before
  fun setup() {
    apiService = mockk()
    mockkObject(RetrofitClient)
    every { RetrofitClient.api } returns apiService
    repository = HouseRepository()
  }

  @Test
  fun `fetchHouses should return list of houses`() = runTest {
    // Given
    val mockHouses = listOf(
      House(1, "Gryffindor", "#D72631", "🦁", 100),
      House(2, "Slytherin", "#2A7F62", "🐍", 80)
    )
    coEvery { apiService.getHouses() } returns Response.success(mockHouses)

    // When
    val result = repository.fetchHouses()

    // Then
    assertEquals(2, result.size)
    assertEquals("Gryffindor", result[0].name)
  }

  @Test
  fun `fetchHouse should return single house`() = runTest {
    // Given
    val mockHouse = House(1, "Gryffindor", "#D72631", "🦁", 100)
    coEvery { apiService.getHouse(1) } returns Response.success(mockHouse)

    // When
    val result = repository.fetchHouse(1)

    // Then
    assertEquals("Gryffindor", result.name)
    assertEquals(100, result.points)
  }

  @Test
  fun `fetchEvents should return list of events`() = runTest {
    // Given
    val mockEvents = listOf(
      Event(1, 1, 10, "Test event", "2025-01-01T00:00:00Z")
    )
    coEvery { apiService.getEvents(1) } returns Response.success(mockEvents)

    // When
    val result = repository.fetchEvents(1)

    // Then
    assertEquals(1, result.size)
    assertEquals("Test event", result[0].description)
  }

  @Test
  fun `createHouse should return created house`() = runTest {
    // Given
    val request = CreateHouseRequest("TestHouse", "🏠", "#123456")
    val mockHouse = House(5, "TestHouse", "#123456", "🏠", 0)
    coEvery { apiService.createHouse(request) } returns Response.success(mockHouse)

    // When
    val result = repository.createHouse(request)

    // Then
    assertEquals("TestHouse", result.name)
    assertEquals("#123456", result.color)
  }

  @Test
  fun `updateHouse should return updated house`() = runTest {
    // Given
    val mockHouse = House(1, "UpdatedHouse", "#abcdef", "🏡", 100)
    coEvery { 
      apiService.updateHouse(1, CreateHouseRequest("UpdatedHouse", "🏡", "#abcdef")) 
    } returns Response.success(mockHouse)

    // When
    val result = repository.updateHouse(1, "UpdatedHouse", "🏡", "#abcdef")

    // Then
    assertEquals("UpdatedHouse", result.name)
    assertEquals("#abcdef", result.color)
  }

  @Test
  fun `deleteHouse should complete successfully`() = runTest {
    // Given
    coEvery { apiService.deleteHouse(1) } returns Response.success(Unit)

    // When
    repository.deleteHouse(1)

    // Then - no exception thrown
  }

  @Test
  fun `addEvent should return created event`() = runTest {
    // Given
    val request = EventPostRequest(1, 10, "Test event")
    val mockEvent = Event(1, 1, 10, "Test event", "2025-01-01T00:00:00Z")
    coEvery { apiService.postEvent(request) } returns Response.success(mockEvent)

    // When
    val result = repository.addEvent(request)

    // Then
    assertEquals("Test event", result.description)
    assertEquals(10, result.points)
  }

  @Test
  fun `addEventRaw should return raw response`() = runTest {
    // Given
    val request = EventPostRequest(1, 10, "Test event")
    val mockEvent = Event(1, 1, 10, "Test event", "2025-01-01T00:00:00Z")
    val mockResponse = Response.success(mockEvent)
    coEvery { apiService.postEvent(request) } returns mockResponse

    // When
    val result = repository.addEventRaw(request)

    // Then
    assertEquals(mockResponse, result)
  }

  @Test(expected = Exception::class)
  fun `fetchHouses should throw exception on error`() = runTest {
    // Given
    coEvery { apiService.getHouses() } returns Response.error(
      404,
      "".toResponseBody()
    )

    // When
    repository.fetchHouses()

    // Then - exception thrown
  }
}
