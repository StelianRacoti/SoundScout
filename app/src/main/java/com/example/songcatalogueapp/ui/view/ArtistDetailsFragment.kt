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
import com.example.songcatalogueapp.core.usecase.GetArtistDetailsByIdUseCase
import com.example.songcatalogueapp.databinding.FragmentArtistInfoBinding
import com.example.songcatalogueapp.infra.datasources.ArtistsDetailsDataSource
import com.example.songcatalogueapp.infra.repository.ArtistDetailsRepositoryImpl
import com.example.songcatalogueapp.ui.viewmodel.ArtistDetailsViewModel
import com.example.songcatalogueapp.ui.viewmodel.factory.ArtistDetailsViewModelFactory
import com.example.songcatalogueapp.util.Constants
import kotlinx.coroutines.launch

class ArtistDetailsFragment : Fragment() {

    private var _binding: FragmentArtistInfoBinding? = null
    private val binding get() = _binding!!
    private var songId: Int = -1
    private lateinit var artistDetailsViewModel: ArtistDetailsViewModel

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

        _binding = FragmentArtistInfoBinding.inflate(inflater, container, false)
        artistDetailsViewModel.getArtistDetailsById(songId)
        startCoroutines()
        return binding.root
    }

    private fun startCoroutines() {
        lifecycleScope.launch {
            artistDetailsViewModel.artistDetailsState.flowWithLifecycle(
                lifecycle,
                Lifecycle.State.STARTED
            ).collect { artistDetails ->
                if (artistDetails != null) {
                    binding.apply {
                        artistDetailsName.text = artistDetails.artistName
                        artistDetailsBio.text = artistDetails.bio
                        artistDetailsBirthDate.text =
                            artistDetails.birthDate?.toString() ?: getString(R.string.unknown)
                        artistDetailsGenres.text =
                            artistDetails.genres.joinToString(Constants.COMMA_SEPARATOR)
                        artistDetailsNumberOfAlbums.text = artistDetails.numberOfAlbums.toString()
                        artistDetailsNumberOfFollowers.text =
                            artistDetails.numberOfFollowers.toString()
                    }
                } else {
                    // Just show the empty state message
                    binding.artistDetailsEmptyState.visibility = View.VISIBLE
                }
            }
        }
    }

    private fun setUpViewModel() {
        val artistDetailsDataSource = ArtistsDetailsDataSource()
        val artistDetailsRepository = ArtistDetailsRepositoryImpl(artistDetailsDataSource)
        val getArtistDetailsByIdUseCase = GetArtistDetailsByIdUseCase(artistDetailsRepository)
        val factory = ArtistDetailsViewModelFactory(getArtistDetailsByIdUseCase)
        artistDetailsViewModel =
            ViewModelProvider(this, factory).get(ArtistDetailsViewModel::class.java)

    }

    companion object {
        fun newInstance(songId: Int) = ArtistDetailsFragment().apply {
            arguments = Bundle().apply {
                putInt(Constants.ARG_SONG_ID, songId)
            }
        }
    }

}
