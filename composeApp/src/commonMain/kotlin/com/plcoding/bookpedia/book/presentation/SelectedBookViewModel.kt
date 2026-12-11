package com.plcoding.bookpedia.book.presentation

import androidx.lifecycle.ViewModel
import com.plcoding.bookpedia.book.domain.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/*
* This view model contains the selected book across two screens. It will be shared between two screens, which will be the book list screen
*  and the book detail screen. Because the book detail API endpoint just gives the book description, we also need the book details that
*  we previously fetched for the book list book item. Using this view model we share that selected book across the two screens and
*  we didn't use a nav argument for it because it is a pretty big bundled object (Book object) to share. (which possibly may cause crashes)
* It should also be noted that the only thing that this shared view model contains is the state that needs to be shared,
*  not all of the logic of view models from both the screens. Both screens will now implement two view models:
1. One will be their own view model.
2. Another will be the shared one.
It is highly discouraged to use single unified God view model for both the screens combined.
* */

class SelectedBookViewModel : ViewModel() {
    private val _selectedBook = MutableStateFlow<Book?>(null)
    val selectedBook = _selectedBook.asStateFlow()

    fun onSelectBook(book: Book?) {
        _selectedBook.value = book
    }
}