package com.dangercloz.issue_maker.domain

import com.dangercloz.issue_maker.data.repository.Notification.NotificationRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

class NotificationUseCase @Inject constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val notificationRepository: NotificationRepository
) {
    suspend operator fun invoke(
        token: String?,
    ): Response<ResponseBody> = withContext(dispatcher) {
        notificationRepository.notification(token)
    }
}