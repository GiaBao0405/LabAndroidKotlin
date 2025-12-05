package com.example.labandroidkotlin.network

import com.example.labandroidkotlin.models.User

interface ApiService {
    
    suspend fun getUsers(): List<User>
    
    suspend fun getUserById(id: Int): User
    
    suspend fun createUser(user: User): User
    
    suspend fun updateUser(id: Int, user: User): User
    
    suspend fun deleteUser(id: Int): Boolean
}

class ApiServiceImpl : ApiService {
    
    override suspend fun getUsers(): List<User> {
        // Simulate API call
        return listOf(
            User(1, "John Doe", "john@example.com", 25),
            User(2, "Jane Smith", "jane@example.com", 30)
        )
    }
    
    override suspend fun getUserById(id: Int): User {
        // Simulate API call
        return User(id, "User $id", "user$id@example.com", 25)
    }
    
    override suspend fun createUser(user: User): User {
        // Simulate API call
        return user
    }
    
    override suspend fun updateUser(id: Int, user: User): User {
        // Simulate API call
        return user.copy(id = id)
    }
    
    override suspend fun deleteUser(id: Int): Boolean {
        // Simulate API call
        return true
    }
}
