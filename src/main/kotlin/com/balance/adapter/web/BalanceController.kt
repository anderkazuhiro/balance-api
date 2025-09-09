package com.balance.adapter.web

import com.balance.application.usecase.BalanceResponse
import com.balance.application.usecase.GetBalanceUseCase
import com.balance.domain.model.AccountId
import com.balance.domain.model.OwnerId
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*


@RestController
@RequestMapping("/api/v1/balances")
class BalanceController(
    private val getBalanceUseCase: GetBalanceUseCase
) {
    
    @GetMapping("/account/{accountId}")
    fun getBalanceByAccountId(@PathVariable accountId: String): ResponseEntity<BalanceResponse> {
        val accountIdDomain = AccountId(accountId)
        val balance = getBalanceUseCase.getBalanceByAccountId(accountIdDomain)
        
        return if (balance != null) {
            ResponseEntity.ok(balance)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    
    @GetMapping("/owner/{ownerId}")
    fun getBalanceByOwnerId(@PathVariable ownerId: String): ResponseEntity<BalanceResponse> {
        val ownerIdDomain = OwnerId(ownerId)
        val balance = getBalanceUseCase.getBalanceByOwnerId(ownerIdDomain)
        
        return if (balance != null) {
            ResponseEntity.ok(balance)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    
    @GetMapping("/health")
    fun health(): ResponseEntity<Map<String, String>> {
        return ResponseEntity.ok(mapOf(
            "status" to "UP",
            "service" to "balance-api-simple"
        ))
    }
}
