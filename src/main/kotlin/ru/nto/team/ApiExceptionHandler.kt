package ru.nto.team

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

// TODO: implement domain errors and validation errors. This only makes unfinished routes usable.
class ApiException(val status: Int, message: String) : RuntimeException(message)
class FieldErrors(val fields: Map<String, String>) : RuntimeException()


@RestControllerAdvice
class ApiExceptionHandler {
    @ExceptionHandler(FieldErrors::class)
    fun handleFieldErrors(error: FieldErrors): ResponseEntity<Map<String, Map<String, String>>> {
        return ResponseEntity.badRequest().body(mapOf("errors" to error.fields))
    }
    @ExceptionHandler(ApiException::class)
    fun handleApiException(error: ApiException): ResponseEntity<Map<String, String>> {
        return ResponseEntity.status(error.status)
            .body(mapOf("error" to error.message.orEmpty()))
    }
}
