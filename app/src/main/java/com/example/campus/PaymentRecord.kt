package com.example.campus

data class PaymentRecord(
    val transactionId: String,
    val paymentDate: String,
    val amountPaid: Double,
    val paymentMode: String,
    val status: String
)
