package util

open class AuthStatus {
    class AuthSuccess() : AuthStatus()
    class AuthError(val error: util.AuthError) : AuthStatus()
}