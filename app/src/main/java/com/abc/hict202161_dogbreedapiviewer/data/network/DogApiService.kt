package com.abc.hict202161_dogbreedapiviewer.data.network

import com.abc.hict202161_dogbreedapiviewer.data.models.DogApiResponse
import retrofit2.http.GET

interface ApiService {
    @GET("breeds/image/random/10")
    suspend fun getRandomDogImages(): DogApiResponse
}