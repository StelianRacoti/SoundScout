package com.example.songcatalogueapp.util

open class AuthStatus {
    class AuthSuccess() : AuthStatus()
    class AuthError(val error: com.example.songcatalogueapp.util.AuthError) : AuthStatus()
}