package com.dangercloz.issue_maker.data.repository.Comment

import com.dangercloz.issue_maker.data.source.CommentRemoteDataSource
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

class CommentRepositoryImpl @Inject constructor(
    private val commentRemoteDataSource: CommentRemoteDataSource
) : CommentRepository {

    override suspend fun storeComment(
        token: String?,
        issueId: Int,
        mentionId: String,
        text: String
    ): Response<ResponseBody> {
        return commentRemoteDataSource.storeComment(token, issueId, mentionId, text)
    }

    override suspend fun updateComment(
        token: String?,
        commentId: Int,
        text: String
    ): Response<ResponseBody> {
        return commentRemoteDataSource.updateComment(token, commentId, text)
    }

    override suspend fun deleteComment(token: String?, commentId: Int): Response<ResponseBody> {
        return commentRemoteDataSource.deleteComment(token, commentId)
    }

    override suspend fun likeComment(token: String?, commentId: Int): Response<ResponseBody> {
        return commentRemoteDataSource.likeComment(token, commentId)
    }

    override suspend fun unlikeComment(token: String?, commentId: Int): Response<ResponseBody> {
        return commentRemoteDataSource.unlikeComment(token, commentId)
    }

    override suspend fun blameComment(
        token: String?,
        targetId: Int,
        issueId: Int,
        targetUserId: String,
        text: String
    ): Response<ResponseBody> {
        return commentRemoteDataSource.blameComment(token, targetId, issueId, targetUserId, text)
    }
}