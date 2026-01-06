package com.ryctabo.demo.infrastructure.repository.user

import com.ryctabo.demo.domain.user.valueobjects.Username
import org.springframework.core.convert.converter.Converter
import org.springframework.data.convert.ReadingConverter
import org.springframework.data.convert.WritingConverter


@WritingConverter
class UsernameWriteConverter: Converter<Username, String> {
    override fun convert(source: Username): String = source.toString()
}

@ReadingConverter
class UsernameReadConverter: Converter<String, Username> {
    override fun convert(source: String): Username = Username.of(source)
}
