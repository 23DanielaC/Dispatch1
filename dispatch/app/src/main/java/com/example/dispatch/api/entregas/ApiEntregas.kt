package com.example.dispatch.api.entregas

import com.example.dispatch.modelos.entregas.Entrega
import retrofit2.Call
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path


interface ApiEntregas {
    @GET("entregas")            fun getAll(): Call<List<Entrega>>
    @GET("entregas/{id}")       fun getById(@Path("id") id: Long): Call<Entrega>
    @POST("entregas")           fun create(@Body e: Entrega): Call<ResponseBody>
    @PUT("entregas/{id}")       fun update(@Path("id") id: Long, @Body e: Entrega): Call<ResponseBody>
    @DELETE("entregas/{id}")    fun delete(@Path("id") id: Long): Call<ResponseBody>
}