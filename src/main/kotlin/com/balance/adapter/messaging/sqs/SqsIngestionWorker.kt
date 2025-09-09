package com.balance.adapter.messaging.sqs

import com.balance.domain.model.*
import com.balance.domain.port.AccountRepository
import com.balance.domain.port.MessageQueue
import com.balance.simple.adapter.messaging.sqs.dto.SqsPayload


import com.fasterxml.jackson.databind.ObjectMapper
import org.slf4j.LoggerFactory
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class SqsIngestionWorker(
    private val messageQueue: MessageQueue,
    private val accountRepository: AccountRepository,
    private val objectMapper: ObjectMapper
) {

    private val log = LoggerFactory.getLogger(javaClass)

    @Scheduled(fixedDelay = 500L)
    fun poll() {
        val messages = messageQueue.receiveMessages()
        if (messages.isEmpty()) return

        messages.forEach { msg ->
            try {
                val payload = objectMapper.readValue(msg.body, SqsPayload::class.java)

                val updatedAt = Instant.ofEpochMilli(payload.transaction.timestamp / 1_000) // micros -> ms

                val account = Account(
                    id = AccountId(payload.account.id),
                    ownerId = OwnerId(payload.account.owner),
                    balance = Money(payload.account.balance.amount, Currency(payload.account.balance.currency)),
                    status = when (payload.account.status.uppercase()) {
                        "ENABLED" -> AccountStatus.ACTIVE
                        else -> AccountStatus.INACTIVE
                    },
                    createdAt = Instant.ofEpochSecond(payload.account.created_at.toLong()),
                    updatedAt = updatedAt
                )

                if (accountRepository.existsById(account.id)) {
                    accountRepository.update(account)
                } else {
                    accountRepository.save(account)
                }

                messageQueue.deleteMessage(msg.receiptHandle)
            } catch (ex: Exception) {
                log.error("Falha ao processar mensagem SQS: {}", ex.message, ex)
            }
        }
    }
}
