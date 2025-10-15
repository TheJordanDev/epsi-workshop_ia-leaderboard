package fr.thejordan.coupedesquatresmaisons.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import fr.thejordan.coupedesquatresmaisons.data.model.House
import fr.thejordan.coupedesquatresmaisons.data.repository.HouseRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNotNull
import junit.framework.TestCase.assertNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class EditHouseViewModelTest {
  
  @get:Rule
  val instantExecutorRule = InstantTaskExecutorRule()
  
  private val testDispatcher = StandardTestDispatcher()
  private lateinit var repository: HouseRepository
  private lateinit var viewModel: EditHouseViewModel
  
  @Before
  fun setup() {
    Dispatchers.setMain(testDispatcher)
    repository = mockk()
    viewModel = EditHouseViewModel(repository)
  }
  
  @After
  fun tearDown() {
    Dispatchers.resetMain()
  }
  
  @Test
  fun `loadHouse should update house state on success`() = runTest {
    // Given
    val houseId = 1
    val mockHouse = House(houseId, "Gryffindor", "#D72631", "🦁", 100)
    coEvery { repository.fetchHouse(houseId) } returns mockHouse
    
    // When
    viewModel.loadHouse(houseId)
    advanceUntilIdle()
    
    // Then
    assertNotNull(viewModel.house.value)
    assertEquals("Gryffindor", viewModel.house.value?.name)
    assertEquals("#D72631", viewModel.house.value?.color)
    assertEquals("🦁", viewModel.house.value?.emblem)
    assertNull(viewModel.error.value)
  }
  
  @Test
  fun `loadHouse should set error on exception`() = runTest {
    // Given
    val houseId = 1
    coEvery { repository.fetchHouse(houseId) } throws Exception("Network error")
    
    // When
    viewModel.loadHouse(houseId)
    advanceUntilIdle()
    
    // Then
    assertNull(viewModel.house.value)
    assertNotNull(viewModel.error.value)
    assertTrue(viewModel.error.value!!.contains("Network error"))
  }
  
  @Test
  fun `updateHouse should set success on valid input`() = runTest {
    // Given
    val houseId = 1
    val originalHouse = House(houseId, "Gryffindor", "#D72631", "🦁", 100)
    val updatedHouse = House(houseId, "Gryffindor Updated", "#FF0000", "🦁", 100)
    
    coEvery { repository.fetchHouse(houseId) } returns originalHouse
    coEvery { repository.updateHouse(houseId, any(), any(), any()) } returns updatedHouse
    
    // Load first
    viewModel.loadHouse(houseId)
    advanceUntilIdle()
    
    // Update fields
    viewModel.name.value = "Gryffindor Updated"
    viewModel.color.value = "#FF0000"
    viewModel.emblem.value = "🦁"
    
    // When
    viewModel.updateHouse(houseId)
    advanceUntilIdle()
    
    // Then
    assertTrue(viewModel.success.value)
    assertEquals("Gryffindor Updated", viewModel.house.value?.name)
    assertNull(viewModel.error.value)
  }
  
  @Test
  fun `updateHouse should trim whitespace from inputs`() = runTest {
    // Given
    val houseId = 1
    val originalHouse = House(houseId, "Gryffindor", "#D72631", "🦁", 100)
    val updatedHouse = House(houseId, "Trimmed", "#AABBCC", "🏠", 100)
    
    coEvery { repository.fetchHouse(houseId) } returns originalHouse
    coEvery { repository.updateHouse(houseId, any(), any(), any()) } returns updatedHouse
    
    // Load first
    viewModel.loadHouse(houseId)
    advanceUntilIdle()
    
    // Set fields with whitespace
    viewModel.name.value = "  Trimmed  "
    viewModel.color.value = "  #AABBCC  "
    viewModel.emblem.value = "  🏠  "
    
    // When
    viewModel.updateHouse(houseId)
    advanceUntilIdle()
    
    // Then
    coVerify {
      repository.updateHouse(houseId, "Trimmed", "🏠", "#AABBCC")
    }
  }
  
  @Test
  fun `updateHouse should set error on exception`() = runTest {
    // Given
    val houseId = 1
    val originalHouse = House(houseId, "Gryffindor", "#D72631", "🦁", 100)
    
    coEvery { repository.fetchHouse(houseId) } returns originalHouse
    coEvery { repository.updateHouse(houseId, any(), any(), any()) } throws Exception("Update failed")
    
    // Load first
    viewModel.loadHouse(houseId)
    advanceUntilIdle()
    
    // Update fields
    viewModel.name.value = "New Name"
    viewModel.color.value = "#123456"
    viewModel.emblem.value = "🏠"
    
    // When
    viewModel.updateHouse(houseId)
    advanceUntilIdle()
    
    // Then
    assertNotNull(viewModel.error.value)
    assertFalse(viewModel.success.value)
  }
  
  @Test
  fun `deleteHouse should set deleted on success`() = runTest {
    // Given
    val houseId = 1
    coEvery { repository.deleteHouse(houseId) } returns Unit
    
    // When
    viewModel.deleteHouse(houseId)
    advanceUntilIdle()
    
    // Then
    assertTrue(viewModel.deleted.value)
    assertNull(viewModel.error.value)
  }
  
  @Test
  fun `deleteHouse should set error on exception`() = runTest {
    // Given
    val houseId = 1
    coEvery { repository.deleteHouse(houseId) } throws Exception("Delete failed")
    
    // When
    viewModel.deleteHouse(houseId)
    advanceUntilIdle()
    
    // Then
    assertNotNull(viewModel.error.value)
    assertFalse(viewModel.deleted.value)
  }
  
  @Test
  fun `isLoading should be false after successful load`() = runTest {
    // Given
    val houseId = 1
    val mockHouse = House(houseId, "Gryffindor", "#D72631", "🦁", 100)
    coEvery { repository.fetchHouse(houseId) } returns mockHouse
    
    // When
    viewModel.loadHouse(houseId)
    advanceUntilIdle()
    
    // Then
    assertFalse(viewModel.isLoading.value)
  }
}
