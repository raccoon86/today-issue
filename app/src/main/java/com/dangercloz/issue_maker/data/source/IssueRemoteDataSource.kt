package com.dangercloz.issue_maker.data.source

import com.dangercloz.issue_maker.data.Issue
import com.dangercloz.issue_maker.data.Issues
import com.dangercloz.issue_maker.data.Participation
import com.dangercloz.issue_maker.data.VoteRequest
import com.dangercloz.issue_maker.data.api.ApiService
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject


interface IssueRemoteDataSource {
    suspend fun issues(token: String?, main: String, orderType: Int): Response<Issues>
    suspend fun issue(
        token: String?,
        issueId: Int,
        orderType: Int,
        endCursor: String?,
        size: Int
    ): Response<Issue>

    suspend fun voteIssue(
        token: String?,
        issueId: Int,
        isAgree: Boolean
    ): Response<ResponseBody>

    suspend fun participatedIssues(
        token: String?
    ): Response<Participation>
}

class IssueRemoteDataSourceImp @Inject constructor(
    private val api: ApiService
) : IssueRemoteDataSource {
    override suspend fun issues(token: String?, main: String, orderType: Int): Response<Issues> {
        return api.issues(token, main, orderType)
    }

    override suspend fun issue(
        token: String?,
        issueId: Int,
        orderType: Int,
        endCursor: String?,
        size: Int
    ): Response<Issue> {
        return api.issue(token, issueId, orderType, endCursor, size)
    }

    override suspend fun voteIssue(
        token: String?,
        issueId: Int,
        isAgree: Boolean
    ): Response<ResponseBody> {
        return api.voteIssue(token, issueId, VoteRequest(isAgree))
    }

    override suspend fun participatedIssues(token: String?): Response<Participation> {
        return api.participatedIssues(token)
    }
}