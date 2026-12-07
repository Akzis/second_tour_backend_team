package ru.nto.team.repository

import org.springframework.data.jpa.repository.JpaRepository
import ru.nto.team.RequestStatus
import ru.nto.team.entity.Staff
import ru.nto.team.entity.PassRequest

interface PassRequestRepository : JpaRepository<PassRequest, Long> {
    fun findAllByHostOrderByValidFromAscIdAsc(host: Staff): List<PassRequest>

    fun findAllByHostAndStatusOrderByValidFromAscIdAsc(
        host: Staff,
        status: RequestStatus
    ): List<PassRequest>
    fun findAllByHostAndPhone(host: Staff, phone: String): List<PassRequest>
    fun findByIdAndHost(id: Long, host: Staff): PassRequest?
}
