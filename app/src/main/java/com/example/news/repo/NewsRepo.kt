package com.example.news.repo

import com.example.news.model.RootNewsModel
import com.example.news.network.NewsService
import javax.inject.Inject


class NewsRepo @Inject constructor(private val newsService: NewsService) {

    suspend fun getEverythingNews(query: String, apiKey: String): RootNewsModel? {
        return try {
            newsService.getEverythingNews(query, apiKey)

        } catch (e: Exception) {
            null
        }
    }
}