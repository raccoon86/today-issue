package com.dangercloz.issue_maker.data.repository.Issue

import com.dangercloz.issue_maker.data.Issue
import com.dangercloz.issue_maker.data.Issues
import com.dangercloz.issue_maker.data.Participation
import com.dangercloz.issue_maker.data.source.IssueRemoteDataSource
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

class IssueRepositoryImpl @Inject constructor(
    private val issueRemoteDataSource: IssueRemoteDataSource
) : IssueRepository {
    override suspend fun issues(token: String?, main: String, orderType: Int): Response<Issues> {
        return issueRemoteDataSource.issues(token, main, orderType)
    }

    override suspend fun issue(
        token: String?,
        issueId: Int,
        orderType: Int,
        endCursor: String?,
        size: Int
    ): Response<Issue> {
        return issueRemoteDataSource.issue(token, issueId, orderType, endCursor, size)
    }

    override suspend fun voteIssue(
        token: String?,
        issueId: Int,
        isAgree: Boolean
    ): Response<ResponseBody> {
        return issueRemoteDataSource.voteIssue(token, issueId, isAgree)
    }

    override suspend fun participatedIssues(token: String?): Response<Participation> {
        return issueRemoteDataSource.participatedIssues(token)
    }
}