package com.pramod.HospitalRestApi.services

import com.pramod.HospitalRestApi.entity.Users

import com.pramod.HospitalRestApi.repository.UsersRepository
import com.pramod.HospitalRestApi.exception.EmailAlreadyExistsException

import com.pramod.HospitalRestApi.exception.UserNotFoundException
import org.springframework.security.crypto.password.PasswordEncoder

import org.springframework.stereotype.Service


@Service
class UsersService(
    private val usersRepository: UsersRepository,
    private val passwordEncoder: PasswordEncoder

) {

    @Throws(EmailAlreadyExistsException::class)
    fun registerUser(user: Users): Users {
       if(usersRepository.existsByEmail(user.email)){
           throw EmailAlreadyExistsException("Email already exists")
       }

        val encryptedpassword = passwordEncoder.encode(user.password)
        val usertosave = user.copy(password = encryptedpassword)
        return usersRepository.save(usertosave)


    }

   fun getAllUsers():List<Users>{
        return usersRepository.findAll()
    }

    fun findUserByEmail(email: String): Users? {
        return usersRepository.findByEmail(email)

    }
    fun findUserById(id:Int): Users? {
        return usersRepository.findById(id).orElse(null)
    }

    fun updateUser(id: Int, updatedUser: Users): Users?{
        return if (usersRepository.existsById(id)) {
            val existingUsers = usersRepository.findById(id).orElse(null)
            val updatedUser = existingUsers?.copy(
                firstname = updatedUser.firstname,
                lastname = updatedUser.lastname,
                gender = updatedUser.gender,
                email = updatedUser.email,
                password = updatedUser.password,
                address = updatedUser.address
            )
            if (updatedUser != null) usersRepository.save(updatedUser) else null
        } else {
            null
        }
    }


    fun deleteUser(id: Int) {
        if (usersRepository.existsById(id)) {
            usersRepository.deleteById(id)
        }
    }

    fun changePassword(id: Int, oldPassword: String, newPassword: String) {
        val  user = usersRepository.findById(id).orElseThrow { UserNotFoundException("User not found") }
       user.password = passwordEncoder.encode(newPassword)
        usersRepository.save(user)

    }

}



