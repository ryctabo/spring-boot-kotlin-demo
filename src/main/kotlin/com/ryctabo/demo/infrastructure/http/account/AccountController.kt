package com.ryctabo.demo.infrastructure.http.account

import com.ryctabo.demo.app.CreateAccount
import com.ryctabo.demo.domain.account.AccountNotFoundException
import com.ryctabo.demo.domain.account.AccountRepository
import com.ryctabo.demo.domain.account.valueobjects.AccountId
import com.ryctabo.demo.domain.account.valueobjects.Email
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/accounts")
class AccountController(
    private val createAccount: CreateAccount,
    private val repository: AccountRepository
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody req: AccountRequest): AccountResponse {
        val account = createAccount(
            name = req.name,
            email = Email.of(req.email),
            password = req.password,
            birthDate = req.birthDate
        )
        return AccountResponse.valueOf(account)
    }

    @GetMapping("/{id}")
    fun get(@PathVariable id: String): AccountResponse {
        val accountId = AccountId.of(id)
        return repository.findById(accountId)
            ?.let { AccountResponse.valueOf(it) }
            ?: throw AccountNotFoundException(accountId)
    }
}
