package ui.binding

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import core.model.SongDetailsTab
import ui.view.ArtistDetailsFragment
import ui.view.SongDetailsFragment

class DetailsFragmentAdapter(
    fragment: Fragment,
    private val songId: Int
) : FragmentStateAdapter(fragment) {

    private val context = fragment.requireContext()

    override fun createFragment(position: Int): Fragment = when (position) {
        SongDetailsTab.SongInfo.ordinal -> SongDetailsFragment.Companion.newInstance(songId)
        SongDetailsTab.ArtistInfo.ordinal -> ArtistDetailsFragment.Companion.newInstance(songId)
        else -> throw IllegalStateException(
            "Unexpected position"
        )

    }

    override fun getItemCount(): Int = SongDetailsTab.entries.size
}