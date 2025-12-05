package com.example.labandroidkotlin.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.labandroidkotlin.models.User

class MainViewModel : ViewModel() {
    
    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> = _users
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    init {
        loadUsers()
    }
    
    private fun loadUsers() {
        _isLoading.value = true
        // Simulate loading users
        val userList = listOf(
            User(1, "John Doe", "john@example.com", 25),
            User(2, "Jane Smith", "jane@example.com", 30),
            User(3, "Bob Johnson", "bob@example.com", 22)
        )
        _users.value = userList
        _isLoading.value = false
    }
    
    fun refreshUsers() {
        loadUsers()
    }
}
