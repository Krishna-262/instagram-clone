package com.example.instagramclone.presentation.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.instagramclone.InstagramApplication
import com.example.instagramclone.data.local.SessionManager
import com.example.instagramclone.data.model.Post
import com.example.instagramclone.data.repository.FeedRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FeedViewModel(
    private val repository: FeedRepository,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _feedState = MutableStateFlow<FeedUiState>(FeedUiState.Loading)
    val feedState: StateFlow<FeedUiState> = _feedState

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()


    init {
        viewModelScope.launch {
            repository.posts.collect { posts ->
                _feedState.value = FeedUiState.Success(posts)
            }
        }
        refreshFeed()
    }

    fun refreshFeed() {
        viewModelScope.launch {
            _isRefreshing.value = true
            try {
                // just calling the api here, thus the init block ui updates will taken care
                repository.refreshFeed()

            } catch (e: Exception) {
                // as now nothing , cached data to be displayed here
                // one snack bar can be implemented here
                e.printStackTrace()
                _feedState.value = FeedUiState.Error(e.message ?: "Failed to reload")
            } finally {
                _isRefreshing.value = false
            }
        }
    }

    fun toggleLike(post: Post) {
        viewModelScope.launch {
            // for the update of the UI
            val current = _feedState.value
            if (current is FeedUiState.Success) {
                val updatedPosts = current.posts.map {
                    if (it.postId == post.postId) {
                        val isCurrentlyLiked = it.likedByUser
                        it.copy(
                            likedByUser = !isCurrentlyLiked,
                            likeCount = if (isCurrentlyLiked) it.likeCount - 1 else it.likeCount + 1
                        )
                    } else {
                        it
                    }
                }
                _feedState.value = FeedUiState.Success(updatedPosts)
            }
            // for the update in the api data
            try {
                repository.toggleLike(post)
                // if api call is successful
                // do nothing as already updated the _feedstate value with updated posts
            } catch (e: Exception) {
                // if api call fails
                // revert the changes in the dp also
                _feedState.value = current
                refreshFeed()
            }
        }
    }

    fun logoutUser() {
        sessionManager.saveLoginState(false)
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application =
                    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as InstagramApplication)
                FeedViewModel(
                    repository = application.feedRepository,
                    sessionManager = SessionManager(application.applicationContext)
                )
            }
        }
    }


}

sealed interface FeedUiState {
    data object Loading : FeedUiState
    data class Success(val posts: List<Post>) : FeedUiState
    data class Error(val message: String) : FeedUiState
}