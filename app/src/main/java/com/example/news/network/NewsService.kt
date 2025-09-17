package com.example.news.network

import com.example.news.model.RootNewsModel
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsService {

    @GET("everything")
    suspend fun getEverythingNews(
        @Query("q") query: String,
        @Query("apiKey") apiKey: String
    ): RootNewsModel






}
