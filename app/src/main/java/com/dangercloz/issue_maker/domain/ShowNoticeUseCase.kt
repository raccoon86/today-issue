package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.Notice
import com.dangercloz.issue_maker.data.repository.Notice.NoticeRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import javax.inject.Inject

class ShowNoticeUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val noticeRepository: NoticeRepository,
) {
    suspend operator fun invoke(): Response<Notice> = withContext(dispatcher) {
        noticeRepository.showNotice()
    }
}