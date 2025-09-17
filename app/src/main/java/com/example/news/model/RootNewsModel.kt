package com.example.news.model

data class RootNewsModel(
    val articles: List<Article> = emptyList(),
    val status: String ="",
    val totalResults: Int =0
)