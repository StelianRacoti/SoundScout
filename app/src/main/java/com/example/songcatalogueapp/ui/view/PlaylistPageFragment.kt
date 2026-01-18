package com.example.songcatalogueapp.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.ui.PlaylistsPageScreen
import com.example.songcatalogueapp.ui.viewmodel.PlaylistsViewModel
import com.example.songcatalogueapp.ui.viewmodel.SongListViewModel
import com.example.songcatalogueapp.util.Constants
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PlaylistPageFragment: Fragment() {

    private val playlistsViewModel: PlaylistsViewModel by viewModels()
    private val songListViewModel: SongListViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                PlaylistsPageScreen(
                    playlistsViewModel = playlistsViewModel,
                    onSongClick = { songId -> navigateToDetails(songId) }
                )
            }
        }
    }

    private fun navigateToDetails(songId: Int) {
        val bundle = Bundle().apply { putInt(Constants.ARG_SONG_ID, songId) }
        findNavController().navigate(
            R.id.action_playlistsFragment_to_songDetailsFragment,
            bundle
        )
    }
}