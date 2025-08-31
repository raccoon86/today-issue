package com.dangercloz.issue_maker.ui.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dangercloz.issue_maker.data.Issue
import com.dangercloz.issue_maker.data.Participation
import com.dangercloz.issue_maker.data.User
import com.dangercloz.issue_maker.data.source.LocalPrefDataSource
import com.dangercloz.issue_maker.domain.IssueUseCase
import com.dangercloz.issue_maker.domain.ParticipatedIssuesUseCase
import com.dangercloz.issue_maker.domain.ProfileInfoUseCase
import com.dangercloz.issue_maker.domain.VoteIssueUseCase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class IssueViewModel @Inject constructor(
    private val localPrefDataSource: LocalPrefDataSource,
    private val issueUseCase: IssueUseCase,
    private val voteIssueUseCase: VoteIssueUseCase,
    private val profileInfoUseCase: ProfileInfoUseCase,
    private val participatedIssuesUseCase: ParticipatedIssuesUseCase
) : ViewModel() {

    override fun onCleared() {
        super.onCleared()
    }

    val isSuccessful: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(true)
    }

    val isVoted: MutableLiveData<Boolean?> by lazy {
        MutableLiveData<Boolean?>(null)
    }

    // Firebase
    private val firebaseAuth: FirebaseAuth by lazy {
        Firebase.auth
    }

    val commentSort: MutableLiveData<Int> by lazy {
        MutableLiveData<Int>(0)
    }

//    val endCoursor: MutableLiveData<String> by lazy {
//        MutableLiveData<String>()
//    }

    //    val issueResult: MutableLiveData<Issue> by lazy {
//        MutableLiveData<Issue>(null)
//    }
    private val _issueResult = MutableLiveData<Issue>()
    val issueResult: LiveData<Issue> get() = _issueResult

//    init {
//        _issueResult.value = ""
//    }

    private val _participationResult = MutableLiveData<Participation>()
    val participationResult: LiveData<Participation> get() = _participationResult

    private val _profileResult = MutableLiveData<User>()
    val profileResult: LiveData<User> get() = _profileResult

    suspend fun getUserToken() = withContext(Dispatchers.IO) {
        localPrefDataSource.userToken
    }

    suspend fun getUserId() = withContext(Dispatchers.IO) {
        localPrefDataSource.userId
    }

    var userId: String? = localPrefDataSource.userId

    fun showProfile() {
        viewModelScope.launch {
            val result = profileInfoUseCase(getUserToken())
            when {
                result.isSuccessful -> {
                    result.body()?.let { body ->
                        _profileResult.postValue(body)
                    }
                }
                result.code() == 401 -> {
                    localPrefDataSource.userToken = null
                    localPrefDataSource.userId = null
                    firebaseAuth.signOut()
                    isSuccessful.value = false
                }
            }
        }
    }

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
                    Log.d(TAG, "load fail!! $issueResult")
                }
                else -> {
                    Log.d(TAG, "load in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }


    fun voteIssue(
        issueId: Int,
        isAgree: Boolean
    ) {
        viewModelScope.launch {
            val result = voteIssueUseCase(getUserToken(), issueId, isAgree)
            Log.d(TAG, "${isAgree}")
            when {
                result.isSuccessful -> {
                    isVoted.value = isAgree
                }
                result.code() == 404 -> {
                    isVoted.value = null
                    Log.d(TAG, "load fail!! $issueResult")
                }
                else -> {
                    Log.d(TAG, "load in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }


    fun participatedIssue() {
        viewModelScope.launch {
            val result = participatedIssuesUseCase(getUserToken())
            when {
                result.isSuccessful -> {
                    result.body()?.let { body ->
                        _participationResult.postValue(body)
                    }
                }
                result.code() == 404 -> {
                    Log.d(TAG, "load fail!! $participationResult")
                }
                else -> {
                    Log.d(TAG, "load in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }


    companion object {
        const val TAG = "IssueViewModel"
    }
}