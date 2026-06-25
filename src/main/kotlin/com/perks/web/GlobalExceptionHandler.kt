package com.perks.web

import com.perks.dto.ApiError
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(EmailTakenException::class)
    fun handleEmailTaken(ex: EmailTakenException) =
        error(HttpStatus.CONFLICT, ex.message)

    @ExceptionHandler(InvalidCredentialsException::class)
    fun handleBadCredentials(ex: InvalidCredentialsException) =
        error(HttpStatus.UNAUTHORIZED, ex.message)

    @ExceptionHandler(CardNotFoundException::class)
    fun handleCardNotFound(ex: CardNotFoundException) =
        error(HttpStatus.NOT_FOUND, ex.message)

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ApiError> {
        val msg = ex.bindingResult.fieldErrors.joinToString("; ") {
            "${it.field}: ${it.defaultMessage}"
        }
        return error(HttpStatus.BAD_REQUEST, msg)
    }

    private fun error(status: HttpStatus, message: String?): ResponseEntity<ApiError> =
        ResponseEntity.status(status).body(ApiError(status.value(), status.reasonPhrase, message))
}
