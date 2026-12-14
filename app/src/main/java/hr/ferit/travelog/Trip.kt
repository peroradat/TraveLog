package hr.ferit.travelog


data class Trip(
    val id: Int,
    val city: String,
    val country: String,
    val date: String,        // kasnije može postati LocalDate
    val description: String,
    val rating: Int          // 1-5
)