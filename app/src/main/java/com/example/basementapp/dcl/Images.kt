package com.example.basementapp.dcl

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Images(
    val id : Long? = null,
    val photoId : String
)

@Serializable
data class ImagesIdResponse(
    @SerialName("id") val id : Long
)
