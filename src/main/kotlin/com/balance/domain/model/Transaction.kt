package com.balance.domain.model

import java.time.Instant
import java.util.*


data class Transaction(
    val id: TransactionId,
    val accountId: AccountId,
    val type: TransactionType,
    val amount: Money,
    val status: TransactionStatus,
    val timestamp: Instant,
    val createdAt: Instant
) {
    fun isApproved(): Boolean = status == TransactionStatus.APPROVED
    fun isCredit(): Boolean = type == TransactionType.CREDIT
    fun isDebit(): Boolean = type == TransactionType.DEBIT
}


@JvmInline
value class TransactionId(val value: String) {
    init {
        require(value.isNotBlank()) { "Transaction ID cannot be blank" }
    }
    
    companion object {
        fun generate(): com.balance.domain.model.TransactionId =
            com.balance.domain.model.TransactionId(UUID.randomUUID().toString())
    }
}


enum class TransactionType {
    CREDIT, DEBIT
}


enum class TransactionStatus {
    APPROVED, REJECTED, PENDING
}
