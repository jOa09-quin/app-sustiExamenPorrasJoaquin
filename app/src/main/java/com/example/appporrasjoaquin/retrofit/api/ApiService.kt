package com.example.appporrasjoaquin.retrofit.api

import com.example.appporrasjoaquin.retrofit.response.ProductoResponse
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    fun obtenerProductos(): Call<List<ProductoResponse>>
}