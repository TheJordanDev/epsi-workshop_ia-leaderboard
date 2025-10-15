package fr.thejordan.coupedesquatresmaisons.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import fr.thejordan.coupedesquatresmaisons.data.model.House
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
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HousesViewModelTest {

  @get:Rule
  val instantExecutorRule = InstantTaskExecutorRule()

  private val testDispatcher = StandardTestDispatcher()
  private lateinit var repository: HouseRepository
  private lateinit var viewModel: HousesViewModel

  @Before
  fun setup() {
    Dispatchers.setMain(testDispatcher)
    repository = mockk()
    viewModel = HousesViewModel(repository)
  }

  @After
  fun tearDown() {
    Dispatchers.resetMain()
  }

  @Test
  fun `loadHouses should update houses state on success`() = runTest {
    // Given
    val mockHouses = listOf(
      House(1, "Gryffindor", "#D72631", "🦁", 100),
      House(2, "Slytherin", "#2A7F62", "🐍", 80)
    )
    coEvery { repository.fetchHouses() } returns mockHouses

    // When
    viewModel.loadHouses()
    advanceUntilIdle()

    // Then
    assertEquals(2, viewModel.houses.value.size)
    assertEquals("Gryffindor", viewModel.houses.value[0].name)
    assertNull(viewModel.error.value)
    assertFalse(viewModel.isLoading.value)
  }

  @Test
  fun `loadHouses should sort houses by points descending`() = runTest {
    // Given
    val mockHouses = listOf(
      House(1, "Gryffindor", "#D72631", "🦁", 50),
      House(2, "Slytherin", "#2A7F62", "🐍", 150),
      House(3, "Ravenclaw", "#2535AA", "🦅", 100)
    )
    coEvery { repository.fetchHouses() } returns mockHouses

    // When
    viewModel.loadHouses()
    advanceUntilIdle()

    // Then
    assertEquals("Slytherin", viewModel.houses.value[0].name)
    assertEquals("Ravenclaw", viewModel.houses.value[1].name)
    assertEquals("Gryffindor", viewModel.houses.value[2].name)
  }

  @Test
  fun `loadHouses should set error state on exception`() = runTest {
    // Given
    coEvery { repository.fetchHouses() } throws Exception("Network error")

    // When
    viewModel.loadHouses()
    advanceUntilIdle()

    // Then
    assertEquals("Network error", viewModel.error.value)
    assertTrue(viewModel.houses.value.isEmpty())
    assertFalse(viewModel.isLoading.value)
  }

  @Test
  fun `loadHouses should call repository fetchHouses`() = runTest {
    // Given
    coEvery { repository.fetchHouses() } returns emptyList()

    // When
    viewModel.loadHouses()
    advanceUntilIdle()

    // Then
    coVerify { repository.fetchHouses() }
  }
}
