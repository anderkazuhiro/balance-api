package com.balance.domain.port

import com.balance.domain.model.AccountId

interface TransactionRepository {
    

    fun save(transaction: com.balance.domain.model.Transaction): com.balance.domain.model.Transaction
    

    fun findById(id: com.balance.domain.model.TransactionId): com.balance.domain.model.Transaction?
    

    fun findByAccountId(accountId: AccountId): List<com.balance.domain.model.Transaction>
    

    fun findLastByAccountId(accountId: AccountId): com.balance.domain.model.Transaction?
}
