package com.abc.hict202161_dogbreedapiviewer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abc.hict202161_dogbreedapiviewer.data.repository.DogRepository
import com.abc.hict202161_dogbreedapiviewer.ui.state.DogUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DogViewModel : ViewModel() {
    private val repository = DogRepository()

    private val _uiState = MutableStateFlow(DogUiState(isLoading = true))
    val uiState: StateFlow<DogUiState> = _uiState.asStateFlow()

    init {
        loadDogData()
    }

    fun loadDogData() {
        viewModelScope.launch {
            _uiState.value = DogUiState(isLoading = true)

            try {
                val response = repository.getRandomDogImages()
                _uiState.value = DogUiState(
                    imageUrls = response.message,
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = DogUiState(
                    isLoading = false,
                    error = "Failed to load images: ${e.message}"
                )
            }
        }
    }

    fun retry() {
        loadDogData()
    }
}