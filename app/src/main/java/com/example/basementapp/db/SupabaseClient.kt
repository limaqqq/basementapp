package com.example.basementapp.db

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.logging.LogLevel
import io.github.jan.supabase.postgrest.Postgrest

object SbClient {

    val supabase = createSupabaseClient(
        supabaseUrl = "https://hqnufvkahsizwzcncjzl.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImhxbnVmdmthaHNpend6Y25janpsIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzE4NTUyMjEsImV4cCI6MjA4NzQzMTIyMX0.nJISKByb2ZMlleo02Lmt7KiUCrGxdqIPvnqXPVxQ4CM"
    ) {
        install(Postgrest)

        defaultLogLevel = LogLevel.ERROR
    }

}