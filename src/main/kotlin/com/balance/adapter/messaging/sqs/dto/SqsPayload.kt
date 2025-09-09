package com.balance.simple.adapter.messaging.sqs.dto

import java.math.BigDecimal

data class SqsPayload(
    val transaction: Tx,
    val account: Acc
) {
    data class Tx(
        val id: String,
        val type: String,
        val amount: BigDecimal,
        val currency: String,
        val status: String,
        val timestamp: Long // micros
    )
    data class Acc(
        val id: String,
        val owner: String,
        val created_at: String,
        val status: String,
        val balance: Bal
    ) {
        data class Bal(
            val amount: BigDecimal,
            val currency: String
        )
    }
}
