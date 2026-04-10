package com.example.dispatch.api.usuarios


import com.example.dispatch.modelos.usuarios.Usuario
import retrofit2.Call
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiUsuarios {
    @GET("usuarios")            fun getAll(): Call<List<Usuario>>
    @GET("usuarios/{id}")       fun getById(@Path("id") id: Long): Call<Usuario>
    @POST("usuarios")           fun create(@Body u: Usuario): Call<ResponseBody>
    @PUT("usuarios/{id}")       fun update(@Path("id") id: Long, @Body u: Usuario): Call<ResponseBody>
    @DELETE("usuarios/{id}")    fun delete(@Path("id") id: Long): Call<ResponseBody>
}