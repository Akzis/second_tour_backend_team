package ru.nto.team.service

import ru.nto.team.ApiException

import ru.nto.team.dto.ProfileDto
import ru.nto.team.entity.Staff
import ru.nto.team.repository.StaffRepository

import org.springframework.stereotype.Service

@Service
class StaffService(private val staffRepository: StaffRepository){
    fun profile(code: String): ProfileDto {
        val staff = findStaff(code)
        return ProfileDto(staff.fullName)
    }

    fun findStaff(code: String): Staff {
        if (!code.matches(Regex("[A-Za-z0-9]{4}"))) {
            throw ApiException(400, "Invalid code format")
        }

        val staff = staffRepository.findByCode(code)
        if (staff == null) {
            throw ApiException(401, "Unauthorized")
        }

        return staff
    }
}
