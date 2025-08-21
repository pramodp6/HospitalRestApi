package com.pramod.HospitalRestApi.entity

import jakarta.persistence.*
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import org.hibernate.validator.constraints.Length

@Entity
@Table(name = "users")
data class Users(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int,
    @field:NotBlank(message = "Firstname is required")
    val firstname: String,
    @field:NotBlank(message = "Lastname is required")
    val lastname: String,
    @field:NotBlank(message = "Gender is required")
    val gender: String,

    @field:NotBlank(message = "Email is required")
    @field:Email(message = "Invalid email address")
    val email: String,

   // @JsonIgnore
    @field:Length(min = 6, message = "Password must be at least 6 characters long")
   //@field:NotBlank(message = "Password is required")
    //@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    var password: String,
    @field:NotBlank(message = "Address is required")
    val address: String,
//    @Column(name = "created_at", nullable = false)
//    val createdAt: LocalDateTime = LocalDateTime.now()
) {
    constructor() : this(0, "", "", "", "", "", "")
}