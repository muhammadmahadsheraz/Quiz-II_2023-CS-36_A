package com.example.quizii.model

data class NewsResponse(
    val articles: List<NewsArticle>
)

data class NewsArticle(
    val title: String,
    val description: String?,
    val content: String?,
    val image: String?,
    val publishedAt: String,
    val url: String,
    val source: Source
)

data class Source(
    val name: String
)