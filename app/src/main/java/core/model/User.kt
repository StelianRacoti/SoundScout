package core.model

data class User(
    val email: String,
    val password: String,
    val isLoggedIn: Boolean
)
