package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.Issues
import com.dangercloz.issue_maker.data.repository.Issue.IssueRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import javax.inject.Inject

class IssuesUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val issueRepository: IssueRepository
) {
    suspend operator fun invoke(token: String?, main: String, orderType: Int): Response<Issues> =
        withContext(dispatcher) {
            issueRepository.issues(token, main, orderType)
        }
}