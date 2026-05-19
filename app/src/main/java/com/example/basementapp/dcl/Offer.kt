package com.example.basementapp.dcl

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class Offer(
    val id : Long? = null,
    val marketId : Long,
    val clothId : Long,
    val link : String
)

@Serializable
data class OfferIdResponse(
    @SerialName("id") val id : Long
)