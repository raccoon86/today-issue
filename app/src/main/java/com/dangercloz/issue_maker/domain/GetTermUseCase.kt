package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.Term
import com.dangercloz.issue_maker.data.repository.Auth.AuthRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import javax.inject.Inject

class GetTermUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(id: String): Response<Term> = withContext(dispatcher) {
        authRepository.getTerms(id)
    }

}