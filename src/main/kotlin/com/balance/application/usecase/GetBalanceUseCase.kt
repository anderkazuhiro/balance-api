package com.balance.application.usecase

import com.balance.domain.model.AccountId
import com.balance.domain.model.OwnerId
import org.springframework.stereotype.Service


@Service
class GetBalanceUseCase(
    private val accountRepository: com.balance.domain.port.AccountRepository
) {
    

    fun getBalanceByAccountId(accountId: AccountId): BalanceResponse? {
        val account = accountRepository.findById(accountId)
        return account?.let { 
            BalanceResponse(
                id = it.id.value,
                ownerId = it.ownerId.value,
                balance = it.balance.amount,
                currency = it.balance.currency.code,
                updatedAt = it.updatedAt
            )
        }
    }
    

    fun getBalanceByOwnerId(ownerId: OwnerId): BalanceResponse? {
        val account = accountRepository.findActiveByOwnerId(ownerId)
        return account?.let { 
            BalanceResponse(
                id = it.id.value,
                ownerId = it.ownerId.value,
                balance = it.balance.amount,
                currency = it.balance.currency.code,
                updatedAt = it.updatedAt
            )
        }
    }
}


data class BalanceResponse(
    val id: String,
    val ownerId: String,
    val balance: java.math.BigDecimal,
    val currency: String,
    val updatedAt: java.time.Instant
)
