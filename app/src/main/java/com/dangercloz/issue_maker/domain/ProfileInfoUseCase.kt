package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.User
import com.dangercloz.issue_maker.data.repository.User.UserRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import javax.inject.Inject

class ProfileInfoUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(token: String?): Response<User> =
        withContext(dispatcher) {
            userRepository.me(token)
        }
}