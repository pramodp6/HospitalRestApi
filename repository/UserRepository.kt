package com.pramod.HospitalRestApi.repository


import com.pramod.HospitalRestApi.entity.Users
import org.springframework.data.jpa.repository.JpaRepository


interface UsersRepository : JpaRepository<Users, Int>{
    fun findByEmail(email: String): Users?
   // fun findUserById(id: Int): Users?

    fun existsByEmail(email: String): Boolean
}