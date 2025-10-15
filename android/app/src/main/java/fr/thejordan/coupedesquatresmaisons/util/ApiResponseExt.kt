package fr.thejordan.coupedesquatresmaisons.util

import retrofit2.Response

class ApiException(val code: Int, message: String): Exception(message)

@Throws(ApiException::class)
fun <T> Response<T>.unwrap(): T {
  if (this.isSuccessful) {
    val body = this.body()
    if (body != null) return body
    throw ApiException(this.code(), "Réponse vide")
  } else {
    // Build message using ApiErrorParser if possible
    val msg = try {
      val errStr = this.errorBody()?.string()
      if (errStr != null) {
        val parsed = ApiErrorParser.parseRaw(errStr)
        parsed ?: "Erreur HTTP ${this.code()}"
      } else {
        "Erreur HTTP ${this.code()}"
      }
    } catch (_: Exception) {
      "Erreur HTTP ${this.code()}"
    }
    throw ApiException(this.code(), msg)
  }
}
