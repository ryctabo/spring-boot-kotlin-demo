package com.ryctabo.demo.infrastructure.repository.account

import com.ryctabo.demo.domain.account.valueobjects.AccountId
import org.springframework.core.convert.converter.Converter
import org.springframework.data.convert.ReadingConverter
import org.springframework.data.convert.WritingConverter

@WritingConverter
class AccountIdWriteConverter: Converter<AccountId, String> {
    override fun convert(source: AccountId): String = source.toString()
}

@ReadingConverter
class AccountIdReadConverter: Converter<String, AccountId> {
    override fun convert(source: String): AccountId = AccountId.of(source)
}
