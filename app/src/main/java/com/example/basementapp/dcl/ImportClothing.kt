package com.example.basementapp.dcl

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class ImportClothing(
    val id : Long? = null,
    val userId : Long,
    val clothId : Long
)

@Serializable
data class ImportClothingIdResponse(
    @SerialName("id") val id : Long
)