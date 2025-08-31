package com.dangercloz.issue_maker.data.source

import com.dangercloz.issue_maker.data.DeviceTokenRequest
import com.dangercloz.issue_maker.data.NotificationRequest
import com.dangercloz.issue_maker.data.api.ApiService
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

interface NotificationRemoteDataSource {
    suspend fun setNotification(
        token: String?,
        newIssue: Boolean,
        mention: Boolean
    ): Response<ResponseBody>

    suspend fun notification(token: String?): Response<ResponseBody>

    suspend fun updateNotification(token: String?, deviceToken: String): Response<ResponseBody>
}


class NotificationRemoteDataSourceImp @Inject constructor(
    private val api: ApiService
) : NotificationRemoteDataSource {
    override suspend fun setNotification(
        token: String?,
        newIssue: Boolean,
        mention: Boolean
    ): Response<ResponseBody> {
        return api.setNotification(token, NotificationRequest(newIssue, mention))
    }

    override suspend fun notification(token: String?): Response<ResponseBody> {
        return api.notification(token)
    }

    override suspend fun updateNotification(
        token: String?,
        deviceToken: String
    ): Response<ResponseBody> {
        return api.updateNotification(token, DeviceTokenRequest(deviceToken))
    }
}