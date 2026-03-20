package com.example.live_coding_tribal.data.network

import retrofit2.Response
import retrofit2.http.GET


interface ApiClient {

    @GET("jokes/categories")
    suspend fun getAllCategories() : Response<List<String>>

}