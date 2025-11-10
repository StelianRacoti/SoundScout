package domain.repository

import com.example.myfirstproject.project.Song
import domain.model.Genre

interface SongRepository {
    val songs: List<Song>
}



