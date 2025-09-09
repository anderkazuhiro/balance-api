package com.balance.domain.port

import com.balance.domain.model.Account
import com.balance.domain.model.AccountId
import com.balance.domain.model.OwnerId


interface AccountRepository {
    

    fun save(account: Account): Account
    

    fun findById(id: AccountId): Account?
    

    fun findActiveByOwnerId(ownerId: OwnerId): Account?
    

    fun update(account: Account): Account
    

    fun existsById(id: AccountId): Boolean
}
