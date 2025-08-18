package com.example.navigationtutorial

data class Note(val id: Int, val title: String, val content: String)

val dummyNotes = listOf(
    Note(1, "First Note", "This is the first note."),
    Note(2, "Second Note", "This is the second note."),
    Note(3, "Third Note", "This is the third note.")
)
