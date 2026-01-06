package com.ryctabo.demo.infrastructure.repository.account

import com.ryctabo.demo.domain.account.valueobjects.Email
import org.springframework.core.convert.converter.Converter
import org.springframework.data.convert.ReadingConverter
import org.springframework.data.convert.WritingConverter

@WritingConverter
class EmailWriteConverter: Converter<Email, String> {
    override fun convert(source: Email): String = source.toString()
}

@ReadingConverter
class EmailReadConverter: Converter<String, Email> {
    override fun convert(source: String): Email = Email.of(source)
}
