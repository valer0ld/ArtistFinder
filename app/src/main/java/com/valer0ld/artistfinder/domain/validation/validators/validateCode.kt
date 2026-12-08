package com.valer0ld.artistfinder.domain.validation.validators

import com.valer0ld.artistfinder.domain.validation.error_enums.CodeError

fun validateCode(code: String, isValid: Boolean) : CodeError? {
    return when {
        code.isBlank() -> CodeError.EMPTY
        !isValid -> CodeError.WRONG
        else -> null
    }
}