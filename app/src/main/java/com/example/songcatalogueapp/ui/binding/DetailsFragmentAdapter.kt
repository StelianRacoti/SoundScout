package com.example.songcatalogueapp.ui.binding

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.songcatalogueapp.core.model.SongDetailsTab
import com.example.songcatalogueapp.ui.view.ArtistDetailsFragment
import com.example.songcatalogueapp.ui.view.SongDetailsFragment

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