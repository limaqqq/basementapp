package com.example.basementapp.db

import com.example.basementapp.dcl.Offer
import com.example.basementapp.dcl.OfferIdResponse
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns

class OfferRepository {
    private val supabase = SbClient.supabase

    suspend fun addOffer(Offer: Offer):  Result<Long>{
        return try {
            val response = supabase.postgrest["Offer"].insert(
                mapOf(
                    "marketId" to Offer.marketId,
                    "clothId" to Offer.clothId,
                    "link" to Offer.link
                )
            ){
                select(columns = Columns.list("id"))
            }
                .decodeSingle<OfferIdResponse>()

            Result.success(response.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getOfferById(OfferId : Long): Result<Offer>{
        return try {
            val OfferId = supabase.postgrest["Offer"]
                .select(
                    columns = Columns.list("marketId","clothId","link")
                ) {
                    filter {
                        eq("id", OfferId)
                    }
                }
                .decodeSingle<Offer>()
            Result.success(OfferId)
        } catch (e : Exception){
            Result.failure(e)
        }
    }

}
