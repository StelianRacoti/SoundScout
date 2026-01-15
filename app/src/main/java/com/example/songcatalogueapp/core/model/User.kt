package com.example.songcatalogueapp.core.model

data class User(
    val email: String,
    val password: String,
    val isLoggedIn: Boolean,
    val nickname: String,
    val name: String
)
