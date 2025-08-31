package com.dangercloz.issue_maker.data.repository.Comment

import okhttp3.ResponseBody
import retrofit2.Response

interface CommentRepository {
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