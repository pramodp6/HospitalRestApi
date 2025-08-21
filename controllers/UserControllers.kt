package com.pramod.HospitalRestApi.controllers
import com.pramod.HospitalRestApi.entity.Users
import com.pramod.HospitalRestApi.services.UsersService
import com.pramod.HospitalRestApi.utils.ApiResponseError
import com.pramod.HospitalRestApi.models.ChangePasswordRequest
import com.pramod.HospitalRestApi.exception.EmailAlreadyExistsException
import com.pramod.HospitalRestApi.utls.ApiResponse
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.validation.BindingResult
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")

class UsersController(private val usersService: UsersService,private val passwordEncoder: PasswordEncoder) {


    @GetMapping("/")
    fun getAllUsers(): ResponseEntity<ApiResponse> {
        val users = usersService.getAllUsers()
        return ResponseEntity.ok(ApiResponse(true, "User find successfully ", users))
    }


    @PostMapping("/register")
    fun registerUser(@Valid @RequestBody user: Users, bindingResult: BindingResult): Any {

        if (bindingResult.hasErrors()) {
            val errors = bindingResult.fieldErrors.joinToString(", ") { it.defaultMessage ?: "Invalid field" }
            return ApiResponseError(false, errors.toString(),)
        }

        return try {
            val createdUser = usersService.registerUser(user)
            ResponseEntity.ok(ApiResponse(true, "User registered successfully", createdUser))
        } catch (e: EmailAlreadyExistsException) {
            ResponseEntity.badRequest().body(ApiResponseError(true, e.message.toString()))
        }
    }




    @GetMapping("/id")
    fun findUserById(@RequestParam("id")id:Int):ResponseEntity<out Any>{
        val user = usersService.findUserById(id)
        return if (user !=null){
            ResponseEntity.ok(ApiResponse(true,"UserId sucessfully find",user))
        }else{
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponseError(true, "User not found"))

        }
    }


  @GetMapping("/email")
    fun findUserByEmail(@RequestParam("email")email:String): ResponseEntity<out Any> {
      val user = usersService.findUserByEmail(email)
      return if (user !=null){
          ResponseEntity.ok(ApiResponse(true,"User sucessfully find",user))
      }else{
          ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponseError(true, "User not found"))

      }
    }

    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: Int): ResponseEntity<out Any> {
        val user = usersService.deleteUser(id)
        return if (user != null) {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponseError(true, "Delete Record"))
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponseError(false, "User not found"))
        }
    }
    @PutMapping("/{id}")
    fun updateUser(@PathVariable id: Int, @RequestBody updatedUser: Users): ResponseEntity<out Any> {
        val updated = usersService.updateUser(id, updatedUser)
        return if (updated != null) {
            ResponseEntity.ok(ApiResponse(true,"update User Detailed",updated))
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponseError(true, "User not Update detailed"))
        }
    }



    @PostMapping("/login")
    fun login(@RequestBody loginRequest: Users): ResponseEntity<out Any> {
        val user = usersService.findUserByEmail(loginRequest.email)
        if (user != null && passwordEncoder.matches(loginRequest.password, user.password)) {
            return ResponseEntity.ok(ApiResponse(true, "Login successful", user))

        }else{
          return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ApiResponseError(false,"Invalid email or password" ))
        }

    }
//********errroecode****/
    @PatchMapping("/{id}/password")
    fun ChangePassword(@PathVariable id:Int,@RequestBody request: ChangePasswordRequest):ResponseEntity<out Any>{
       val user = usersService.changePassword(id,request.oldPassword,request.newPassword)
        if (user !=null){
            return ResponseEntity.ok(ApiResponse(true, "Login successful", user))
        }else{
            return ResponseEntity.ok(ApiResponseError(true, "oldPassword Invalid"))
        }
        return ResponseEntity.ok(ApiResponseError(true, user.toString()))
    }


}



