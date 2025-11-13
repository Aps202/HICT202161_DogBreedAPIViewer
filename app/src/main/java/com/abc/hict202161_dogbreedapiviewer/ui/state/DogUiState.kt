package com.abc.hict202161_dogbreedapiviewer.ui.state

data class DogUiState(
    val imageUrls: List<String> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)