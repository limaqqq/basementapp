package com.example.basementapp.dcl

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class Combination(
    val id : Long? = null,
    val userId : String
)

@Serializable
data class CombinationIdResponse(
    @SerialName("id") val id: Long
)