package com.example.bookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.bookshelf.data.NetworkBooksRepository
import com.example.bookshelf.network.BooksApiService
import com.example.bookshelf.ui.BooksViewModel
import com.example.bookshelf.ui.HomeScreen
import com.example.bookshelf.ui.theme.CodelabBookshelfTheme
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val retrofit = Retrofit.Builder()
            .baseUrl("https://www.googleapis.com/books/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(BooksApiService::class.java)
        val repository = NetworkBooksRepository(apiService)

        val viewModel = BooksViewModel(repository)

        setContent {
            CodelabBookshelfTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    HomeScreen(
                        booksUiState = viewModel.booksUiState,
                        retryAction = { viewModel.getBooks("jazz history") }
                    )
                }
            }
        }
    }
}