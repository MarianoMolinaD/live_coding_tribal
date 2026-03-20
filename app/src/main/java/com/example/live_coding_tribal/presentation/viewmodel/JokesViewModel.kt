package com.example.live_coding_tribal.presentation.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.live_coding_tribal.domain.GetAllCategoriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JokesViewModel @Inject constructor(
    private val getAllCategoriesUseCase: GetAllCategoriesUseCase
) : ViewModel() {
    val categories = MutableLiveData<List<String>>()

    fun getAllCategories(){
        viewModelScope.launch {
            val result = getAllCategoriesUseCase()
            categories.postValue(result)
        }
    }
}