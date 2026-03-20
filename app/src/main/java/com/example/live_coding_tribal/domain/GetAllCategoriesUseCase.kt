package com.example.live_coding_tribal.domain

import com.example.live_coding_tribal.data.repository.JokesRepository
import javax.inject.Inject

class GetAllCategoriesUseCase @Inject constructor(
    private val respository : JokesRepository
){
    suspend operator fun invoke() : List<String> = respository.getAllCategories()
}