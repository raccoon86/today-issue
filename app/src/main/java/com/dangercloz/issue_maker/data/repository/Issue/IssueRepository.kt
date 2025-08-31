package com.dangercloz.issue_maker.data.repository.Issue

import com.dangercloz.issue_maker.data.Issue
import com.dangercloz.issue_maker.data.Issues
import com.dangercloz.issue_maker.data.Participation
import okhttp3.ResponseBody
import retrofit2.Response

interface IssueRepository {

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
        token: String?,
    ): Response<Participation>
}