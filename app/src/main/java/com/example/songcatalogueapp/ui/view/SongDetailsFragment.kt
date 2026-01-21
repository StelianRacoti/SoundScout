package com.example.songcatalogueapp.ui.view

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.databinding.FragmentSongInfoBinding
import com.example.songcatalogueapp.ui.viewmodel.SongDetailsViewModel
import com.example.songcatalogueapp.util.Constants
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@AndroidEntryPoint
class SongDetailsFragment : Fragment() {

    private var _binding: FragmentSongInfoBinding? = null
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
    ): View? {

        _binding = FragmentSongInfoBinding.inflate(inflater, container, false)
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
                    binding.apply {
                        songDetailsArtistName.text = songDetails.artistName
                        songDetailsDuration.text =
                            getString(
                                R.string.song_duration,
                                songDetails.duration / 60,
                                songDetails.duration % 60
                            )
                        songDetailsBpm.text = getString(R.string.song_bpm, songDetails.bpm)
                        songDetailsFeaturedArtists.text =
                            if (songDetails.featuredArtists.isEmpty()) getString(R.string.none)
                            else songDetails.featuredArtists.joinToString(Constants.COMMA_SEPARATOR)
                        songDetailsMusicVideo.text =
                            if (songDetails.musicVideo) getString(R.string.yes) else getString(R.string.no)
                        songDetailsNoStreams.text = formatStreams(songDetails.noStreams)
                        songDetailsReleaseDate.text = formatReleaseDate(songDetails.releaseDate)
                    }
                } else {
                    // Just show the empty state message
                    binding.songDetailsEmptyState.visibility = View.VISIBLE
                }
            }
        }
    }

    @SuppressLint("DefaultLocale")
    private fun formatStreams(count: Int): String {

        val absCount = kotlin.math.abs(count.toLong())
        return when {
            absCount >= 1_000_000_000 -> String.format("%.1fB", count / 1_000_000_000.0)
            absCount >= 1_000_000 -> String.format("%.1fM", count / 1_000_000.0)
            absCount >= 1_000 -> String.format("%.1fK", count / 1_000.0)
            else -> count.toString()
        }
    }

    fun formatReleaseDate(date: LocalDate): String {

        val formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy")
        return date.format(formatter)
    }

    companion object {
        fun newInstance(songId: Int) = SongDetailsFragment().apply {
            arguments = Bundle().apply {
                putInt(Constants.ARG_SONG_ID, songId)
            }
        }
    }
}
