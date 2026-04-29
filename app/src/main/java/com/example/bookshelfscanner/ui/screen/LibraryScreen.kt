package com.example.bookshelfscanner.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.bookshelfscanner.model.Book

@Composable
fun LibraryScreen(
    onBack: () -> Unit,
) {
    var query by remember { mutableStateOf("") }
    val books = listOf(
        Book(title = "A Gyuruk Ura", author = "J. R. R. Tolkien", genre = "Fantasy"),
        Book(title = "Dune", author = "Frank Herbert", genre = "Sci-fi"),
        Book(title = "1984", author = "George Orwell", genre = "Disztopia"),
    )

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
                text = "Sajat konyvtar",
                style = MaterialTheme.typography.headlineSmall,
            )
            OutlinedButton(onClick = onBack) {
                Text("Vissza")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Kereses cim vagy iro alapjan") },
            singleLine = true,
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(books.filter { it.matches(query) }) { book ->
                LibraryBookRow(book = book)
            }
        }
    }
}

private fun Book.matches(query: String): Boolean {
    if (query.isBlank()) return true
    return title.contains(query, ignoreCase = true) ||
        author.contains(query, ignoreCase = true) ||
        genre.contains(query, ignoreCase = true)
}

@Composable
private fun LibraryBookRow(book: Book) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF7F4EF))
            .padding(12.dp),
    ) {
        Text(text = book.title, style = MaterialTheme.typography.titleSmall)
        Text(text = book.author, style = MaterialTheme.typography.bodyMedium)
        Text(text = book.genre, style = MaterialTheme.typography.bodySmall)
    }
}
