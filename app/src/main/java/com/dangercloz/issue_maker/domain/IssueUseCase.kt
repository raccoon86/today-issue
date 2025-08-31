package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.Issue
import com.dangercloz.issue_maker.data.repository.Issue.IssueRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import javax.inject.Inject

class IssueUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val issueRepository: IssueRepository
) {
    suspend operator fun invoke(
        token: String?,
        issueId: Int,
        orderType: Int,
        endCursor: String,
        size: Int
    ): Response<Issue> =
        withContext(dispatcher) {
            issueRepository.issue(token, issueId, orderType, endCursor, size)
        }
}