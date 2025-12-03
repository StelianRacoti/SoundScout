package com.example.songcatalogueapp.ui.binding

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myfirstproject.project.Song
import com.example.songcatalogueapp.databinding.ItemViewBinding
import com.example.songcatalogueapp.util.Constants

typealias OnSongClick = (Int) -> Unit

class SongAdapter(
    private val onSongClick: OnSongClick
) : ListAdapter<Song, SongAdapter.SongViewHolder>(SongDiffCallBack()) {

    inner class SongViewHolder(val binding: ItemViewBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(songItem: Song) {
            binding.apply {
                songTitle.text = songItem.title
                songArtist.text = songItem.artist
                songGenres.text =
                    songItem.genres.joinToString(Constants.COMMA_SEPARATOR) { it.name }
            }

            binding.root.setOnClickListener {
                onSongClick(songItem.id)
            }
        }

    }

    private class SongDiffCallBack : DiffUtil.ItemCallback<Song>() {
        override fun areItemsTheSame(oldItem: Song, newItem: Song): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Song, newItem: Song): Boolean {
            return oldItem == newItem
        }

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SongViewHolder {
        val binding = ItemViewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SongViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SongViewHolder, position: Int) {
        val userItem = getItem(position)
        holder.bind(userItem)
    }

}