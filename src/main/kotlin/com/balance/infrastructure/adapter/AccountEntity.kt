package com.balance.infrastructure.adapter

import com.balance.domain.model.AccountStatus
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.Instant


@Entity
@Table(name = "accounts")
data class AccountEntity(
    @Id
    val id: String,
    
    @Column(nullable = false)
    val ownerId: String,
    
    @Column(nullable = false, precision = 19, scale = 2)
    val balanceAmount: BigDecimal,
    
    @Column(nullable = false, length = 3)
    val balanceCurrency: String,
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: AccountStatus,
    
    @Column(nullable = false)
    val createdAt: Instant,
    
    @Column(nullable = false)
    val updatedAt: Instant
)
