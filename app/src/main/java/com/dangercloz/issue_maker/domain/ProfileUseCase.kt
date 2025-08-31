package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.User
import com.dangercloz.issue_maker.data.repository.User.UserRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import javax.inject.Inject

class ProfileUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val userRepository: UserRepository,
) {

    // TODO 닉네임 또는 이미지가 null일때 기본 값 처리 -> 닉네임 랜덤 이름 지어주기
    suspend operator fun invoke(token: String?, nickname: String, imageUrl: Int): Response<User> =
        withContext(dispatcher) {
            userRepository.profile(token, nickname, imageUrl)
        }
}