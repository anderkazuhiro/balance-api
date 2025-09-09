package com.balance.infrastructure.adapter

import com.balance.domain.model.*


private fun Account.toEntity(): AccountEntity {
    return AccountEntity(
        id = this.id.value,
        ownerId = this.ownerId.value,
        balanceAmount = this.balance.amount,
        balanceCurrency = this.balance.currency.code,
        status = this.status,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}

private fun AccountEntity.toDomain(): Account {
    return Account(
        id = AccountId(this.id),
        ownerId = OwnerId(this.ownerId),
        balance = Money(this.balanceAmount, Currency(this.balanceCurrency)),
        status = this.status,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}
