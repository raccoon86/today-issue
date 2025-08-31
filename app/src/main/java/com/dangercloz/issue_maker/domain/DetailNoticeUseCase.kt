package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.NoticeItem
import com.dangercloz.issue_maker.data.repository.Notice.NoticeRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import javax.inject.Inject

class DetailNoticeUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val noticeRepository: NoticeRepository
) {
    suspend operator fun invoke(
        noticeId: Int
    ): Response<NoticeItem> = withContext(dispatcher) {
        noticeRepository.detailNotice(noticeId)
    }
}