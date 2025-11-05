package presentation.binding

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.songcatalogueapp.R
import domain.model.SongDetailsTab
import presentation.view.ArtistInfoFragment
import presentation.view.SongInfoFragment
import java.lang.IllegalStateException

class DetailsFragmentAdapter(
    fragment: Fragment,
    private val songId: Int
) : FragmentStateAdapter(fragment) {

    private val context = fragment.requireContext()

    override fun createFragment(position: Int): Fragment = when (position) {
        SongDetailsTab.SongInfo.ordinal -> SongInfoFragment.Companion.newInstance(songId)
        SongDetailsTab.ArtistInfo.ordinal -> ArtistInfoFragment.Companion.newInstance(songId)
        else -> throw IllegalStateException(
            "Unexpected position"
        )

    }

    override fun getItemCount(): Int = SongDetailsTab.entries.size
}