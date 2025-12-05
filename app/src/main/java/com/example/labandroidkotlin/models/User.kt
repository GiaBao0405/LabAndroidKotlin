package com.example.labandroidkotlin.models

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val age: Int
) {
    fun isAdult(): Boolean {
        return age >= 18
    }
    
    fun getDisplayName(): String {
        return "$name ($email)"
    }
}
