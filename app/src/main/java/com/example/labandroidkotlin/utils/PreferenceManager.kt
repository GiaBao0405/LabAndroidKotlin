package com.example.labandroidkotlin.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.labandroidkotlin.constants.AppConstants

class PreferenceManager(context: Context) {
    
    private val sharedPreferences: SharedPreferences = 
        context.getSharedPreferences(AppConstants.PREF_NAME, Context.MODE_PRIVATE)
    
    fun saveUserId(userId: Int) {
        sharedPreferences.edit().putInt(AppConstants.KEY_USER_ID, userId).apply()
    }
    
    fun getUserId(): Int {
        return sharedPreferences.getInt(AppConstants.KEY_USER_ID, -1)
    }
    
    fun saveUserName(userName: String) {
        sharedPreferences.edit().putString(AppConstants.KEY_USER_NAME, userName).apply()
    }
    
    fun getUserName(): String? {
        return sharedPreferences.getString(AppConstants.KEY_USER_NAME, null)
    }
    
    fun setLoggedIn(isLoggedIn: Boolean) {
        sharedPreferences.edit().putBoolean(AppConstants.KEY_IS_LOGGED_IN, isLoggedIn).apply()
    }
    
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(AppConstants.KEY_IS_LOGGED_IN, false)
    }
    
    fun clearAll() {
        sharedPreferences.edit().clear().apply()
    }
}
