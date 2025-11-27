package com.example.songcatalogueapp.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.usecase.GetSongDetailsByIdUseCase
import com.example.songcatalogueapp.databinding.FragmentSongInfoBinding
import com.example.songcatalogueapp.infra.datasources.SongsDetailsDataSource
import com.example.songcatalogueapp.infra.repository.SongDetailsRepositoryImpl
import com.example.songcatalogueapp.ui.viewmodel.SongDetailsViewModel
import com.example.songcatalogueapp.ui.viewmodel.factory.SongDetailsViewModelFactory
import com.example.songcatalogueapp.util.Constants
import kotlinx.coroutines.launch

class SongDetailsFragment : Fragment() {

    private var _binding: FragmentSongInfoBinding? = null
    private val binding get() = _binding!!
    private var songId: Int = -1
    private lateinit var songDetailsViewModel: SongDetailsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setUpViewModel()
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
                        songDetailsNoStreams.text = songDetails.noStreams.toString()
                        songDetailsReleaseDate.text = songDetails.releaseDate.toString()
                    }
                } else {
                    // Just show the empty state message
                    binding.songDetailsEmptyState.visibility = View.VISIBLE
                }
            }
        }
    }

    private fun setUpViewModel() {

        val songDetailsDataSource = SongsDetailsDataSource()
        val songDetailsRepository = SongDetailsRepositoryImpl(songDetailsDataSource)
        val getSongDetailsByIdUseCase = GetSongDetailsByIdUseCase(songDetailsRepository)
        val factory = SongDetailsViewModelFactory(getSongDetailsByIdUseCase)
        songDetailsViewModel =
            ViewModelProvider(this, factory).get(SongDetailsViewModel::class.java)

    }

    companion object {
        fun newInstance(songId: Int) = SongDetailsFragment().apply {
            arguments = Bundle().apply {
                putInt(Constants.ARG_SONG_ID, songId)
            }
        }
    }
}