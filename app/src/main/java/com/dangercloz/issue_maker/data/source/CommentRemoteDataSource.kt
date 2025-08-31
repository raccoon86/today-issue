package com.dangercloz.issue_maker.data.source

import com.dangercloz.issue_maker.data.BlameCommentRequest
import com.dangercloz.issue_maker.data.CommentRequest
import com.dangercloz.issue_maker.data.LikeRequest
import com.dangercloz.issue_maker.data.UpdateRequest
import com.dangercloz.issue_maker.data.api.ApiService
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

interface CommentRemoteDataSource {
    suspend fun storeComment(
        token: String?,
        issueId: Int,
        mentionId: String,
        text: String
    ): Response<ResponseBody>

    suspend fun updateComment(
        token: String?, commentId: Int, text: String
    ): Response<ResponseBody>

    suspend fun deleteComment(
        token: String?, commentId: Int
    ): Response<ResponseBody>

    suspend fun likeComment(
        token: String?, commentId: Int
    ): Response<ResponseBody>

    suspend fun unlikeComment(
        token: String?, commentId: Int
    ): Response<ResponseBody>

    suspend fun blameComment(
        token: String?,
        targetId: Int,
        issueId: Int,
        targetUserId: String,
        text: String
    ): Response<ResponseBody>
}

class CommentRemoteDataSourceImp @Inject constructor(
    private val api: ApiService
) : CommentRemoteDataSource {
    override suspend fun storeComment(
        token: String?,
        issueId: Int,
        mentionId: String,
        text: String
    ): Response<ResponseBody> {
        return api.storeComment(token, CommentRequest(issueId, mentionId, text))
    }

    override suspend fun updateComment(
        token: String?,
        commentId: Int,
        text: String
    ): Response<ResponseBody> {
        return api.updateComment(token, commentId, UpdateRequest(text))
    }

    override suspend fun deleteComment(token: String?, commentId: Int): Response<ResponseBody> {
        return api.deleteComment(token, commentId)
    }

    override suspend fun likeComment(token: String?, commentId: Int): Response<ResponseBody> {
        return api.likeComment(token, LikeRequest(commentId))
    }

    override suspend fun unlikeComment(token: String?, commentId: Int): Response<ResponseBody> {
        return api.unlikeComment(token, LikeRequest(commentId))
    }

    override suspend fun blameComment(
        token: String?,
        targetId: Int,
        issueId: Int,
        targetUserId: String,
        text: String
    ): Response<ResponseBody> {
        return api.blameComment(token, BlameCommentRequest(targetId, issueId, targetUserId, text))
    }
}