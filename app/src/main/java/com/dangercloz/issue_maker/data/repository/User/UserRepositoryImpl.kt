package com.dangercloz.issue_maker.data.repository.User

import com.dangercloz.issue_maker.data.User
import com.dangercloz.issue_maker.data.source.UserRemoteDataSource
import retrofit2.Response
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userRemoteDataSource: UserRemoteDataSource
) : UserRepository {
    override suspend fun profile(token: String?, nickname: String, imageUrl: Int): Response<User> {
        return userRemoteDataSource.profile(token, nickname, imageUrl)
    }

    override suspend fun me(token: String?): Response<User> {
        return userRemoteDataSource.me(token)
    }
}