package com.skysoftsolutions.teammanagementsystem.enrollments.model

data class Registration(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val gender: String = "",
    val address: String = "",
    val amountPayable: Long = 0L,
    val couponCode: String = "",
    val paymentMethod: String = "",
    val status: String = "",
    val timestamp: String = "",
    val transactionId: String = ""
)
