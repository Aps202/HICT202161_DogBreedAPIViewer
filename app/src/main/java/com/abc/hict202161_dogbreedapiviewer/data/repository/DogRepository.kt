package com.abc.hict202161_dogbreedapiviewer.data.repository

import com.abc.hict202161_dogbreedapiviewer.data.models.DogApiResponse
import com.abc.hict202161_dogbreedapiviewer.data.network.RetrofitInstance

class DogRepository {
    private val apiService = RetrofitInstance.apiService

    suspend fun getRandomDogImages(): DogApiResponse {
        return apiService.getRandomDogImages()
    }
}