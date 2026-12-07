package ru.nto.team.dto

import java.time.LocalDateTime
import ru.nto.team.RequestStatus

class RequestListDto(
    val id: Long,
    val fullName: String,
    val validFrom: LocalDateTime,
    val validTo: LocalDateTime,
    val status: RequestStatus
)
