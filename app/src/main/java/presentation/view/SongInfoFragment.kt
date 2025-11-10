package presentation.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.databinding.FragmentSongInfoBinding
import domain.model.getSongDetails
import util.Constants

class SongInfoFragment : Fragment() {

    private var _binding: FragmentSongInfoBinding? = null
    private val binding get() = _binding!!
    private var songId: Int = -1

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

        val songDetails = getSongDetails().find { it.id == songId }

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

        return binding.root
    }

    companion object {

        fun newInstance(songId: Int) = SongInfoFragment().apply {
            arguments = Bundle().apply {
                putInt(Constants.ARG_SONG_ID, songId)
            }
        }
    }
}