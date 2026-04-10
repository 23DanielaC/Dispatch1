package com.example.dispatch.api.auth

import com.example.dispatch.modelos.auth.LoginRequest
import com.example.dispatch.modelos.auth.LoginResponse
import com.example.dispatch.modelos.auth.MeResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST


interface ApiAuth {
    @POST("auth/login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    @GET("auth/me")
    fun me(@Header("Authorization") token: String): Call<MeResponse>
}