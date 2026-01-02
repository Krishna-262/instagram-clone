package com.example.instagramclone.ui.reels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.instagramclone.InstagramApplication
import com.example.instagramclone.data.model.Reel
import com.example.instagramclone.data.repository.ReelRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ReelsViewModel(private val repository: ReelRepository) : ViewModel() {

    val reels: StateFlow<List<Reel>> = repository.reels
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            try {
                repository.refreshReel()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun toggleLike(reel: Reel) {
        viewModelScope.launch {
            try {
                repository.toggleLike(reel)
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app =
                    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as InstagramApplication)
                ReelsViewModel(app.reelRepository)
            }
        }
    }
}