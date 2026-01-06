package com.ryctabo.demo.domain.account

import com.ryctabo.demo.domain.BusinessException
import com.ryctabo.demo.domain.account.valueobjects.AccountId
import com.ryctabo.demo.domain.account.valueobjects.Email

sealed class AccountException(msg: String): BusinessException(msg)

class AccountNotFoundException(id: AccountId): AccountException("Account with ID $id was not found")
class AccountAlreadyExistsException(email: Email): AccountException("Account with email $email already exists")
