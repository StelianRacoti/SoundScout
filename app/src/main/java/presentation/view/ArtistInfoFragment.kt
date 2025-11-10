package presentation.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.databinding.FragmentArtistInfoBinding
import domain.model.getArtistDetails
import util.Constants

class ArtistInfoFragment : Fragment() {

    private var _binding: FragmentArtistInfoBinding? = null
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

        _binding = FragmentArtistInfoBinding.inflate(inflater, container, false)
        val artistDetails = getArtistDetails().find { it.id == songId }

        if (artistDetails != null) {
            binding.apply {
                artistDetailsName.text = artistDetails.artistName
                artistDetailsBio.text = artistDetails.bio
                artistDetailsBirthDate.text =
                    artistDetails.birthDate?.toString() ?: getString(R.string.unknown)
                artistDetailsGenres.text =
                    artistDetails.genres.joinToString(Constants.COMMA_SEPARATOR)
                artistDetailsNumberOfAlbums.text = artistDetails.numberOfAlbums.toString()
                artistDetailsNumberOfFollowers.text = artistDetails.numberOfFollowers.toString()
            }
        } else {
            // Just show the empty state message
            binding.artistDetailsEmptyState.visibility = View.VISIBLE
        }

        return binding.root
    }

    companion object {
        fun newInstance(songId: Int) = ArtistInfoFragment().apply {
            arguments = Bundle().apply {
                putInt(Constants.ARG_SONG_ID, songId)
            }
        }
    }

}
