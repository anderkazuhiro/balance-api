package com.balance.adapter.persistence


import com.balance.domain.model.*
import com.balance.domain.port.AccountRepository
import com.balance.infrastructure.adapter.AccountEntity
import com.balance.infrastructure.adapter.AccountEntityRepository
import org.springframework.stereotype.Repository

@Repository
class  AccountJpaRepository(
    private val repo: AccountEntityRepository
) : AccountRepository {

    override fun save(account: Account): Account {
        return repo.save(account.toEntity()).toDomain()
    }

    override fun update(account: Account): Account {
        return repo.save(account.toEntity()).toDomain()
    }

    override fun findById(id: AccountId): Account? {
        return repo.findById(id.value).orElse(null)?.toDomain()
    }

    override fun findActiveByOwnerId(ownerId: OwnerId): Account? {
        return repo.findByOwnerIdAndStatus(ownerId.value, AccountStatus.ACTIVE)?.toDomain()
    }

    override fun existsById(id: AccountId): Boolean {
        return repo.existsById(id.value)
    }

    private fun Account.toEntity() = AccountEntity(
        id = this.id.value,
        ownerId = this.ownerId.value,
        balanceAmount = this.balance.amount,
        balanceCurrency = this.balance.currency.code,
        status = this.status,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )

    private fun AccountEntity.toDomain() = Account(
        id = AccountId(this.id),
        ownerId = OwnerId(this.ownerId),
        balance = Money(this.balanceAmount, Currency(this.balanceCurrency)),
        status = this.status,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}
