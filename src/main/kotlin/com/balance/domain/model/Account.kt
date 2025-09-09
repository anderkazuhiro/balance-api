package com.balance.domain.model

import java.math.BigDecimal
import java.time.Instant
import java.util.*


data class Account(
    val id: AccountId,
    val ownerId: OwnerId,
    val balance: Money,
    val status: AccountStatus,
    val createdAt: Instant,
    val updatedAt: Instant
) {
    fun updateBalance(newBalance: Money, timestamp: Instant): Account {
        return copy(
            balance = newBalance,
            updatedAt = timestamp
        )
    }
    
    fun isActive(): Boolean = status == AccountStatus.ACTIVE
}


@JvmInline
value class AccountId(val value: String) {
    init {
        require(value.isNotBlank()) { "Account ID cannot be blank" }
    }
    
    companion object {
        fun generate(): AccountId = AccountId(UUID.randomUUID().toString())
    }
}


@JvmInline
value class OwnerId(val value: String) {
    init {
        require(value.isNotBlank()) { "Owner ID cannot be blank" }
    }
}


data class Money(
    val amount: BigDecimal,
    val currency: Currency
) {
    init {
        require(amount >= BigDecimal.ZERO) { "Amount cannot be negative" }
    }
    
    fun add(other: Money): Money {
        require(currency == other.currency) { "Cannot add different currencies" }
        return Money(amount + other.amount, currency)
    }
    
    fun subtract(other: Money): Money {
        require(currency == other.currency) { "Cannot subtract different currencies" }
        return Money(amount - other.amount, currency)
    }
}


@JvmInline
value class Currency(val code: String) {
    init {
        require(code.length == 3) { "Currency code must be 3 characters" }
        require(code.all { it.isLetter() }) { "Currency code must contain only letters" }
    }
    
    companion object {
        val BRL = Currency("BRL")
        val USD = Currency("USD")
        val EUR = Currency("EUR")
    }
}


enum class AccountStatus {
    ACTIVE, INACTIVE
}
