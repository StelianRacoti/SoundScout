package presentation.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.databinding.FragmentDetailsBinding
import com.google.android.material.tabs.TabLayoutMediator
import domain.model.SongDetailsTab
import presentation.binding.DetailsFragmentAdapter
import util.Constants

class DetailsFragment : Fragment() {

    private var songId: Int = -1
    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            songId = it.getInt(Constants.ARG_SONG_ID) // to retrieve the passed id
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentDetailsBinding.inflate(inflater, container, false)
        initViewPager()
        return binding.root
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
                SongDetailsTab.ArtistInfo.ordinal -> tab.text =
                    getString(R.string.tab_artist_details)
            }
        }.attach()
    }
}