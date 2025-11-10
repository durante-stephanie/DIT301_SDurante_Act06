package com.example.apiconnectapp
// (or your package name)

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    // In ApiService.kt
    @GET("top-headlines/category/technology/us.json")
    fun getTopHeadlines(): Call<NewsResponse>
}