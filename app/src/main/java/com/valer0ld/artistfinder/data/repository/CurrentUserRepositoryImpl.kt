package com.valer0ld.artistfinder.data.repository

import com.valer0ld.artistfinder.data.local.datastore.AuthDataStore
import com.valer0ld.artistfinder.data.local.db.current_user.CurrentUserDao
import com.valer0ld.artistfinder.data.mapper.toDomain
import com.valer0ld.artistfinder.data.mapper.toEntity
import com.valer0ld.artistfinder.data.storage.AvatarLocalStorage
import com.valer0ld.artistfinder.domain.model.CurrentUser
import com.valer0ld.artistfinder.domain.repository.CurrentUserRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CurrentUserRepositoryImpl @Inject constructor(
    private val currentUserDao: CurrentUserDao,
    private val authDataStore: AuthDataStore,
    private val avatarLocalStorage: AvatarLocalStorage
) : CurrentUserRepository {

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun observeUser(): Flow<CurrentUser?>{
        return authDataStore.userID.flatMapLatest{ id ->
            if (id == null) flowOf(null)
            else currentUserDao.observeUser(id).map { it?.toDomain(avatarLocalStorage) }
        }
    }

    override suspend fun getUser(): CurrentUser?{
        val id = authDataStore.getUserID() ?: return null
        return currentUserDao.getUser(id)?.toDomain(avatarLocalStorage)
    }

    override suspend fun refreshUser(){
        val id = authDataStore.getUserID() ?: return
        // обновляем из апи
    }

    override suspend fun clearUser(){
        currentUserDao.clear()
    }

    override suspend fun upsertUser(user: CurrentUser){
        currentUserDao.upsert(user.toEntity())
    }

    override suspend fun updateProfileInfo(
        userName: String,
        email: String
    ) {
        val id = authDataStore.getUserID() ?: return
        currentUserDao.updateProfileInfo(id, userName, email)
    }

    override suspend fun updateAvatar(uri: String) {
        val id = authDataStore.getUserID() ?: return
        val user = currentUserDao.getUser(id) ?: return


        val oldFileName = user.avatarLocalFileName

        val newFileName = avatarLocalStorage.saveAvatar(
            uriString = uri,
            userId = user.id
        )

        try {
            currentUserDao.updateLocalAvatar(
                userId = user.id,
                fileName = newFileName
            )

            oldFileName?.let {
                avatarLocalStorage.deleteAvatar(it)
            }

        } catch (e: Exception) {
            avatarLocalStorage.deleteAvatar(newFileName)
            throw e
        }
    }

    override suspend fun startGame(isDaily: Boolean) {
        val id = authDataStore.getUserID() ?: return
        if (isDaily) currentUserDao.startDailyGame(id)
        else currentUserDao.startGame(id)
    }

    override suspend fun addGameStats(isDaily: Boolean, duration: Long, steps: Int, win: Boolean) {
        val id = authDataStore.getUserID() ?: return
        if (isDaily) currentUserDao.addDailyGameStats(id, duration, steps, if (win) 1 else 0)
        else currentUserDao.addGameStats(id, duration, steps, if (win) 1 else 0)
    }

    override suspend fun updateCurrentRating(rating: Int) {
        val id = authDataStore.getUserID() ?: return
        currentUserDao.updateCurrentRating(id, rating)

        val currentUserBestRating = currentUserDao.getUser(id)?.bestRating
        if (currentUserBestRating != null && currentUserBestRating != 0 && currentUserBestRating > rating){
            currentUserDao.updateBestRating(id, rating)
        }
    }

}