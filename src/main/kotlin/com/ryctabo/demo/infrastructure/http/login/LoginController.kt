package com.ryctabo.demo.infrastructure.http.login

import com.ryctabo.demo.app.Login
import com.ryctabo.demo.domain.user.valueobjects.Username
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/login")
class LoginController(
    private val login: Login
) {

    @PostMapping
    fun login(@RequestBody req: LoginRequest): LoginResponse {
        val token = login(Username.of(req.username), req.password)
        return LoginResponse(token)
    }
}
