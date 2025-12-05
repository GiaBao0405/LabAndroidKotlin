package com.example.labandroidkotlin.repository

import com.example.labandroidkotlin.models.User

class UserRepository {
    
    private val users = mutableListOf<User>()
    
    init {
        // Initialize with some sample data
        users.addAll(
            listOf(
                User(1, "Alice Johnson", "alice@example.com", 28),
                User(2, "Bob Smith", "bob@example.com", 35),
                User(3, "Charlie Brown", "charlie@example.com", 24),
                User(4, "Diana Prince", "diana@example.com", 30),
                User(5, "Eve Wilson", "eve@example.com", 27)
            )
        )
    }
    
    fun getAllUsers(): List<User> {
        return users.toList()
    }
    
    fun getUserById(id: Int): User? {
        return users.find { it.id == id }
    }
    
    fun addUser(user: User) {
        users.add(user)
    }
    
    fun updateUser(user: User) {
        val index = users.indexOfFirst { it.id == user.id }
        if (index != -1) {
            users[index] = user
        }
    }
    
    fun deleteUser(id: Int) {
        users.removeIf { it.id == id }
    }
}
