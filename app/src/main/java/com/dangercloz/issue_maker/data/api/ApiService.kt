package com.dangercloz.issue_maker.data.api

import com.dangercloz.issue_maker.data.*
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("api/auth/login")
    suspend fun signIn(@Body signInRequest: SignInRequest): Response<Auth>

    @POST("api/auth/signup")
    suspend fun signup(@Body signInRequest: SignInRequest): Response<Auth>

    @POST("api/auth/unregister")
    suspend fun unregister(
        @Header("Authorization") token: String?,
    ): Response<ResponseBody>

    @GET("api/auth/me")
    suspend fun me(
        @Header("Authorization") token: String?,
    ): Response<User>

    @PUT("api/auth/profile")
    suspend fun profile(
        @Header("Authorization") token: String?,
        @Body profileRequest: ProfileRequest,
    ): Response<User>

    @PUT("api/auth/notification")
    suspend fun notification(
        @Query("newIssue") newIssue: Boolean,
        @Query("mention") imageUrl: Boolean
    ): Response<User>

    @GET("api/terms/{id}")
    suspend fun getTerm(@Path("id") id: String): Response<Term>

    @POST("api/terms/agree")
    suspend fun agreeTerm(@Body agreeTermRequest: AgreeTermRequest): Response<ResponseBody>

    @GET("api/issues")
    suspend fun issues(
        @Header("Authorization") token: String?,
        @Query("main") main: String,
        @Query("orderType") orderType: Int
    ): Response<Issues>

    @GET("api/issues/{issueId}")
    suspend fun issue(
        @Header("Authorization") token: String?,
        @Path("issueId") issueId: Int,
        @Query("orderType") orderType: Int,
        @Query("endCursor") endCursor: String?,
        @Query("size") size: Int?
    ): Response<Issue>

    @PUT("api/issues/{issueId}")
    suspend fun voteIssue(
        @Header("Authorization") token: String?,
        @Path("issueId") issueId: Int,
        @Body voteRequest: VoteRequest
    ): Response<ResponseBody>


    @GET("api/issues/participate")
    suspend fun participatedIssues(
        @Header("Authorization") token: String?,
    ): Response<Participation>

    @POST("api/comment/like")
    suspend fun likeComment(
        @Header("Authorization") token: String?,
        @Body likeRequest: LikeRequest
    ): Response<ResponseBody>

    @POST("api/comment/unlike")
    suspend fun unlikeComment(
        @Header("Authorization") token: String?,
        @Body likeRequest: LikeRequest
    ): Response<ResponseBody>

    @POST("api/comment/")
    suspend fun storeComment(
        @Header("Authorization") token: String?,
        @Body commentRequest: CommentRequest
    ): Response<ResponseBody>

    @PUT("api/comment/{commentId_u}")
    suspend fun updateComment(
        @Header("Authorization") token: String?,
        @Path("commentId_u") commentId: Int,
        @Body updateRequest: UpdateRequest
    ): Response<ResponseBody>

    @DELETE("api/comment/{commentId_u}")
    suspend fun deleteComment(
        @Header("Authorization") token: String?,
        @Path("commentId_u") commentId: Int,
    ): Response<ResponseBody>

    @POST("api/comment/blame")
    suspend fun blameComment(
        @Header("Authorization") token: String?,
        @Body blameCommentRequest: BlameCommentRequest
    ): Response<ResponseBody>

    @GET("api/notice")
    suspend fun showNotice(): Response<Notice>

    @GET("api/notice?id={noticeId}")
    suspend fun detailNotice(
        @Path("noticeId") noticeId: Int
    ): Response<NoticeItem>

    @PUT("auth/notification")
    suspend fun setNotification(
        @Header("Authorization") token: String?,
        @Body notificationRequest: NotificationRequest
    ): Response<ResponseBody>

    @GET("api/notification")
    suspend fun notification(
        @Header("Authorization") token: String?,
    ): Response<ResponseBody>

    @PUT("api/notification")
    suspend fun updateNotification(
        @Header("Authorization") token: String?,
        @Body deviceTokenRequest: DeviceTokenRequest
    ): Response<ResponseBody>
}
