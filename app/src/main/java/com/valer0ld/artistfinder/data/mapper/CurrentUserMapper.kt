package com.valer0ld.artistfinder.data.mapper

import com.valer0ld.artistfinder.data.local.db.current_user.CurrentUserEntity
import com.valer0ld.artistfinder.data.storage.AvatarLocalStorage
import com.valer0ld.artistfinder.domain.model.CurrentUser

fun CurrentUser.toEntity() = CurrentUserEntity(
    id = id,
    userName = userName,
    email = email,
    avatarUrl = avatarUrl,
    avatarLocalFileName = avatarLocalFileName,
    gameStarts = gameStarts,
    gameEnds = gameEnds,
    totalTime = totalTime,
    totalSteps = totalSteps,
    dailyGameStarts = dailyGameStarts,
    dailyGameEnds = dailyGameEnds,
    dailyTime = dailyTime,
    dailySteps = dailySteps,
    currentRating = currentRating,
    bestRating = bestRating
)

fun CurrentUserEntity.toDomain(avatarLocalStorage: AvatarLocalStorage) = CurrentUser(
    id = id,
    userName = userName,
    email = email,
    avatarUrl = avatarUrl,
    avatarLocalFileName = avatarLocalFileName
        ?.let(avatarLocalStorage::getAvatarFile)
        ?.absolutePath,
    gameStarts = gameStarts,
    gameEnds = gameEnds,
    totalTime = totalTime,
    totalSteps = totalSteps,
    dailyGameStarts = dailyGameStarts,
    dailyGameEnds = dailyGameEnds,
    dailyTime = dailyTime,
    dailySteps = dailySteps,
    currentRating = currentRating,
    bestRating = bestRating
)