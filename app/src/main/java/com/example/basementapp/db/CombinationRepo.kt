package com.example.basementapp.db

import com.example.basementapp.dcl.Combination
import com.example.basementapp.dcl.CombinationIdResponse
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns

class CombinationRepository {
    private val supabase = SbClient.supabase

    suspend fun addCombination(Combination: Combination):  Result<Long>{
        return try {
            val response = supabase.postgrest["Combination"].insert(
                mapOf(
                    "userId" to Combination.userId
                )
            ){
                select(columns = Columns.list("id"))
            }
                .decodeSingle<CombinationIdResponse>()

            Result.success(response.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getCombinationById(CombinationId : Long): Result<Combination>{
        return try {
            val CombinationId = supabase.postgrest["Combination"]
                .select(
                    columns = Columns.list("userId")
                ) {
                    filter {
                        eq("id", CombinationId)
                    }
                }
                .decodeSingle<Combination>()
            Result.success(CombinationId)
        } catch (e : Exception){
            Result.failure(e)
        }
    }

}