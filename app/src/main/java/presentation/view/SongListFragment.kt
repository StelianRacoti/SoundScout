package presentation.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myfirstproject.project.SongRepoImplementation
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.databinding.FragmentSongListBinding
import presentation.binding.SongAdapter
import util.Constants

class SongListFragment : Fragment() {

    private var _binding: FragmentSongListBinding? = null
    private val binding get() = _binding!!

    private val songRepository = SongRepoImplementation()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentSongListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)

        val songAdapter = SongAdapter { songId ->
            val bundle = Bundle().apply { putInt(Constants.ARG_SONG_ID, songId) }
            findNavController().navigate(
                R.id.action_songListFragment_to_detailsFragment,
                bundle
            )
        }

        songAdapter.submitList(songRepository.songs)
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = songAdapter
        }
    }

    override fun onDestroyView() {

        super.onDestroyView()
        _binding = null
    }
}

