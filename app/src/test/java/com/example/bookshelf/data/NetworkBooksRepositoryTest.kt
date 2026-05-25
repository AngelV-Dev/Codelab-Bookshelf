package com.example.bookshelf.data

import com.example.bookshelf.network.BooksApiService
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class FakeBooksApiService : BooksApiService {
    override suspend fun searchBooks(query: String): QueryResponse {
        return QueryResponse(listOf(BookItem("1", VolumeInfo("Libro Falso", null))))
    }
    override suspend fun getBookDetails(volumeId: String): BookItem {
        return BookItem("1", VolumeInfo("Libro Falso", null))
    }
}

class NetworkBooksRepositoryTest {
    @Test
    fun networkBooksRepository_getBooks_verifyBookList() = runBlocking {
        val repository = NetworkBooksRepository(FakeBooksApiService())
        val books = repository.getBooks("query")
        assertEquals("Libro Falso", books[0].volumeInfo?.title)
    }
}