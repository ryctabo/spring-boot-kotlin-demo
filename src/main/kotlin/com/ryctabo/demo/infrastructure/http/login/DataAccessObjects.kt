package com.ryctabo.demo.infrastructure.http.login

data class LoginRequest(val username: String, val password: String)
data class LoginResponse(val token: String)
