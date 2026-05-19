package com.example.basementapp.db

import com.example.basementapp.dcl.Clothing
import com.example.basementapp.dcl.ClothingIdResponse
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns

class ClothingRepository {
    private val supabase = SbClient.supabase

    suspend fun addClothing(Clothing: Clothing):  Result<Long>{
        return try {
            val response = supabase.postgrest["Clothing"].insert(
                mapOf(
                    "color" to Clothing.color,
                    "size" to Clothing.size,
                    "material" to Clothing.material,
                    "fit" to Clothing.fit,
                    "gender" to Clothing.gender,
                    "seasonality" to Clothing.seasonality,
                    "type" to Clothing.type,
                    "photoId" to Clothing.photoId,
                    "degree" to Clothing.degree
                )
            ){
                select(columns = Columns.list("id"))
            }
                .decodeSingle<ClothingIdResponse>()

            Result.success(response.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getClothingById(ClothingId : Long): Result<Clothing>{
        return try {
            val ClothingId = supabase.postgrest["Clothing"]
                .select(
                    columns = Columns.list("color", "size", "material", "fit", "gender", "seasonality", "type", "photoId", "degree")
                ) {
                    filter {
                        eq("id", ClothingId)
                    }
                }
                .decodeSingle<Clothing>()
            Result.success(ClothingId)
        } catch (e : Exception){
            Result.failure(e)
        }
    }

}