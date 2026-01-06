package com.ryctabo.demo.app

import com.ryctabo.demo.domain.user.InvalidCredentialsException
import com.ryctabo.demo.domain.user.UserRepository
import com.ryctabo.demo.domain.user.valueobjects.Username
import java.util.Base64
import kotlin.text.Charsets.UTF_8

class Login(
    private val repository: UserRepository
) {
    operator fun invoke(username: Username, password: String): String {
        val token = this.repository.findByUsername(username)
            ?.takeIf { it.password == password }
            ?.let { basicToken(it.username, it.password) }
            ?: throw InvalidCredentialsException()
        return token
    }
}

private fun basicToken(username: Username, password: String): String =
    Base64.getEncoder().encodeToString("${username}:${password}".toByteArray(UTF_8))
