package com.souvikmondal01.note_app.services

import com.souvikmondal01.note_app.dataSources.NoteRepository
import com.souvikmondal01.note_app.model.Note
import org.springframework.stereotype.Service

@Service
class NoteService(
    private val repository: NoteRepository
) {
    fun getNotes(): List<Note> = repository.getNotes()

    fun createNote(note: Note): Note = repository.addNote(note)

    fun patchNote(note: Note): Note = repository.patchNote(note)

    fun deleteNote(id: String) {
        repository.deleteNote(id)
    }
}