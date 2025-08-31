package com.dangercloz.issue_maker.data.repository.Auth

import com.dangercloz.issue_maker.data.Auth
import com.dangercloz.issue_maker.data.Platform
import com.dangercloz.issue_maker.data.Term
import okhttp3.ResponseBody
import retrofit2.Response

interface AuthRepository {
    suspend fun signIn(platformId: String, platform: Platform): Response<Auth>

    suspend fun signUp(platformId: String, platform: Platform): Response<Auth>

    suspend fun unregister(token: String?): Response<ResponseBody>

    suspend fun getTerms(id: String): Response<Term>

    suspend fun agreeTerm(
        platformId: String,
        platform: Platform,
        termsId: String
    ): Response<ResponseBody>
}