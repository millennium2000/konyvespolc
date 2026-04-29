package com.example.bookshelfscanner.ocr

data class RecognizedTextBlock(
    val text: String,
    val left: Int,
    val top: Int,
    val right: Int,
    val bottom: Int,
)
