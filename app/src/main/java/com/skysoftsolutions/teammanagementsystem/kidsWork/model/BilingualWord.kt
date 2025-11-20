package com.skysoftsolutions.teammanagementsystem.kidsWork.model


data class BilingualWord(
    val id: Int,
    val english: String,
    val hindi: String,
    val imageRes: String,
    var completed: Boolean = false   // 👈 new
)
