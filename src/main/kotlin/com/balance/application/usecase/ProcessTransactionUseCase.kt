package com.balance.application.usecase

import com.balance.domain.model.*
import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.time.Instant


@Service
class ProcessTransactionUseCaseProcessTransactionUseCase(
    private val accountRepository: com.balance.domain.port.AccountRepository,
    private val transactionRepository: com.balance.domain.port.TransactionRepository
) {
    

    fun processTransaction(transactionData: TransactionData): TransactionResult {
        return try {
            val account = accountRepository.findById(transactionData.accountId)
                ?: return TransactionResult.error("Account not found")
            
            if (!account.isActive()) {
                return TransactionResult.error("Account is not active")
            }
            
            val transaction = Transaction(
                id = TransactionId.generate(),
                accountId = transactionData.accountId,
                type = transactionData.type,
                amount = transactionData.amount,
                status = TransactionStatus.PENDING,
                timestamp = Instant.now(),
                createdAt = Instant.now()
            )
            
            val validationResult = validateTransaction(account, transaction)
            if (!validationResult.isValid) {
                return TransactionResult.error(validationResult.errorMessage ?: "Invalid transaction")
            }
            
            val updatedAccount = applyTransaction(account, transaction)
            
            val savedTransaction = transactionRepository.save(transaction)
            accountRepository.update(updatedAccount)

            TransactionResult.success(savedTransaction)
            
        } catch (e: Exception) {
            TransactionResult.error("Error processing transaction: ${e.message}")
        }
    }
    
    private fun validateTransaction(account: Account, transaction: Transaction): ValidationResult {
        if (account.balance.currency != transaction.amount.currency) {
            return ValidationResult.invalid("Currency mismatch")
        }
        
        if (transaction.isDebit()) {
            val newBalance = account.balance.subtract(transaction.amount)
            if (newBalance.amount < BigDecimal.ZERO) {
                return ValidationResult.invalid("Insufficient funds")
            }
        }
        
        return ValidationResult.valid()
    }
    
    private fun applyTransaction(account: Account, transaction: Transaction): Account {
        val newBalance = when (transaction.type) {
           TransactionType.CREDIT -> account.balance.add(transaction.amount)
            TransactionType.DEBIT -> account.balance.subtract(transaction.amount)
        }
        
        return account.updateBalance(newBalance, Instant.now())
    }
}


data class TransactionData(
    val accountId: AccountId,
    val type: com.balance.domain.model.TransactionType,
    val amount: Money
)


sealed class TransactionResult {
    data class Success(val transaction: Transaction) : TransactionResult()
    data class Error(val message: String) : TransactionResult()
    
    companion object {
        fun success(transaction: Transaction) = Success(transaction)
        fun error(message: String) = Error(message)
    }
}


data class ValidationResult(
    val isValid: Boolean,
    val errorMessage: String? = null
) {
    companion object {
        fun valid() = ValidationResult(true)
        fun invalid(message: String) = ValidationResult(false, message)
    }
}
