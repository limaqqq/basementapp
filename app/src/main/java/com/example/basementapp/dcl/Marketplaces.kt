package com.example.basementapp.dcl

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Marketplaces(
    val id : Long? = null,
    val name : String,
    val email : String,
    val link : String
)

@Serializable
data class MarketplacesIdResponse(
    @SerialName("id") val id : Long
)

