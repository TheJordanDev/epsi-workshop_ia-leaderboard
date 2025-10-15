package fr.thejordan.coupedesquatresmaisons.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import fr.thejordan.coupedesquatresmaisons.data.model.Event
import fr.thejordan.coupedesquatresmaisons.data.model.House
import fr.thejordan.coupedesquatresmaisons.data.remote.EventPostRequest
import fr.thejordan.coupedesquatresmaisons.data.repository.HouseRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import retrofit2.Response

@OptIn(ExperimentalCoroutinesApi::class)
class HouseDetailViewModelTest {

  @get:Rule
  val instantExecutorRule = InstantTaskExecutorRule()

  private val testDispatcher = StandardTestDispatcher()
  private lateinit var repository: HouseRepository
  private lateinit var viewModel: HouseDetailViewModel

  @Before
  fun setup() {
    Dispatchers.setMain(testDispatcher)
    repository = mockk()
    viewModel = HouseDetailViewModel(repository)
  }

  @After
  fun tearDown() {
    Dispatchers.resetMain()
  }

  @Test
  fun `loadDetail should update house and events on success`() = runTest {
    // Given
    val mockHouse = House(1, "Gryffindor", "#D72631", "🦁", 100)
    val mockEvents = listOf(
      Event(1, 1, 10, "Test event", "2025-01-01T00:00:00Z")
    )
    coEvery { repository.fetchHouse(1) } returns mockHouse
    coEvery { repository.fetchEvents(1) } returns mockEvents

    // When
    viewModel.loadDetail(1)
    advanceUntilIdle()

    // Then
    assertEquals(mockHouse, viewModel.house.value)
    assertEquals(1, viewModel.events.value.size)
    assertNull(viewModel.error.value)
    assertFalse(viewModel.isLoading.value)
  }

  @Test
  fun `loadDetail should set error on exception`() = runTest {
    // Given
    coEvery { repository.fetchHouse(1) } throws Exception("Not found")

    // When
    viewModel.loadDetail(1)
    advanceUntilIdle()

    // Then
    assertEquals("Not found", viewModel.error.value)
    assertNull(viewModel.house.value)
    assertFalse(viewModel.isLoading.value)
  }

  @Test
  fun `addPoints should update house and events on success`() = runTest {
    // Given
    val mockHouse = House(1, "Gryffindor", "#D72631", "🦁", 110)
    val mockEvents = listOf(
      Event(1, 1, 10, "Points added", "2025-01-01T00:00:00Z")
    )
    val mockEvent = Event(1, 1, 10, "Points added", "2025-01-01T00:00:00Z")
    
    coEvery { repository.addEventRaw(any()) } returns Response.success(mockEvent)
    coEvery { repository.fetchHouse(1) } returns mockHouse
    coEvery { repository.fetchEvents(1) } returns mockEvents

    // When
    viewModel.addPoints(1, 10, "Points added")
    advanceUntilIdle()

    // Then
    assertTrue(viewModel.addPointsSuccess.value)
    assertEquals(mockHouse, viewModel.house.value)
    assertEquals(1, viewModel.events.value.size)
    assertNull(viewModel.error.value)
  }

  @Test
  fun `addPoints should set error on failure response`() = runTest {
    // Given
    val errorBody = """{"error":"Invalid points"}""".toResponseBody("application/json".toMediaTypeOrNull())
    coEvery { repository.addEventRaw(any()) } returns Response.error(400, errorBody)

    // When
    viewModel.addPoints(1, -10, "Invalid")
    advanceUntilIdle()

    // Then
    assertFalse(viewModel.addPointsSuccess.value)
    assertEquals("Invalid points", viewModel.error.value)
  }

  @Test
  fun `addPoints should set error on exception`() = runTest {
    // Given
    coEvery { repository.addEventRaw(any()) } throws Exception("Network error")

    // When
    viewModel.addPoints(1, 10, "Test")
    advanceUntilIdle()

    // Then
    assertFalse(viewModel.addPointsSuccess.value)
    assertEquals("Network error", viewModel.error.value)
  }

  @Test
  fun `addPoints should call repository with correct request`() = runTest {
    // Given
    val mockEvent = Event(1, 1, 10, "Test", "2025-01-01T00:00:00Z")
    val mockHouse = House(1, "Gryffindor", "#D72631", "🦁", 110)
    
    coEvery { repository.addEventRaw(any()) } returns Response.success(mockEvent)
    coEvery { repository.fetchHouse(1) } returns mockHouse
    coEvery { repository.fetchEvents(1) } returns emptyList()

    // When
    viewModel.addPoints(1, 10, "Test points")
    advanceUntilIdle()

    // Then
    coVerify { repository.addEventRaw(EventPostRequest(1, 10, "Test points")) }
  }
}
