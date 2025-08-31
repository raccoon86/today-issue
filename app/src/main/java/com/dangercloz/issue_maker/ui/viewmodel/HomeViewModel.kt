package com.dangercloz.issue_maker.ui.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dangercloz.issue_maker.data.Issues
import com.dangercloz.issue_maker.data.source.LocalPrefDataSource
import com.dangercloz.issue_maker.domain.IssuesUseCase
import com.dangercloz.issue_maker.domain.UnregisterUseCase
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val localPrefDataSource: LocalPrefDataSource,
    private val unregisterUseCase: UnregisterUseCase,
    private val issuesUseCase: IssuesUseCase
) : ViewModel() {

    val isSuccessful: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(false)
    }

    suspend fun getUserToken() = withContext(Dispatchers.IO) {
        localPrefDataSource.userToken
    }

    private val _issuesResult = MutableLiveData<Issues>()
    val issuesResult: LiveData<Issues> get() = _issuesResult

/*    init {
        _issuesResult.value = null
    }*/

    //    val issuesSort: MutableLiveData<Int> by lazy {
//        MutableLiveData<Int>(0)
//    }
    private val _issuesSort = MutableLiveData<Int>(0)
    val issuesSort: LiveData<Int> get() = _issuesSort


    init {
        if (issuesSort.value == null) {
            _issuesSort.value = 0
        }
    }

    fun setSort(sort: Int) {
        _issuesSort.value = sort
    }

    fun unregister() {

        Firebase.auth.signOut()
        Firebase.auth.currentUser?.delete()
            ?.addOnCompleteListener {
                if (it.isSuccessful) {
                    Log.d("HomeViewModel", "user delete")
                } else {
                    Log.d("HomeViewModel", "fail delete user", it.exception)
                }
            }

        viewModelScope.launch {
            unregisterUseCase()
        }
    }

    fun logout() {
        localPrefDataSource.userToken = null
        localPrefDataSource.userId = null
        Firebase.auth.signOut()
    }

    fun loadIssues(main: String, orderType: Int = 0) {
        viewModelScope.launch {
            Log.d(TAG, "TOKEN :: ${getUserToken()}")
            Log.d(TAG, "ORDERBY :: ${orderType}")
            val result = issuesUseCase(getUserToken(), main, orderType)
            when {
                result.isSuccessful -> {
                    isSuccessful.value = true
                    result.body()?.let { body ->
                        _issuesResult.postValue(body)
                    }
                }
                result.code() == 404 -> {
                    isSuccessful.value = false
                }
                else -> {
                }
            }
        }
    }

    companion object {
        const val TAG = "HomeViewModel"
    }
}