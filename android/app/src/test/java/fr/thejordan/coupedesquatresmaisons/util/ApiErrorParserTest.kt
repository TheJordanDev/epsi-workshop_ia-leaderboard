package fr.thejordan.coupedesquatresmaisons.util

import org.junit.Assert.assertEquals
import org.junit.Test

class ApiErrorParserTest {

  @Test
  fun `parseRaw should extract error field from JSON`() {
    val json = """{"error": "House not found"}"""
    val result = ApiErrorParser.parseRaw(json)
    assertEquals("House not found", result)
  }

  @Test
  fun `parseRaw should extract message field from JSON`() {
    val json = """{"message": "Invalid request"}"""
    val result = ApiErrorParser.parseRaw(json)
    assertEquals("Invalid request", result)
  }

  @Test
  fun `parseRaw should return null for invalid JSON`() {
    val json = "not a valid json"
    val result = ApiErrorParser.parseRaw(json)
    assertEquals(null, result)
  }

  @Test
  fun `parseRaw should return null for empty JSON`() {
    val json = "{}"
    val result = ApiErrorParser.parseRaw(json)
    assertEquals(null, result)
  }

  @Test
  fun `parseError should handle generic exception`() {
    val exception = Exception("Network error")
    val result = ApiErrorParser.parseError(exception)
    assertEquals("Network error", result)
  }

  @Test
  fun `parseError should handle exception without message`() {
    val exception = Exception()
    val result = ApiErrorParser.parseError(exception)
    assertEquals("Une erreur est survenue", result)
  }
}
