package fr.thejordan.coupedesquatresmaisons.util

import com.google.gson.Gson
import retrofit2.HttpException

data class ApiErrorResponse(
  val error: String? = null,
  val message: String? = null
)

object ApiErrorParser {
  fun parseRaw(errorBody: String): String? {
    return try {
      val apiError = Gson().fromJson(errorBody, ApiErrorResponse::class.java)
      apiError.error ?: apiError.message
    } catch (_: Exception) { null }
  }

  fun parseError(exception: Throwable): String {
    return when (exception) {
      is HttpException -> {
        try {
          val errorBody = exception.response()?.errorBody()?.string()
          if (errorBody != null) {
            val apiError = Gson().fromJson(errorBody, ApiErrorResponse::class.java)
            apiError.error ?: apiError.message ?: "Erreur serveur"
          } else {
            "Erreur HTTP ${exception.code()}"
          }
        } catch (e: Exception) {
          "Erreur HTTP ${exception.code()}"
        }
      }
      else -> exception.message ?: "Une erreur est survenue"
    }
  }
}
