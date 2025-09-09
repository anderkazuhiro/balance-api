package com.balance.domain.port



interface MessageQueue {
    data class ReceivedMessage(val body: String, val receiptHandle: String)
    fun sendMessage(message: String)
    fun receiveMessages(): List<ReceivedMessage>
    fun deleteMessage(receiptHandle: String)
}
