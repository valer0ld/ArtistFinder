package com.valer0ld.artistfinder.data.repository

import com.valer0ld.artistfinder.domain.model.Artist
import com.valer0ld.artistfinder.domain.model.TempArtist
import com.valer0ld.artistfinder.domain.repository.DailyGameRepository
import javax.inject.Inject

class DailyGameRepositoryImpl @Inject constructor(

): DailyGameRepository {

    override suspend fun getArtists(): Pair<Artist, Artist> {
        return TempArtist.list[0] to TempArtist.list[1]
    }

}