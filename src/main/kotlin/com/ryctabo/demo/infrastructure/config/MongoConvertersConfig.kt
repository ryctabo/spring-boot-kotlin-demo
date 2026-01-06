package com.ryctabo.demo.infrastructure.config

import com.ryctabo.demo.infrastructure.repository.account.AccountIdReadConverter
import com.ryctabo.demo.infrastructure.repository.account.AccountIdWriteConverter
import com.ryctabo.demo.infrastructure.repository.account.EmailReadConverter
import com.ryctabo.demo.infrastructure.repository.account.EmailWriteConverter
import com.ryctabo.demo.infrastructure.repository.user.UsernameReadConverter
import com.ryctabo.demo.infrastructure.repository.user.UsernameWriteConverter
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.mongodb.core.convert.MongoCustomConversions

@Configuration
class MongoConvertersConfig {

    @Bean
    fun mongoCustomConversions(): MongoCustomConversions {
        return MongoCustomConversions(
            listOf(
                UsernameReadConverter(),
                UsernameWriteConverter(),
                AccountIdReadConverter(),
                AccountIdWriteConverter(),
                EmailReadConverter(),
                EmailWriteConverter()
            )
        )
    }
}
