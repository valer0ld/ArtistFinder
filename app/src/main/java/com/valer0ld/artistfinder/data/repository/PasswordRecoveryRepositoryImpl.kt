package com.valer0ld.artistfinder.data.repository

import com.valer0ld.artistfinder.domain.repository.PasswordRecoveryRepository
import javax.inject.Inject

class PasswordRecoveryRepositoryImpl @Inject constructor(

): PasswordRecoveryRepository {
    override suspend fun sendCode(email: String) {

    }

    override suspend fun verifyCode(email: String, code: String): Boolean {
        return code.isNotBlank()
    }

    override suspend fun resetPassword(email: String, password: String) {

    }

}