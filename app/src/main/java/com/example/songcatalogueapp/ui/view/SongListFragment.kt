package com.example.songcatalogueapp.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.databinding.FragmentSongListBinding
import com.example.songcatalogueapp.ui.binding.SongAdapter
import com.example.songcatalogueapp.ui.viewmodel.SongListViewModel
import com.example.songcatalogueapp.util.Constants
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SongListFragment : Fragment() {

    private var _binding: FragmentSongListBinding? = null
    private val binding get() = _binding!!
    private val songListViewModel: SongListViewModel by viewModels()
    private lateinit var songAdapter: SongAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentSongListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)

        songAdapter = SongAdapter { songId ->
            val bundle = Bundle().apply { putInt(Constants.ARG_SONG_ID, songId) }
            findNavController().navigate(
                R.id.action_songListFragment_to_detailsFragment,
                bundle
            )
        }

        startCoroutines()
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = songAdapter
        }
    }


    override fun onDestroyView() {

        super.onDestroyView()
        _binding = null
    }

    private fun startCoroutines() {

        lifecycleScope.launch {
            songListViewModel.allSongsState.flowWithLifecycle(
                lifecycle,
                Lifecycle.State.STARTED
            ).collect { songList ->
                songAdapter.submitList(songList)
            }
        }

        lifecycleScope.launch {
            songListViewModel.isLoadingState.flowWithLifecycle(
                lifecycle,
                Lifecycle.State.STARTED
            ).collect { isLoading ->
                binding.circularProgressBar.isVisible = isLoading
            }
        }
    }

}

