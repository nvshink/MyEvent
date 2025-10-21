package com.example.data.generic.di

import com.example.data.conference.repository.ConferenceRepositoryImpl
import com.example.domain.conference.repository.ConferenceRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoriesModule {

    @Binds
    @Singleton
    abstract fun bindConferenceRepository(characterRepositoryImpl: ConferenceRepositoryImpl): ConferenceRepository

}