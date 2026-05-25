package com.example.bookshelf.data

import com.google.gson.annotations.SerializedName

data class QueryResponse(
    val items: List<BookItem>?
)

data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo?
)

data class VolumeInfo(
    val title: String?,
    val imageLinks: ImageLinks?
)

data class ImageLinks(
    val thumbnail: String?
) {
    val httpsThumbnail: String
        get() = thumbnail?.replace("http:", "https:") ?: ""
}