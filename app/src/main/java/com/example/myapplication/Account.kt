package com.example.myapplication

open class Account(
    val accountNumber: String,
    var ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double = balance

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited $amount successfully. New balance: $balance")
        } else {
            println("Deposit amount must be greater than 0.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrew $amount successfully. New balance: $balance")
        } else {
            println("Withdrawal failed")
        }
    }

    fun printInfo() {
        println("Account Number: $accountNumber")
        println("Owner Name: $ownerName")
        println("Balance: $balance")
    }
}



