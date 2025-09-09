package com.balance.adapter.messaging.sqs

import com.balance.domain.port.MessageQueue
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import software.amazon.awssdk.services.sqs.SqsClient
import software.amazon.awssdk.services.sqs.model.DeleteMessageRequest
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest
import software.amazon.awssdk.services.sqs.model.SendMessageRequest

@Component
class SqsMessageQueue(
    private val sqsClient: SqsClient,
    @Value("\${queue.financial-transactions-url}") private val queueUrl: String
) : MessageQueue {

    override fun sendMessage(message: String) {
        val req = SendMessageRequest.builder()
            .queueUrl(queueUrl)
            .messageBody(message)
            .build()
        sqsClient.sendMessage(req)
    }

    override fun receiveMessages(): List<MessageQueue.ReceivedMessage> {
        val req = ReceiveMessageRequest.builder()
            .queueUrl(queueUrl)
            .maxNumberOfMessages(10)
            .waitTimeSeconds(20)
            .build()

        val resp = sqsClient.receiveMessage(req)
        return resp.messages().map { m ->
            MessageQueue.ReceivedMessage(
                body = m.body(),
                receiptHandle = m.receiptHandle()
            )
        }
    }

    override fun deleteMessage(receiptHandle: String) {
        val req = DeleteMessageRequest.builder()
            .queueUrl(queueUrl)
            .receiptHandle(receiptHandle)
            .build()
        sqsClient.deleteMessage(req)
    }
}
