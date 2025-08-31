package com.dangercloz.issue_maker.data.repository.User

import com.dangercloz.issue_maker.data.User
import retrofit2.Response

interface UserRepository {

    suspend fun me(token: String?): Response<User>

    suspend fun profile(token: String?, nickname: String, imageUrl: Int): Response<User>

//    suspend fun notification(newIssue: Boolean, imageUrl: Boolean): Response<User>

//    @GET("api/auth/me")
//    suspend fun me(): Call<User>
//
//    @POST("api/auth/profile")
//    suspend fun profile(
//        @Query("nickname") nickname: String,
//        @Query("imageUrl") imageUrl: Int
//    ): Response<User>
//
//    @POST("api/auth/notification")
//    suspend fun notification(
//        @Query("newIssue") newIssue: Boolean,
//        @Query("mention") imageUrl: Boolean
//    ): Response<User>
}