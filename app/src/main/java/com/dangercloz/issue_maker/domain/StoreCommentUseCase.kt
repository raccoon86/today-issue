package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.repository.Comment.CommentRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

class StoreCommentUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val commentRepository: CommentRepository
) {
    suspend operator fun invoke(
        token: String?,
        issueId: Int,
        mentionId: String,
        text: String
    ): Response<ResponseBody> = withContext(dispatcher) {
        commentRepository.storeComment(token, issueId, mentionId, text)
    }
}