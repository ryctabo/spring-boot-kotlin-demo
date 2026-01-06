package com.ryctabo.demo.domain.user

import com.ryctabo.demo.domain.BusinessException
import com.ryctabo.demo.domain.user.valueobjects.Username

sealed class UserException(msg: String): BusinessException(msg)

class UserNotFoundException(username: Username): UserException("Username ($username) was not found")
class InvalidCredentialsException(): UserException("Username or password is invalid")
