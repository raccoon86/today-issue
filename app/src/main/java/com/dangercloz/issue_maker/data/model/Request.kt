package com.dangercloz.issue_maker.data

class SignInRequest(
    val platformId: String,
    val platform: String
)

class AgreeTermRequest(
    val termId: String,
    val platformId: String,
    val platform: String
)

class ProfileRequest(
    val nickname: String,
    val imageUrl: Int
)

class VoteRequest(
    val isAgree: Boolean
)

class CommentRequest(
    val issueId: Int,
    val mentionId: String,
    val text: String
)

class BlameCommentRequest(
    val targetId: Int,
    val issueId: Int,
    val targetUserId: String,
    val text: String
)

class UpdateRequest(
    val text: String
)

class LikeRequest(
    var commentId: Int
)

class NotificationRequest(
    var newIssue: Boolean,
    var mention: Boolean
)

class DeviceTokenRequest(
    var deviceToken: String
)