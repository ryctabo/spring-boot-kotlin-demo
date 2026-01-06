package com.ryctabo.demo.infrastructure.config

import com.ryctabo.demo.app.CreateAccount
import com.ryctabo.demo.app.Login
import com.ryctabo.demo.domain.IdGenerator
import com.ryctabo.demo.domain.account.AccountRepository
import com.ryctabo.demo.domain.user.UserRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class UseCasesConfig {

    @Bean
    fun login(userRepository: UserRepository): Login = Login(userRepository)

    @Bean
    fun createAccount(
        accountRepository: AccountRepository,
        userRepository: UserRepository,
        idGenerator: IdGenerator
    ): CreateAccount = CreateAccount(accountRepository, userRepository, idGenerator)
}
