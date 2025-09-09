package com.balance

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class BalanceApiSimpleApplication

fun main(args: Array<String>) {
    runApplication<BalanceApiSimpleApplication>(*args)
}
