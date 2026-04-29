package com.example.bookshelfscanner.ocr

import android.content.Context
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

fun recognizeTextBlocksFromImage(
    context: Context,
    imageUri: Uri,
    onResult: (List<RecognizedTextBlock>) -> Unit,
    onError: (String) -> Unit,
) {
    val image = try {
        InputImage.fromFilePath(context, imageUri)
    } catch (exception: Exception) {
        onError(exception.message ?: "A kep nem olvashato.")
        return
    }

    TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
        .process(image)
        .addOnSuccessListener { result ->
            val blocks = result.textBlocks.mapNotNull { block ->
                val box = block.boundingBox ?: return@mapNotNull null
                RecognizedTextBlock(
                    text = block.text,
                    left = box.left,
                    top = box.top,
                    right = box.right,
                    bottom = box.bottom,
                )
            }
            onResult(blocks)
        }
        .addOnFailureListener { exception ->
            onError(exception.message ?: "Nem sikerult a szovegfelismeres.")
        }
}
