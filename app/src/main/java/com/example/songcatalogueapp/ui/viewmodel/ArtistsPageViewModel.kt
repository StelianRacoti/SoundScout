package com.example.songcatalogueapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.songcatalogueapp.core.usecase.FilterArtistsByNameUseCase
import com.example.songcatalogueapp.core.usecase.GetAllArtistsUseCase
import com.example.songcatalogueapp.core.usecase.GetSelectedArtistsUseCase
import com.example.songcatalogueapp.core.usecase.SaveSelectedArtistsUseCase
import com.example.songcatalogueapp.ui.ArtistsPageState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArtistsPageViewModel @Inject constructor(
    private val getAllArtistsUseCase: GetAllArtistsUseCase,
    private val filterArtistsByNameUseCase: FilterArtistsByNameUseCase,
    private val getSelectedArtistsUseCase: GetSelectedArtistsUseCase,
    private val saveSelectedArtistsUseCase: SaveSelectedArtistsUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(ArtistsPageState(isLoading = true))
    val state: StateFlow<ArtistsPageState> = _state

    init {
        loadArtists()
    }

    private fun loadArtists() {

        viewModelScope.launch {
            val allArtists = getAllArtistsUseCase().first()
            val selectedArtists = getSelectedArtistsUseCase().first()

            _state.update {
                it.copy(
                    artistsList = allArtists,
                    searchResult = allArtists,
                    selectedArtists = selectedArtists,
                    isLoading = false
                )
            }
        }
    }

    fun onArtistsSearchQueryChange(query: String) {

        _state.update { it.copy(searchQuery = query) }

        viewModelScope.launch {
            val filteredArtists = if (query.isBlank()) {
                _state.value.artistsList // show all artists if query is empty
            } else {
                filterArtistsByNameUseCase(query).first()
            }

            _state.update {
                it.copy(searchResult = filteredArtists)
            }
        }
    }

    fun toggleArtistSelection(artistId: Int) {

        val currentlySelectedArtists = _state.value.selectedArtists.toMutableList()
        if (artistId in currentlySelectedArtists) {
            currentlySelectedArtists.remove(artistId)
        } else {
            currentlySelectedArtists.add(artistId)
        }

        _state.update { it.copy(selectedArtists = currentlySelectedArtists) }

        viewModelScope.launch {
            saveSelectedArtistsUseCase(currentlySelectedArtists)
        }
    }


}