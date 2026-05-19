package com.example.basementapp.dcl

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class Users(
    val id : Long? = null,
)

@Serializable
data class UsersIdResponse(
    @SerialName("id") val id : Long
)
