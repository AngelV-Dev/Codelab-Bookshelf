package com.example.bookshelf.data

import com.example.bookshelf.network.BooksApiService
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

interface BooksRepository {
    suspend fun getBooks(query: String): List<BookItem>
}

class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {
    override suspend fun getBooks(query: String): List<BookItem> = coroutineScope {
        val response = booksApiService.searchBooks(query)
        val basicBooks = response.items ?: emptyList()

        basicBooks.map { book ->
            async {
                try {
                    booksApiService.getBookDetails(book.id)
                } catch (e: Exception) {
                    book
                }
            }
        }.awaitAll()
    }
}