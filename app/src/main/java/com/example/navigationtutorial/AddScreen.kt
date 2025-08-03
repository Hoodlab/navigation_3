package com.example.navigationtutorial

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.navigation3.Note
import com.example.navigation3.dummyNotes
import kotlin.random.Random

@Composable
fun AddEditNoteScreen(noteId: Int?, modifier: Modifier = Modifier, onSaveBtnClick:(Note) -> Unit, onUpdateBtnClick:(Note) -> Unit) {
    val note = dummyNotes.find { it.id == noteId }
    var title by remember { mutableStateOf(note?.title ?: "") }
    var content by remember { mutableStateOf(note?.content ?: "") }

    Column(modifier = modifier.padding(16.dp)) {
        TextField(value = title, onValueChange = { title = it }, label = { Text("Title") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = content, onValueChange = { content = it }, label = { Text("Content") })
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (noteId == null){
                    onSaveBtnClick(
                        Note(
                            id = Random.nextInt(),
                            title = title,
                            content = content
                        )
                    )
                }else{
                    onUpdateBtnClick(
                        Note(
                            id = note!!.id,
                            title = title,
                            content = content
                        )
                    )
                }
            }
        ) {
            Text(if (noteId == null) "Save Note" else "Update Note")
        }
    }
}