package com.example.dispatch.api.devoluciones

import com.example.dispatch.modelos.devoluciones.Devolucion
import retrofit2.Call
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiDevoluciones {
    @GET("devoluciones")        fun getAll(): Call<List<Devolucion>>
    @GET("devoluciones/{id}")   fun getById(@Path("id") id: Long): Call<Devolucion>
    @POST("devoluciones")       fun create(@Body d: Devolucion): Call<ResponseBody>
    @PUT("devoluciones/{id}")   fun update(@Path("id") id: Long, @Body d: Devolucion): Call<ResponseBody>
    @DELETE("devoluciones/{id}") fun delete(@Path("id") id: Long): Call<ResponseBody>
}