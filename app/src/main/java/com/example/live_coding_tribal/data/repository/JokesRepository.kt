package com.example.live_coding_tribal.data.repository

import com.example.live_coding_tribal.data.network.ApiClient
import javax.inject.Inject


class JokesRepository @Inject constructor(
    private val api : ApiClient
){
    suspend fun getAllCategories() : List<String>{
        val response = api.getAllCategories()
        return  response.body() ?: emptyList()
    }
}