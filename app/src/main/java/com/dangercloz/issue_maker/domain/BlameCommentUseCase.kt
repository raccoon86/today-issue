package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.repository.Comment.CommentRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

class BlameCommentUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val commentRepository: CommentRepository
) {
    suspend operator fun invoke(
        token: String?,
        targetId: Int,
        issueId: Int,
        targetUserId: String,
        text: String
    ): Response<ResponseBody> = withContext(dispatcher) {
        commentRepository.blameComment(
            token, targetId, issueId, targetUserId, text
        )
    }
}