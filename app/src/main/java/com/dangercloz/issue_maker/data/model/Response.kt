package com.dangercloz.issue_maker.data

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

class Auth(
    val token: String,
    val userId: String
) {

    fun validate(): Boolean {
        // 토큰과 유저 아이디가 있다면
        return token.isNotBlank() && userId.isNotBlank()
    }

}

class Term(
    val title: String,
    val text: String
)

abstract class NotiConfig(
    val mention: Boolean,
    val newIssue: Boolean
)

enum class Platform(val id: String) {
    Google("google"),
    Twitter("twitter"),
    Apple("apple")
}

@Parcelize()
data class UserData(
    val block: Int,
    @SerializedName("deviceToken")
    val deviceToken: String?,
    @SerializedName("id")
    val id: String,
    @SerializedName("imageUrl")
    val imageUrl: Int?,
    @SerializedName("nickname")
    val nickname: String?,
    @SerializedName("notificationStatus")
    val notificationStatus: String?,
    @SerializedName("permission")
    val permission: String?,
    @SerializedName("platform")
    val platform: String?,
    @SerializedName("platformId")
    val platformId: String?,
    @SerializedName("status")
    val status: String?,
    @SerializedName("createAt")
    val createdAt: String,
    @SerializedName("updatedAt")
    val updatedAt: String
) : Parcelable


data class User(
    @SerializedName("user")
    val user: UserData
)

//abstract class IssueItem(
//    val id: Int,
//    val title: String,
//    val imageUrl: String,
//    val agreeCount: Int,
//    val disagreeCount: Int,
//    val agreeTitle: String,
//    val disagreeTitle: String,
//    val commentTotal: Int
//)

data class Selection(
    val isAgree: Boolean,
    val user: User,
)

data class SelectionResult(
    val id: Int,
    val text: String,
    val parentId: Int?,
    val seq: Int,
    val likeCount: Int,
    val isAgree: Boolean,
    val isBlock: Boolean,
    val mentionId: Int?,
    val issueId: Int,
    val isLike: Boolean
)

@Parcelize()
data class IssueItem(
    val agreeCount: Int?,
    val agreeTitle: String?,
    val comment_total: Int?,
    val disagreeCount: Int?,
    val disagreeTitle: String?,
    val id: Int,
    val imageUrl: String?,
    val title: String?,
    val issueId: Int?,
) : Parcelable


class Issues : ArrayList<IssueItem>()


data class Issue(
    val agreeCount: Int,
    val agreeTitle: String,
    val disagreeCount: Int,
    val disagreeTitle: String,
    val id: Int,
    val imageUrl: String,
    val my_selection: MySelection,
    val pageInfo: PageInfo,
    val results: List<Result>,
    val title: String,
    val totalCount: Int
)

data class MySelection(
    val isAgree: Boolean,
    val user: UserData
)

data class Result(
    val createdAt: String,
    val id: Int,
    val isAgree: Boolean?,
    val isBlock: Boolean?,
    val isEdited: String?,
    val isLike: String?,
    val issueId: Int,
    val likeCount: Int?,
    val mentionId: String,
    val mentionNickname: String?,
    val parentId: Any,
    val seq: Int?,
    val text: String?,
    val updatedAt: String,
    val user: UserData,
    val userId: String
)

data class PageInfo(
    val endCursor: String,
    val hasNextPage: Boolean,
    val hasPreviousPage: Boolean,
    val startCursor: String
)

class Notice : ArrayList<NoticeItem>()

@Parcelize()
data class NoticeItem(
    val id: Int,
    val text: String,
    val title: String,
    val createdAt: String,
    val updatedAt: String
) : Parcelable


class Participation : ArrayList<ParticipationItem>()

@Parcelize()
data class ParticipationItem(
    val createdAt: String,
    val imageUrl: String,
    val issueId: Int,
    val title: String
) : Parcelable