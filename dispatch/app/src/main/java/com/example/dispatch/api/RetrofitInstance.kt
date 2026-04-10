package com.example.dispatch.api

import com.example.dispatch.api.auth.ApiAuth
import com.example.dispatch.api.devoluciones.ApiDevoluciones
import com.example.dispatch.api.entregas.ApiEntregas
import com.example.dispatch.api.usuarios.ApiUsuarios
import com.example.dispatch.modelos.auth.LoginRequest
import com.example.dispatch.modelos.auth.LoginResponse
import com.example.dispatch.modelos.auth.MeResponse
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    //  Cambia por tu IP local
    private const val BASE_URL = "http://192.168.5.110:8080/"

    // Token se actualiza después del login
    var token: String = ""

    // ── Cliente público (sin token) ────────────────────────────────────────────
    private val publicRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // ── Cliente autenticado — lee el token CADA VEZ que hace una petición ──────
    private fun buildAuthRetrofit(): Retrofit {
        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val req = chain.request().newBuilder()
                    .addHeader("Authorization", "Bearer $token")
                    .build()
                chain.proceed(req)
            }
            .build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // ── APIs públicas ──────────────────────────────────────────────────────────
    val apiAuth: ApiAuth by lazy {
        publicRetrofit.create(ApiAuth::class.java)
    }

    // ── APIs autenticadas — se crean FRESH en cada llamada para leer el token ──
    val apiUsuarios: ApiUsuarios
        get() = buildAuthRetrofit().create(ApiUsuarios::class.java)

    val apiEntregas: ApiEntregas
        get() = buildAuthRetrofit().create(ApiEntregas::class.java)

    val apiDevoluciones: ApiDevoluciones
        get() = buildAuthRetrofit().create(ApiDevoluciones::class.java)
}