package com.example.labandroidkotlin.constants

object AppConstants {
    
    // API Configuration
    const val BASE_URL = "https://api.example.com/"
    const val API_TIMEOUT = 30L
    
    // SharedPreferences Keys
    const val PREF_NAME = "LabAndroidKotlinPrefs"
    const val KEY_USER_ID = "user_id"
    const val KEY_USER_NAME = "user_name"
    const val KEY_IS_LOGGED_IN = "is_logged_in"
    
    // Intent Extra Keys
    const val EXTRA_USER_ID = "extra_user_id"
    const val EXTRA_MESSAGE = "extra_message"
    
    // Request Codes
    const val REQUEST_CODE_PERMISSION = 100
    const val REQUEST_CODE_CAMERA = 101
    
    // Database
    const val DATABASE_NAME = "lab_android_kotlin_db"
    const val DATABASE_VERSION = 1
    
    // Validation
    const val MIN_PASSWORD_LENGTH = 6
    const val MAX_USERNAME_LENGTH = 20
}
