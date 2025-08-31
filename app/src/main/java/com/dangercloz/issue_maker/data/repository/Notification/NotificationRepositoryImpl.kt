package com.dangercloz.issue_maker.data.repository.Notification

import com.dangercloz.issue_maker.data.source.NotificationRemoteDataSource
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

class NotificationRepositoryImpl @Inject constructor(
    private val notificationRemoteDataSource: NotificationRemoteDataSource
) : NotificationRepository {
    override suspend fun setNotification(
        token: String?,
        newIssue: Boolean,
        mention: Boolean
    ): Response<ResponseBody> {
        return notificationRemoteDataSource.setNotification(token, newIssue, mention)
    }

    override suspend fun notification(token: String?): Response<ResponseBody> {
        return notificationRemoteDataSource.notification(token)
    }

    override suspend fun updateNotification(
        token: String?,
        deviceToken: String
    ): Response<ResponseBody> {
        return notificationRemoteDataSource.updateNotification(token, deviceToken)
    }
}