package com.example.navigationtutorial

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.navigation3.Note

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onFabClick:() -> Unit,
    onNoteItemClick:(id: Int) -> Unit,
    notes: List<Note>
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onFabClick) {
                Icon(Icons.Default.Add, contentDescription = "Add Note")
            }
        },
        modifier = modifier
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            items(notes) { note ->
                ListItem(
                    headlineContent = { Text(note.title) },
                    supportingContent = { Text(note.content.take(50)) },
                    modifier = Modifier
                        .clickable {
                            onNoteItemClick(note.id)
                        }
                        .padding(8.dp)
                )
            }
        }
    }
}