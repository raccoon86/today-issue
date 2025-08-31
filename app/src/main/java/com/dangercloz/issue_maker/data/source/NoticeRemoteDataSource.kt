package com.dangercloz.issue_maker.data.source

import com.dangercloz.issue_maker.data.Notice
import com.dangercloz.issue_maker.data.NoticeItem
import com.dangercloz.issue_maker.data.api.ApiService
import retrofit2.Response
import javax.inject.Inject

interface NoticeRemoteDataSource {
    suspend fun showNotice(): Response<Notice>

    suspend fun detailNotice(noticeId: Int): Response<NoticeItem>
}


class NoticeRemoteDataSourceImp @Inject constructor(
    private val api: ApiService
) : NoticeRemoteDataSource {
    override suspend fun showNotice(): Response<Notice> {
        return api.showNotice()
    }

    override suspend fun detailNotice(noticeId: Int): Response<NoticeItem> {
        return api.detailNotice(noticeId)
    }
}