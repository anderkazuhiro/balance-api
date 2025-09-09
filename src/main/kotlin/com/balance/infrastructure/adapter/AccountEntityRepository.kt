package com.balance.infrastructure.adapter

import com.balance.domain.model.AccountStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository


@Repository
interface AccountEntityRepository : JpaRepository<AccountEntity, String> {
    
    fun findByOwnerIdAndStatus(ownerId: String, status: AccountStatus): AccountEntity?
}
