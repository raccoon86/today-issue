package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.Auth
import com.dangercloz.issue_maker.data.Platform
import com.dangercloz.issue_maker.data.repository.Auth.AuthRepository
import com.dangercloz.issue_maker.data.source.LocalPrefDataSource
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import javax.inject.Inject

class SignInUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val authRepository: AuthRepository,
    private val prefDataSource: LocalPrefDataSource
) {

    suspend operator fun invoke(platformId: String, platform: Platform?): Response<Auth> =
        withContext(dispatcher) {
            authRepository.signIn(
                platformId,
                platform ?: prefDataSource.authPlatform ?: Platform.Google
            )
        }

}