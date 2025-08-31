package com.dangercloz.issue_maker.ui.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dangercloz.issue_maker.data.Issue
import com.dangercloz.issue_maker.data.source.LocalPrefDataSource
import com.dangercloz.issue_maker.domain.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class CommentViewModel @Inject constructor(
    private val localPrefDataSource: LocalPrefDataSource,
    private val issueUseCase: IssueUseCase,
    private val storeCommentUseCase: StoreCommentUseCase,
    private val updateCommentUseCase: UpdateCommentUseCase,
    private val deleteCommentUseCase: DeleteCommentUseCase,
    private val likeCommentUseCase: LikeCommentUseCase,
    private val unLikeCommentUseCase: UnLikeCommentUseCase,
    private val blameCommentUseCase: BlameCommentUseCase
) : ViewModel() {

    suspend fun getUserToken() = withContext(Dispatchers.IO) {
        localPrefDataSource.userToken
    }

    suspend fun getUserId() = withContext(Dispatchers.IO) {
        localPrefDataSource.userId
    }

    val isSuccessful: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(false)
    }

    val isLike: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(false)
    }

    val isUnLike: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(false)
    }

    val isUpdated: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(false)
    }

    val isDeleted: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(false)
    }

    val isClosed: MutableLiveData<Boolean?> by lazy {
        MutableLiveData<Boolean?>(false)
    }

    val isBlame: MutableLiveData<Boolean?> by lazy {
        MutableLiveData<Boolean?>(false)
    }

    val commentSort: MutableLiveData<Int> by lazy {
        MutableLiveData<Int>(0)
    }

    // Firebase
    private val firebaseAuth: FirebaseAuth by lazy {
        Firebase.auth
    }

    private val _issueResult = MutableLiveData<Issue>()
    val issueResult: LiveData<Issue> get() = _issueResult

//    init {
//        Log.d(TAG, "초기화")
//        _issueResult.value = null
//    }

    fun loadIssue(
        issueId: Int,
        orderType: Int = 0,
        endCursor: String? = " ",
        size: Int = 10
    ) {
        viewModelScope.launch {
            val result = issueUseCase(getUserToken(), issueId, orderType, endCursor!!, size)
            when {
                result.isSuccessful -> {
                    isSuccessful.value = true
                    result.body()?.let { body ->
                        _issueResult.postValue(body)
                    }
                }
                result.code() == 401 -> {
                    localPrefDataSource.userToken = null
                    localPrefDataSource.userId = null
                    firebaseAuth.signOut()
                    isSuccessful.value = false
                }
                result.code() == 404 -> {
                    localPrefDataSource.userToken = null
                    localPrefDataSource.userId = null
                    firebaseAuth.signOut()
                    isSuccessful.value = false
                    Log.d(IssueViewModel.TAG, "load fail!! $issueResult")
                }
                else -> {
                    Log.d(IssueViewModel.TAG, "load in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }

    fun storeComment(issueId: Int, mentionId: String?, comment: String) {
        viewModelScope.launch {
            val result =
                storeCommentUseCase(getUserToken(), issueId, mentionId ?: getUserId()!!, comment)
            when {
                result.isSuccessful -> {
                    isSuccessful.value = true
                    Log.d(TAG, "load success!! ${result.code()} : ${result.body()}")
//                    result.body()?.let { body ->
//                        _issuesResult.postValue(body)
//                    }
                }
                result.code() == 404 -> {
                    isSuccessful.value = false
//                    Log.d(HomeViewModel.TAG, "load fail!! $issuesResult")
                }
                else -> {
                    Log.d(TAG, "load in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }

    fun updateComment(commentId_u: Int, comment: String) {
        viewModelScope.launch {
            val result = updateCommentUseCase(getUserToken(), commentId_u, comment)
            when {
                result.isSuccessful -> {
                    isUpdated.value = true
                    Log.d(TAG, "load success!! ${result.code()} : ${result.body()}")
//                    result.body()?.let { body ->
//                        _issuesResult.postValue(body)
//                    }
                }
                result.code() == 404 -> {
                    isUpdated.value = false
//                    Log.d(HomeViewModel.TAG, "load fail!! $issuesResult")
                }
                else -> {
                    Log.d(TAG, "load in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }

    fun deleteComment(commentId_u: Int) {
        viewModelScope.launch {
            val result = deleteCommentUseCase(getUserToken(), commentId_u)
            when {
                result.isSuccessful -> {
                    isDeleted.value = true
                    Log.d(TAG, "load success!! ${result.code()} : ${result.body()}")
//                    result.body()?.let { body ->
//                        _issuesResult.postValue(body)
//                    }
                }
                result.code() == 404 -> {
                    isDeleted.value = false
//                    Log.d(HomeViewModel.TAG, "load fail!! $issuesResult")
                }
                else -> {
                    Log.d(TAG, "load in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }

    fun likeComment(commentId: Int) {
        viewModelScope.launch {
            val result = likeCommentUseCase(getUserToken(), commentId)
            when {
                result.isSuccessful -> {
                    isLike.value = true
                    Log.d(TAG, "load success!! ${result.code()} : ${result.body()}")
//                    result.body()?.let { body ->
//                        _issuesResult.postValue(body)
//                    }
                }
                result.code() == 404 -> {
                    isLike.value = false
//                    Log.d(HomeViewModel.TAG, "load fail!! $issuesResult")
                }
                else -> {
                    Log.d(TAG, "load in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }

    fun unLikeComment(commentId: Int) {
        viewModelScope.launch {
            val result = unLikeCommentUseCase(getUserToken(), commentId)
            when {
                result.isSuccessful -> {
                    isUnLike.value = true
                    Log.d(TAG, "load success!! ${result.code()} : ${result.body()}")
//                    result.body()?.let { body ->
//                        _issuesResult.postValue(body)
//                    }
                }
                result.code() == 404 -> {
                    isUnLike.value = false
//                    Log.d(HomeViewModel.TAG, "load fail!! $issuesResult")
                }
                else -> {
                    Log.d(TAG, "load in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }

    fun blameComment(
        targetId: Int, issueId: Int, targetUserId: String, comment: String
    ) {
        viewModelScope.launch {
            val result =
                blameCommentUseCase(getUserToken(), targetId, issueId, targetUserId, comment)
            when {
                result.isSuccessful -> {
                    Log.d(TAG, "load success!! ${result.code()} : ${result.body()}")
                    isBlame.value = true
                }
                result.code() == 404 -> {
                    isBlame.value = false
//                    Log.d(HomeViewModel.TAG, "load fail!! $issuesResult")
                }
                else -> {
                    isBlame.value = false
                    Log.d(TAG, "load in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }

    companion object {
        const val TAG = "CommentViewModel"
    }
}