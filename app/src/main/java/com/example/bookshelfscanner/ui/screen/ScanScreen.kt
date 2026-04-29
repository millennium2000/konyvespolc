package com.example.bookshelfscanner.ui.screen

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.bookshelfscanner.ocr.RecognizedTextBlock
import com.example.bookshelfscanner.ocr.recognizeTextBlocksFromImage

@Composable
fun ScanScreen(
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    var selectedImageUri by remember { mutableStateOf<android.net.Uri?>(null) }
    var recognizedBlocks by remember { mutableStateOf<List<RecognizedTextBlock>>(emptyList()) }
    var isProcessing by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
    ) { uri ->
        selectedImageUri = uri
        recognizedBlocks = emptyList()
        errorMessage = null

        if (uri != null) {
            isProcessing = true
            recognizeTextBlocksFromImage(
                context = context,
                imageUri = uri,
                onResult = { blocks ->
                    recognizedBlocks = blocks
                    isProcessing = false
                },
                onError = { message ->
                    errorMessage = message
                    isProcessing = false
                },
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Polc felismerese",
                style = MaterialTheme.typography.headlineSmall,
            )
            OutlinedButton(onClick = onBack) {
                Text("Vissza")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(Color(0xFFE8DFD1)),
            contentAlignment = Alignment.Center,
        ) {
            if (selectedImageUri == null) {
                Text("Valassz egy polcfotot az OCR inditasahoz")
            } else {
                AsyncImage(
                    model = selectedImageUri,
                    contentDescription = "Kivalasztott polcfoto",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { imagePicker.launch("image/*") },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Foto valasztasa")
        }
        Spacer(modifier = Modifier.height(16.dp))
        if (isProcessing) {
            Text(
                text = "Szovegfelismeres folyamatban...",
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
        errorMessage?.let { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
        Text(
            text = "Felismert szovegek",
            style = MaterialTheme.typography.titleMedium,
        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (!isProcessing && recognizedBlocks.isEmpty()) {
                item {
                    Text(
                        text = "Meg nincs talalat. Valassz egy jo minosegu, eles polcfotot.",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
            items(recognizedBlocks) { block ->
                RecognizedTextRow(block = block)
            }
        }
    }
}

@Composable
private fun RecognizedTextRow(block: RecognizedTextBlock) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF7F4EF))
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = block.text, style = MaterialTheme.typography.titleSmall)
            Text(
                text = "Pozicio: ${block.left}, ${block.top}, ${block.right}, ${block.bottom}",
                style = MaterialTheme.typography.bodySmall,
            )
        }
        Spacer(modifier = Modifier.size(12.dp))
    }
}
