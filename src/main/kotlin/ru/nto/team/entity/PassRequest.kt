package ru.nto.team.entity

import ru.nto.team.RequestStatus

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToMany
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDateTime

// TODO: JPA entity for pass_request, including a staff association and generated Long ID.
// No @Entity yet: the unfinished model must not prevent application startup.

@Entity
@Table(name = "pass_request")
class PassRequest(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    @ManyToOne
    @JoinColumn(name = "host_id")
    var host: Staff,

    @Column(name = "full_name")
    var fullName: String,

    @Column(name = "phone")
    var phone: String,

    @Column(name = "organization")
    var organization: String?,

    @Column(name = "purpose")
    var purpose: String,

    @Column(name = "valid_from")
    var validFrom: LocalDateTime,

    @Column(name = "valid_to")
    var validTo: LocalDateTime,

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    var status: RequestStatus,

    @Column(name = "comment")
    var comment: String?,

    @Column(name = "created_at")
    var createdAt: LocalDateTime,

    @Column(name = "updated_at")
    var updatedAt: LocalDateTime,
)
