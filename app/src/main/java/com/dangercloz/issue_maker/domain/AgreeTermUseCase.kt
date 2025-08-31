package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.Platform
import com.dangercloz.issue_maker.data.repository.Auth.AuthRepository
import com.dangercloz.issue_maker.data.source.LocalPrefDataSource
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

class AgreeTermUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val authRepository: AuthRepository,
    private val prefDataSource: LocalPrefDataSource
) {

    suspend operator fun invoke(termId: String): Response<ResponseBody> = withContext(dispatcher) {
        val platformId = Firebase.auth.uid ?: ""
        val platform = prefDataSource.authPlatform ?: Platform.Google

        authRepository.agreeTerm(platformId, platform, termId)
    }

}