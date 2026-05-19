package com.example.basementapp.db

import com.example.basementapp.dcl.ElementCombination
import com.example.basementapp.dcl.ElementCombinationIdResponse
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns

class ElementCombinationRepository {
    private val supabase = SbClient.supabase

    suspend fun addElementCombination(ElementCombination: ElementCombination):  Result<Long>{
        return try {
            val response = supabase.postgrest["ElementCombination"].insert(
                mapOf(
                    "combId" to ElementCombination.combId,
                    "clothingId" to ElementCombination.clothingId
                )
            ){
                select(columns = Columns.list("id"))
            }
                .decodeSingle<ElementCombinationIdResponse>()

            Result.success(response.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getElementCombinationById(ElementCombinationId : Long): Result<ElementCombination>{
        return try {
            val ElementCombinationId = supabase.postgrest["ElementCombination"]
                .select(
                    columns = Columns.list("combId","clothingId")
                ) {
                    filter {
                        eq("id", ElementCombinationId)
                    }
                }
                .decodeSingle<ElementCombination>()
            Result.success(ElementCombinationId)
        } catch (e : Exception){
            Result.failure(e)
        }
    }

}
