package com.ryctabo.demo.infrastructure.service

import com.ryctabo.demo.domain.IdGenerator
import com.ryctabo.demo.domain.account.valueobjects.AccountId
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class DefaultIdGenerator: IdGenerator {
    override fun accountId(): AccountId = AccountId.of(UUID.randomUUID().toString())
}
