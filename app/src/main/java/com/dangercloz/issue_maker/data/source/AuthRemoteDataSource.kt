package com.dangercloz.issue_maker.data.source

import com.dangercloz.issue_maker.data.*
import com.dangercloz.issue_maker.data.api.ApiService
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

interface AuthRemoteDataSource {
    suspend fun signIn(platformId: String, platform: Platform): Response<Auth>

    suspend fun signUp(platformId: String, platform: Platform): Response<Auth>

    suspend fun unregister(token: String?): Response<ResponseBody>

    suspend fun getTerm(id: String): Response<Term>

    suspend fun agreeTerm(
        termsId: String,
        platformId: String,
        platform: Platform
    ): Response<ResponseBody>
}

class AuthRemoteDataSourceImp @Inject constructor(
    private val api: ApiService
) : AuthRemoteDataSource {

    override suspend fun signIn(platformId: String, platform: Platform): Response<Auth> {
        return api.signIn(SignInRequest(platformId, platform.id))
    }

    override suspend fun signUp(platformId: String, platform: Platform): Response<Auth> {
        return api.signup(SignInRequest(platformId, platform.id))
    }

    override suspend fun unregister(
        token: String?
    ): Response<ResponseBody> {
        return api.unregister(token)
    }

    override suspend fun getTerm(id: String): Response<Term> {
        return api.getTerm(id)
    }

    override suspend fun agreeTerm(
        termsId: String,
        platformId: String,
        platform: Platform
    ): Response<ResponseBody> {
        return api.agreeTerm(AgreeTermRequest(termsId, platformId, platform.id))
    }
}