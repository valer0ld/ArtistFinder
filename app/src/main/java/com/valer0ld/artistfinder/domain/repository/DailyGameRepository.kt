package com.valer0ld.artistfinder.domain.repository

import com.valer0ld.artistfinder.domain.model.Artist

interface DailyGameRepository {
    suspend fun getArtists(): Pair<Artist, Artist>
}