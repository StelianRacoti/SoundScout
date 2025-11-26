package core.repository

import com.example.myfirstproject.project.Song
import kotlinx.coroutines.flow.Flow

interface SongRepository {
    val songs: Flow<List<Song>>
}



