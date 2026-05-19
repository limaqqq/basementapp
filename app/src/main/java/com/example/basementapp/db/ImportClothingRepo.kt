package com.example.basementapp.db

import com.example.basementapp.dcl.ImportClothing
import com.example.basementapp.dcl.ImportClothingIdResponse
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns

class ImportClothingRepository {
    private val supabase = SbClient.supabase

    suspend fun addImportClothing(ImportClothing: ImportClothing):  Result<Long>{
        return try {
            val response = supabase.postgrest["ImportClothing"].insert(
                mapOf(
                    "userId" to ImportClothing.userId,
                    "clothId" to ImportClothing.clothId
                )
            ){
                select(columns = Columns.list("id"))
            }
                .decodeSingle<ImportClothingIdResponse>()

            Result.success(response.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getImportClothingById(ImportClothingId : Long): Result<ImportClothing>{
        return try {
            val ImportClothingId = supabase.postgrest["ImportClothing"]
                .select(
                    columns = Columns.list("userId","clothId")
                ) {
                    filter {
                        eq("id", ImportClothingId)
                    }
                }
                .decodeSingle<ImportClothing>()
            Result.success(ImportClothingId)
        } catch (e : Exception){
            Result.failure(e)
        }
    }

}
