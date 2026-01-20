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
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.core.model.SongDetailsTab
import com.example.songcatalogueapp.databinding.FragmentDetailsBinding
import com.example.songcatalogueapp.ui.binding.DetailsFragmentAdapter
import com.example.songcatalogueapp.ui.viewmodel.DetailsViewModel
import com.example.songcatalogueapp.util.Constants
import com.google.android.material.tabs.TabLayoutMediator
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DetailsFragment : Fragment() {

    private var songId: Int = -1
    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    private val detailsViewModel: DetailsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            songId = it.getInt(Constants.ARG_SONG_ID) // retrieve the passed id
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1️⃣ Observe the song
        observeSong()

        // 2️⃣ Load the song from the use case
        detailsViewModel.loadSong(songId)

        // 3️⃣ Setup the tabs
        initViewPager()

        setOnClickListeners()
    }

    private fun setOnClickListeners() {
        binding.pageHeader.backArrow.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun initViewPager() {
        val adapter = DetailsFragmentAdapter(this, songId)
        binding.detailsViewPager.adapter = adapter

        TabLayoutMediator(
            binding.detailsTabLayout,
            binding.detailsViewPager
        ) { tab, position ->
            when (position) {
                SongDetailsTab.SongInfo.ordinal -> tab.text = getString(R.string.tab_song_details)
                SongDetailsTab.ArtistInfo.ordinal -> tab.text = getString(R.string.tab_video_lyrics)
            }
        }.attach()
    }

    private fun observeSong() {
        viewLifecycleOwner.lifecycleScope.launch {
            detailsViewModel.song
                .flowWithLifecycle(viewLifecycleOwner.lifecycle, Lifecycle.State.STARTED)
                .collect { song ->
                    song?.let {
                        binding.pageHeader.pageTitle.text = it.title
                    }
                }
        }
    }
}
