package com.example.navigationtutorial

import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable
import kotlin.collections.plus
import kotlin.collections.plusAssign
@Serializable
data object Home: NavKey
@Serializable
data class AddEditNote(val noteId: Int? = null): NavKey
@Serializable
data class Detail(val noteId: Int): NavKey

@Composable
fun MyNavigation(modifier: Modifier = Modifier) {
    val noteState = remember { mutableStateOf(dummyNotes) }
    val backstack = rememberNavBackStack(Home)
    NavDisplay(
        backStack = backstack,
        onBack = {backstack.removeLastOrNull()},
        entryProvider = entryProvider {
            entry <Home>{
                HomeScreen(
                    onFabClick = {
                        backstack.add(AddEditNote())

                    },
                    modifier = modifier,
                    onNoteItemClick = {id -> backstack.add(Detail(id))},
                    notes = noteState.value,
                )
            }
            entry<Detail>{key ->
                DetailScreen(noteId = key.noteId, modifier = modifier, notes = noteState.value)
            }
            entry<AddEditNote> { key ->
                AddEditNoteScreen(
                    noteId = key.noteId,
                    onSaveBtnClick = {
                        noteState.value += listOf(it)
                        backstack.removeLastOrNull()
                    },
                    onUpdateBtnClick = {note ->
                        noteState.value = noteState.value.map {
                            if (it.id == note.id) note else it
                        }
                        backstack.removeLastOrNull()
                    },
                    modifier = modifier
                )
            }
        }
    )
}







