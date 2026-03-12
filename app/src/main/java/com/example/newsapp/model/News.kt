package com.example.newsapp.model

data class News(
    val title: String,
    val date: String = "febrero 08 - 2024",
    val imageUrl: String? = null,
    val isFeatured: Boolean = false
)
