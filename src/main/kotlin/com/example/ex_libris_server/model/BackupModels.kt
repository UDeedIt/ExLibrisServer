// src/main/kotlin/com/example/ex_libris_server/model/BackupModels.kt

package com.example.ex_libris_server.model

import kotlinx.serialization.Serializable
import java.util.Collections.emptyList

/// Represents the full library snapshot used for backup/restore operations.
@Serializable
data class LibrarySnapshot(
    val authors: List<AuthorSnapshot> = emptyList(),
    val categories: List<CategorySnapshot> = emptyList(),
    val books: List<BookSnapshot> = emptyList(),
)

/// Minimal representation of an author for backup purposes.
@Serializable
data class AuthorSnapshot(
    val name: String,
    val bio: String? = null,
)

/// Minimal representation of a category for backup purposes.
@Serializable
data class CategorySnapshot(
    val name: String,
    val description: String? = null,
)

/// Minimal representation of a book for backup purposes.
///
/// Books reference authors and categories by name only.
@Serializable
data class BookSnapshot(
    val title: String,
    val authorName: String? = null,
    val isbn: String? = null,
    val readingStatus: String,
    val categories: List<String> = emptyList(),
)
