package ru.nto.team

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.format.ResolverStyle

// TODO: normalization, strict date parsing and collecting all available field errors.
object RequestValidation {

    private val dateFormat = DateTimeFormatter
        .ofPattern("uuuu-MM-dd'T'HH:mm:ss")
        .withResolverStyle(ResolverStyle.STRICT)

    private fun parseDate(value: String?): LocalDateTime? {
        val text = value?.trim() ?: return null
        if (text.length != 19) return null
        return try {
            LocalDateTime.parse(text, dateFormat)
        } catch (error: DateTimeParseException) {
            null
        }
    }

    fun checkFields(body: CreateRequestBody, now: LocalDateTime): MutableMap<String, String> {        val errors = checkTextFields(body)

        val from = parseDate(body.validFrom)
        val to = parseDate(body.validTo)

        if (from == null) {
            errors["validFrom"] = "Invalid start date"
        } else if (from < now) {
            errors["validFrom"] = "In the past"
        }
        if (to == null) {
            errors["validTo"] = "Invalid end date"
        }
        if (from != null && to != null) {
            if (to <= from) {
                errors["validTo"] = "End must be after start"
            } else if (to.toLocalDate() != from.toLocalDate()) {
                errors["validTo"] = "Visit must end on the same day"
            }
        }
        return errors
    }


    fun checkTextFields(body: CreateRequestBody): MutableMap<String, String> {
        val errors = mutableMapOf<String, String>()

        val fullName = body.fullName.orEmpty().trim()
        val phone = body.phone.orEmpty().trim()
        val organization = body.organization.orEmpty().trim()
        val purpose = body.purpose.orEmpty().trim()

        if (fullName.length !in 5..150) {
            errors["fullName"] = "ФИО должно содержать от 5 до 150 символов"
        }
        if (!phone.matches(Regex("\\+7[0-9]{10}"))) {
            errors["phone"] = "Введите телефон в формате +7XXXXXXXXXX"
        }
        if (organization.length > 150) {
            errors["organization"] = "Максимум 150 символов"
        }
        if (purpose.length !in 5..200) {
            errors["purpose"] = "Цель визита должна содержать от 5 до 200 символов"
        }

        return errors
    }
}
