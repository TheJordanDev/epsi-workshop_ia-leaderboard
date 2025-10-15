package fr.thejordan.coupedesquatresmaisons.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import fr.thejordan.coupedesquatresmaisons.data.model.House
import fr.thejordan.coupedesquatresmaisons.data.remote.CreateHouseRequest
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
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CreateHouseViewModelTest {

  @get:Rule
  val instantExecutorRule = InstantTaskExecutorRule()

  private val testDispatcher = StandardTestDispatcher()
  private lateinit var repository: HouseRepository
  private lateinit var viewModel: CreateHouseViewModel

  @Before
  fun setup() {
    Dispatchers.setMain(testDispatcher)
    repository = mockk()
    viewModel = CreateHouseViewModel(repository)
  }

  @After
  fun tearDown() {
    Dispatchers.resetMain()
  }

  @Test
  fun `createHouse should set success on valid input`() = runTest {
    // Given
    val mockHouse = House(5, "TestHouse", "#123456", "🏠", 0)
    coEvery { repository.createHouse(any()) } returns mockHouse
    
    viewModel.name.value = "TestHouse"
    viewModel.emblem.value = "🏠"
    viewModel.color.value = "#123456"

    // When
    viewModel.createHouse()
    advanceUntilIdle()

    // Then
    assertEquals(mockHouse, viewModel.success.value)
    assertNull(viewModel.error.value)
    assertFalse(viewModel.isLoading.value)
  }

  @Test
  fun `createHouse should trim whitespace from inputs`() = runTest {
    // Given
    val mockHouse = House(5, "TestHouse", "#123456", "🏠", 0)
    coEvery { repository.createHouse(any()) } returns mockHouse
    
    viewModel.name.value = "  TestHouse  "
    viewModel.emblem.value = "  🏠  "
    viewModel.color.value = "  #123456  "

    // When
    viewModel.createHouse()
    advanceUntilIdle()

    // Then
    coVerify { 
      repository.createHouse(
        CreateHouseRequest("TestHouse", "🏠", "#123456")
      ) 
    }
  }

  @Test
  fun `createHouse should set error on exception`() = runTest {
    // Given
    coEvery { repository.createHouse(any()) } throws Exception("Creation failed")
    
    viewModel.name.value = "TestHouse"
    viewModel.emblem.value = "🏠"
    viewModel.color.value = "#123456"

    // When
    viewModel.createHouse()
    advanceUntilIdle()

    // Then
    assertEquals("Creation failed", viewModel.error.value)
    assertNull(viewModel.success.value)
    assertFalse(viewModel.isLoading.value)
  }

  @Test
  fun `createHouse should reset error and success before creation`() = runTest {
    // Given
    viewModel.error.value = "Previous error"
    viewModel.success.value = House(1, "Old", "#000", "🏠", 0)
    
    val mockHouse = House(5, "TestHouse", "#123456", "🏠", 0)
    coEvery { repository.createHouse(any()) } returns mockHouse
    
    viewModel.name.value = "TestHouse"
    viewModel.emblem.value = "🏠"
    viewModel.color.value = "#123456"

    // When
    viewModel.createHouse()
    advanceUntilIdle()

    // Then
    assertNull(viewModel.error.value)
    assertEquals(mockHouse, viewModel.success.value)
  }
}
