package fr.thejordan.coupedesquatresmaisons.util

import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Test
import retrofit2.Response

class ApiResponseExtTest {

  @Test
  fun `unwrap should return body when response is successful`() {
    val response = Response.success("Success data")
    val result = response.unwrap()
    assertEquals("Success data", result)
  }

  @Test(expected = ApiException::class)
  fun `unwrap should throw ApiException when response is unsuccessful`() {
    val errorBody = """{"error":"Not found"}""".toResponseBody("application/json".toMediaTypeOrNull())
    val response = Response.error<String>(404, errorBody)
    response.unwrap()
  }

  @Test
  fun `unwrap should throw ApiException with parsed error message`() {
    val errorBody = """{"error":"House not found"}""".toResponseBody("application/json".toMediaTypeOrNull())
    val response = Response.error<String>(404, errorBody)
    
    try {
      response.unwrap()
    } catch (e: ApiException) {
      assertEquals(404, e.code)
      assertEquals("House not found", e.message)
    }
  }

  @Test
  fun `unwrap should throw ApiException with HTTP code when no error body`() {
    val errorBody = "".toResponseBody("text/plain".toMediaTypeOrNull())
    val response = Response.error<String>(500, errorBody)
    
    try {
      response.unwrap()
    } catch (e: ApiException) {
      assertEquals(500, e.code)
      assertEquals("Erreur HTTP 500", e.message)
    }
  }

  @Test(expected = ApiException::class)
  fun `unwrap should throw ApiException when body is null`() {
    val response: Response<String?> = Response.success(null)
    response.unwrap()
  }
}
