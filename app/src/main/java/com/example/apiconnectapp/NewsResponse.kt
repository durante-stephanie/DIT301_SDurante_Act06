package com.example.apiconnectapp
// (or your package name)

data class Article(
    val title: String,
    val description: String?,
    val url: String
)

data class NewsResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<Article>
)