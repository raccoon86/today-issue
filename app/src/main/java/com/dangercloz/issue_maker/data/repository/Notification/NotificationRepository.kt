package com.dangercloz.issue_maker.data.repository.Notification

import okhttp3.ResponseBody
import retrofit2.Response

interface NotificationRepository {

    suspend fun setNotification(
        token: String?,
        newIssue: Boolean,
        mention: Boolean
    ): Response<ResponseBody>

    suspend fun notification(token: String?): Response<ResponseBody>

    suspend fun updateNotification(token: String?, deviceToken: String): Response<ResponseBody>
}