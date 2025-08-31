package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.repository.Issue.IssueRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

class VoteIssueUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val issueRepository: IssueRepository
) {
    suspend operator fun invoke(
        token: String?,
        issueId: Int,
        isAgree: Boolean
    ): Response<ResponseBody> =
        withContext(dispatcher) {
            issueRepository.voteIssue(token, issueId, isAgree)
        }
}