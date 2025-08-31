package com.dangercloz.issue_maker.ui.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dangercloz.issue_maker.data.User
import com.dangercloz.issue_maker.data.source.LocalPrefDataSource
import com.dangercloz.issue_maker.domain.ProfileInfoUseCase
import com.dangercloz.issue_maker.domain.ProfileUseCase
import com.dangercloz.issue_maker.domain.SignUpUseCase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject


@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val localPrefDataSource: LocalPrefDataSource,
    private val singUpUseCase: SignUpUseCase,
    private val profileUseCase: ProfileUseCase,
    private val profileInfoUseCase: ProfileInfoUseCase
) : ViewModel() {


    val isEdit: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(true)
    }

    val imageUrl: MutableLiveData<Int> by lazy {
        MutableLiveData<Int>(0)
    }

    val isSignUp: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(true)
    }

    val isCreateProfile: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(true)
    }

    suspend fun getPlatForm() = withContext(Dispatchers.IO) {
        localPrefDataSource.authPlatform
    }

    suspend fun getUserToken() = withContext(Dispatchers.IO) {
        localPrefDataSource.userToken
    }

    fun saveUserToken(token: String?) = viewModelScope.launch(Dispatchers.IO) {
        localPrefDataSource.userToken = token
    }

    fun saveUserId(id: String?) = viewModelScope.launch(Dispatchers.IO) {
        localPrefDataSource.userId = id
    }

    private val _profileResult = MutableLiveData<User>()
    val profileResult: LiveData<User> get() = _profileResult

    // Firebase
    private val firebaseAuth: FirebaseAuth by lazy {
        Firebase.auth
    }

    fun sinupUser(
    ) {
        viewModelScope.launch {
            val user: FirebaseUser? = firebaseAuth.currentUser
            val currentUser = user ?: return@launch

            val result = singUpUseCase(currentUser.uid, getPlatForm())

            when {
                result.isSuccessful && result.body()?.validate() == true -> {
                    isSignUp.value = true
                    saveUserToken(result.body()?.token)
                    saveUserId(result.body()?.userId)
                    Log.d(
                        TAG,
                        "가입 성공 user ID : ${result.body()?.userId} || user Token : ${result.body()?.token}"
                    )
                }
                result.code() == 409 -> {
                    isSignUp.value = true
                    Log.d(TAG, "이미 가입 한 사람 ${result.code()} : ${result.body()}")
                }
                else -> {
                    Log.d(TAG, "sign in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }

    fun setProfileInfo(nickname: String) {
        viewModelScope.launch {
            val result = profileUseCase(getUserToken(), nickname, imageUrl.value ?: 0)
            when {
                result.isSuccessful -> {
                    isCreateProfile.value = true
                }
                result.code() == 404 -> {
                    localPrefDataSource.userToken = null
                    localPrefDataSource.userId = null
                    firebaseAuth.signOut()
                    isCreateProfile.value = false
                    Log.d(TAG, "sign in error ${result.code()} : ${result.body()}")
                }
                else -> {
                    localPrefDataSource.userToken = null
                    localPrefDataSource.userId = null
                    firebaseAuth.signOut()
                    isCreateProfile.value = false
                    Log.d(TAG, "sign in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }

    fun showProfileInfo() {
        viewModelScope.launch {
            val result = profileInfoUseCase(getUserToken())

            when {
                result.isSuccessful -> {
                    result.body()?.let { body ->
                        _profileResult.postValue(body)
                    }
                    isEdit.value = true
                }
                result.code() == 401 -> {
                    localPrefDataSource.userToken = null
                    localPrefDataSource.userId = null
                    firebaseAuth.signOut()
                    isEdit.value = false
                }
                else -> {
                    localPrefDataSource.userToken = null
                    localPrefDataSource.userId = null
                    firebaseAuth.signOut()
                    isEdit.value = false
                }
            }
        }
    }

    companion object {
        const val TAG = "ProfileViewModel"
    }
}