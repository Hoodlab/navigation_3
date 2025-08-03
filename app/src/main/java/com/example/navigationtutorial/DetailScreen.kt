package com.example.navigationtutorial

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.navigation3.Note

@Composable
fun DetailScreen(modifier: Modifier = Modifier, noteId: Int,notes:List<Note>) {
    val note = notes.find { it.id == noteId }
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = note?.title ?: "No Title", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = note?.content ?: "No Content")
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {

            }
        ) {
            Text("Edit Note")
        }
    }
}