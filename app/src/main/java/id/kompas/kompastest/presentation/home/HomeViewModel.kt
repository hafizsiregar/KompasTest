package id.kompas.kompastest.presentation.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.kompas.kompastest.data.model.HomeAggregate
import id.kompas.kompastest.data.repository.NewsRepository
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repo: NewsRepository
) : ViewModel() {
    var state by mutableStateOf<HomeState>(HomeState.Loading); private set
    var bookmarkedTitles by mutableStateOf<Set<String>>(emptySet()); private set

    init { 
        load()
        observeBookmarks()
    }
    
    private fun observeBookmarks() = viewModelScope.launch {
        repo.bookmarks().collect { bookmarks ->
            bookmarkedTitles = bookmarks.map { it.title }.toSet()
        }
    }
    
    fun load() = viewModelScope.launch {
        runCatching { repo.home() }
            .onSuccess { state = HomeState.Success(it) }
            .onFailure { state = HomeState.Error(it.message ?: "Error") }
    }
    
    fun toggleBookmark(title: String, desc: String?) = viewModelScope.launch {
        repo.toggleBookmark(title, desc)
    }
    
    fun isBookmarked(title: String): Boolean = bookmarkedTitles.contains(title)
}
sealed interface HomeState {
    object Loading: HomeState
    data class Success(val data: HomeAggregate): HomeState
    data class Error(val msg: String): HomeState
}
