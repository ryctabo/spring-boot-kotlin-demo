package com.ryctabo.demo.infrastructure.repository.account

import com.ryctabo.demo.domain.account.Account
import com.ryctabo.demo.infrastructure.repository.DocumentConverter
import org.springframework.stereotype.Component

@Component
class AccountConverter: DocumentConverter<Account, AccountDocument> {
    override fun toDomain(doc: AccountDocument): Account {
        return Account(doc.id, doc.name, doc.email, null, doc.birthDate, doc.createdAt)
    }

    override fun toDocument(data: Account): AccountDocument {
        return AccountDocument(data.id, data.name, data.email, data.birthDate, data.createdAt)
    }
}
