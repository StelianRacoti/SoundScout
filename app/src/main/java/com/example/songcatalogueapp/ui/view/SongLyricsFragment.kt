package com.example.songcatalogueapp.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.example.songcatalogueapp.databinding.FragmentSongLyricsBinding
import com.example.songcatalogueapp.ui.viewmodel.SongDetailsViewModel
import com.example.songcatalogueapp.util.Constants
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SongLyricsFragment : Fragment() {

    private var _binding: FragmentSongLyricsBinding? = null
    private val binding get() = _binding!!
    private var songId: Int = -1
    private val songDetailsViewModel: SongDetailsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            songId = it.getInt(Constants.ARG_SONG_ID)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentSongLyricsBinding.inflate(inflater, container, false)
        songDetailsViewModel.getSongDetailsById(songId)
        startCoroutines()
        return binding.root
    }

    private fun startCoroutines() {

        lifecycleScope.launch {
            songDetailsViewModel.songDetailsState.flowWithLifecycle(
                lifecycle,
                Lifecycle.State.STARTED
            ).collect { songDetails ->
                if (songDetails != null) {
                    // Load YouTube video
                    lifecycle.addObserver(binding.youtubePlayerView)
                    binding.youtubePlayerView.addYouTubePlayerListener(object :
                        AbstractYouTubePlayerListener() {
                        override fun onReady(youTubePlayer: YouTubePlayer) {
                            // Use the videoID from songDetails
                            songDetails.videoID?.let { videoId ->
                                youTubePlayer.cueVideo(videoId, 0f) // cueVideo prevents autoplay
                            }
                        }
                    })

                    // Display lyrics
                    binding.songLyricsText.text = songDetails.lyrics ?: "No lyrics available"

                } else {
                    // Show empty state
                    binding.songLyricsEmptyState.visibility = View.VISIBLE
                }
            }
        }
    }

    companion object {
        fun newInstance(songId: Int) = SongLyricsFragment().apply {
            arguments = Bundle().apply {
                putInt(Constants.ARG_SONG_ID, songId)
            }
        }
    }
}
