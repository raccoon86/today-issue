package com.dangercloz.issue_maker.data.repository.Notice

import com.dangercloz.issue_maker.data.Notice
import com.dangercloz.issue_maker.data.NoticeItem
import retrofit2.Response

interface NoticeRepository {
    suspend fun showNotice(): Response<Notice>

    suspend fun detailNotice(noticeId: Int): Response<NoticeItem>
}