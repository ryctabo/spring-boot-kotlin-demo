package com.ryctabo.demo.domain

import com.ryctabo.demo.domain.account.valueobjects.AccountId

fun interface IdGenerator {
    fun accountId(): AccountId
}
