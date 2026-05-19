package com.example.basementapp.db

import com.example.basementapp.dcl.Marketplaces
import com.example.basementapp.dcl.MarketplacesIdResponse
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns

class MarketplacesRepository {
    private val supabase = SbClient.supabase

    suspend fun addMarketplaces(Marketplaces: Marketplaces):  Result<Long>{
        return try {
            val response = supabase.postgrest["Marketplaces"].insert(
                mapOf(
                    "name" to Marketplaces.name,
                    "email" to Marketplaces.email,
                    "link" to Marketplaces.link
                )
            ){
                select(columns = Columns.list("id"))
            }
                .decodeSingle<MarketplacesIdResponse>()

            Result.success(response.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMarketplacesById(MarketplacesId : Long): Result<Marketplaces>{
        return try {
            val MarketplacesId = supabase.postgrest["Marketplaces"]
                .select(
                    columns = Columns.list("name","email","link")
                ) {
                    filter {
                        eq("id", MarketplacesId)
                    }
                }
                .decodeSingle<Marketplaces>()
            Result.success(MarketplacesId)
        } catch (e : Exception){
            Result.failure(e)
        }
    }

}
