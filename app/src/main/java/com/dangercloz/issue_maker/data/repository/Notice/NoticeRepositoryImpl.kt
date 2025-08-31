package com.dangercloz.issue_maker.data.repository.Notice

import com.dangercloz.issue_maker.data.Notice
import com.dangercloz.issue_maker.data.NoticeItem
import com.dangercloz.issue_maker.data.source.NoticeRemoteDataSource
import retrofit2.Response
import javax.inject.Inject

class NoticeRepositoryImpl @Inject constructor(
    private val noticeRemoteDataSource: NoticeRemoteDataSource
) : NoticeRepository {

    override suspend fun showNotice(): Response<Notice> {
        return noticeRemoteDataSource.showNotice()
    }

    override suspend fun detailNotice(noticeId: Int): Response<NoticeItem> {
        return noticeRemoteDataSource.detailNotice(noticeId)
    }
}