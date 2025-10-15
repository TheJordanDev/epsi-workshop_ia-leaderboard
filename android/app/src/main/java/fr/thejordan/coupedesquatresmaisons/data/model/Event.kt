package fr.thejordan.coupedesquatresmaisons.data.model

data class Event(
  val id: Int,
  val house_id: Int,
  val points: Int,
  val description: String,
  val created_at: String
)