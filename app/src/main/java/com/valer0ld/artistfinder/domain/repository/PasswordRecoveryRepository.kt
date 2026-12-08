package com.valer0ld.artistfinder.domain.repository

interface PasswordRecoveryRepository {
    suspend fun sendCode(email:String)
    suspend fun verifyCode(email: String, code: String): Boolean
    suspend fun resetPassword(email: String, password: String)
}