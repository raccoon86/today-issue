package com.dangercloz.issue_maker.data.source

import com.dangercloz.issue_maker.data.ProfileRequest
import com.dangercloz.issue_maker.data.User
import com.dangercloz.issue_maker.data.api.ApiService
import retrofit2.Response
import javax.inject.Inject


interface UserRemoteDataSource {
    suspend fun profile(token: String?, nickname: String, imageUrl: Int): Response<User>
    suspend fun me(token: String?): Response<User>
}

class UserRemoteDataSourceImp @Inject constructor(
    private val api: ApiService
) : UserRemoteDataSource {
    override suspend fun profile(token: String?, nickname: String, imageUrl: Int): Response<User> {
        return api.profile(token, ProfileRequest(nickname, imageUrl))
    }

    override suspend fun me(token: String?): Response<User> {
        return api.me(token)
    }
}