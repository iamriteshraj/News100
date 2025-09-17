package com.example.news.utils

object ConstantData {
    var country: String = "in"
    var apiKey: String = "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx"
    val baseURL = "https://newsapi.org/v2/"


    fun getNewsTopicList(): List<String> {

        val categories = listOf(
            // India
            "Politics",
            "Business",
            "Technology",
            "Entertainment",
            "Sports",
            "Health",
            "Education",
            "Environment",
            "Crime",
            "Travel",

            // Worldwide
            "International",
            "Diplomacy",
            "Finance",
            "Science",
            "Medicine",
            "Climate",
            "Arts",
            "Culture",
            "Lifestyle",
            "Global Sports",

            // Extra / niche
            "Automotive",
            "Fashion",
            "Food",
            "Religion",
            "Weather"
        )
        return categories

    }


}