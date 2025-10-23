package com.example.myapplication

fun main() {
    val acc1 = SavingsAccount("S101", "George G.")
    val acc2 = VIPAccount("V202", "Mariam A.")

    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()
}
