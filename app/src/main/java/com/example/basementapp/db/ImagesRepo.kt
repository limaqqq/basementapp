package com.example.basementapp.db

import com.example.basementapp.dcl.Images
import com.example.basementapp.dcl.ImagesIdResponse
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns

class ImagesRepository {
    private val supabase = SbClient.supabase

    suspend fun addImages(Images: Images):  Result<Long>{
        return try {
            val response = supabase.postgrest["Images"].insert(
                mapOf(
                    "photoId" to Images.photoId
                )
            ){
                select(columns = Columns.list("id"))
            }
                .decodeSingle<ImagesIdResponse>()

            Result.success(response.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getImagesById(ImagesId : Long): Result<Images>{
        return try {
            val ImagesId = supabase.postgrest["Images"]
                .select(
                    columns = Columns.list("photoId")
                ) {
                    filter {
                        eq("id", ImagesId)
                    }
                }
                .decodeSingle<Images>()
            Result.success(ImagesId)
        } catch (e : Exception){
            Result.failure(e)
        }
    }

}
