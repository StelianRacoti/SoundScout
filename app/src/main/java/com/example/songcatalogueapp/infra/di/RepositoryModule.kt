package com.example.songcatalogueapp.infra.di

import com.example.myfirstproject.project.SongRepositoryImpl
import com.example.songcatalogueapp.core.repository.ArtistDetailsRepository
import com.example.songcatalogueapp.core.repository.PlaylistRepository
import com.example.songcatalogueapp.core.repository.SongDetailsRepository
import com.example.songcatalogueapp.core.repository.SongRepository
import com.example.songcatalogueapp.core.repository.UserRepository
import com.example.songcatalogueapp.infra.repository.ArtistDetailsRepositoryImpl
import com.example.songcatalogueapp.infra.repository.PlaylistRepositoryImpl
import com.example.songcatalogueapp.infra.repository.SongDetailsRepositoryImpl
import com.example.songcatalogueapp.infra.repository.UserRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindUserRepository(userRepositoryImpl: UserRepositoryImpl): UserRepository

    @Singleton
    @Binds
    abstract fun bindSongRepository(songRepositoryImpl: SongRepositoryImpl): SongRepository

    @Singleton
    @Binds
    abstract fun bindSongDetailsRepository(songDetailsRepositoryImpl: SongDetailsRepositoryImpl): SongDetailsRepository

    @Singleton
    @Binds
    abstract fun bindArtistDetailsRepository(artistDetailsRepositoryImpl: ArtistDetailsRepositoryImpl): ArtistDetailsRepository

    @Singleton
    @Binds
    abstract fun bindPlaylistRepository(playlistRepositoryImpl: PlaylistRepositoryImpl) : PlaylistRepository
}
