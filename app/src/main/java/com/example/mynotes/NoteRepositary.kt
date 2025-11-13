package com.example.mynotes.data

package com.example.mynotes.data

import java.util.ArrayList

object NoteRepository {
    val notesList = ArrayList<Note>()

    init {
        // Data contoh awal
        notesList.add(Note("Tugas Mobile", "Implementasi BottomNav, Fragment, dan RecyclerView", "Penting"))
        notesList.add(Note("Rapat Tim", "Jadwal rapat hari Jumat jam 10 pagi.", "Normal"))
        notesList.add(Note("Belanja", "Beli sabun, beras, dan telur.", "Rendah"))
    }
    fun addNote(note: Note) {
        notesList.add(0, note)
    }
}