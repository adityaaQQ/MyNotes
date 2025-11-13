package com.example.mynotes

package com.example.mynotes.data

import java.io.Serializable

data class Note(
    val title: String,
    val content: String,
    val priority: String
) : Serializable