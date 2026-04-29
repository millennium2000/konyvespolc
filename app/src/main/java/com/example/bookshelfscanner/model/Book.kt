package com.example.bookshelfscanner.model

data class Book(
    val id: String = "",
    val userId: String = "",
    val title: String = "",
    val author: String = "",
    val genre: String = "",
    val sourceImageId: String? = null,
    val confidence: Float = 0f,
)
