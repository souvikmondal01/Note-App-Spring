package com.souvikmondal01.note_app.dataSources

import com.souvikmondal01.note_app.model.Note
import org.springframework.stereotype.Repository

@Repository
class NoteRepository {
    private val notes = mutableListOf<Note>(
        Note(
            title = "n1", description = "Souvik Mondal"
        )
    )

    fun getNotes() = notes

    fun addNote(note: Note): Note {
        val tempNote = notes.firstOrNull { it.id == note.id }
        if (tempNote == null) {
            notes.add(note)
            return note
        } else {
            throw IllegalArgumentException("Can not add note with id ${note.id}")
        }
    }

    fun patchNote(note: Note): Note {
        val tempNote = notes.firstOrNull {
            it.id == note.id
        }
        if (tempNote != null) {
            notes.remove(tempNote)
            notes.add(note)
            return note
        } else {
            throw NoSuchElementException("No note found with id: ${note.id}")
        }
    }

    fun deleteNote(noteId: String) {
        val tempNote = notes.firstOrNull {
            it.id == noteId
        }
        if (tempNote != null) {
            notes.remove(tempNote)
        } else {
            throw NoSuchElementException("No note found with id: $noteId")
        }
    }

}