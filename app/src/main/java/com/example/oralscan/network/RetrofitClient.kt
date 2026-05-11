package com.example.oralscan.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Use your PC's IP address here!
    // Open CMD → type ipconfig → find IPv4 address
    // Example: 192.168.1.5
    private const val BASE_URL = "http://172.20.10.3/oralscan_api/"

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}