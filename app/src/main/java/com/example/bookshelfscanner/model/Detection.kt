package com.example.bookshelfscanner.model

data class Detection(
    val id: String = "",
    val shelfImageId: String = "",
    val bookId: String? = null,
    val recognizedText: String = "",
    val left: Float = 0f,
    val top: Float = 0f,
    val right: Float = 0f,
    val bottom: Float = 0f,
    val confidence: Float = 0f,
)
