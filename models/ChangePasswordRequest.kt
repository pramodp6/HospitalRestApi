package com.pramod.HospitalRestApi.models

data class ChangePasswordRequest(
    val newPassword: String,
    val oldPassword:String
)