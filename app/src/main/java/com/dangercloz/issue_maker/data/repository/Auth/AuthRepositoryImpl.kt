package com.dangercloz.issue_maker.data.repository.Auth

import com.dangercloz.issue_maker.data.Auth
import com.dangercloz.issue_maker.data.Platform
import com.dangercloz.issue_maker.data.Term
import com.dangercloz.issue_maker.data.source.AuthRemoteDataSource
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource
) : AuthRepository {

    override suspend fun signIn(platformId: String, platform: Platform): Response<Auth> {
        return authRemoteDataSource.signIn(platformId, platform)
    }

    override suspend fun signUp(platformId: String, platform: Platform): Response<Auth> {
        return authRemoteDataSource.signUp(platformId, platform)
    }

    override suspend fun unregister(
        token: String?
    ): Response<ResponseBody> {
        return authRemoteDataSource.unregister(token)
    }

    override suspend fun getTerms(id: String): Response<Term> {
        return authRemoteDataSource.getTerm(id)
    }

    override suspend fun agreeTerm(
        platformId: String,
        platform: Platform,
        termId: String
    ): Response<ResponseBody> {
        return authRemoteDataSource.agreeTerm(termId, platformId, platform)
    }
}