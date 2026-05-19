package com.example.basementapp.dcl

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ElementCombination(
    val id : Long? = null,
    val combId : Long? = null,
    val clothingId : Long? = null,
)

@Serializable
data class ElementCombinationIdResponse(
    @SerialName("id") val id : Long
)