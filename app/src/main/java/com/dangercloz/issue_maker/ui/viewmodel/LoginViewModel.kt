package com.dangercloz.issue_maker.ui.viewmodel

import android.app.Activity
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.data.Platform
import com.dangercloz.issue_maker.data.source.LocalPrefDataSource
import com.dangercloz.issue_maker.domain.SignInUseCase
import com.dangercloz.issue_maker.domain.UpdateNotificationUseCase
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.auth.*
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import com.google.firebase.messaging.FirebaseMessaging
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val localPrefDataSource: LocalPrefDataSource,
    private val signInUseCase: SignInUseCase,
    private val updateNotificationUseCase: UpdateNotificationUseCase
) : ViewModel() {

    val needSignUp: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(false)
    }

    val isSignIn: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(false)
    }

    val setProfileUrl: MutableLiveData<Int> by lazy {
        MutableLiveData<Int>(0)
    }

    // DataStore
    fun savePlatform(platform: Platform) = viewModelScope.launch(Dispatchers.IO) {
        localPrefDataSource.authPlatform = platform
    }

    fun saveUserToken(token: String?) = viewModelScope.launch(Dispatchers.IO) {
        localPrefDataSource.userToken = token
    }

    fun saveUserId(id: String?) = viewModelScope.launch(Dispatchers.IO) {
        localPrefDataSource.userId = id
    }

    fun saveDeviceToken(token: String?) = viewModelScope.launch(Dispatchers.IO) {
        localPrefDataSource.deviceToken = token
    }

    fun getUserToken() = localPrefDataSource.userToken

    fun getDeviceToken() = localPrefDataSource.deviceToken

    // Twitter
    private var twitterProvider: OAuthProvider = OAuthProvider
        .newBuilder(TwitterAuthProvider.PROVIDER_ID)
        .addCustomParameter("lang", "kr")
        .build()

    // Firebase
    private val firebaseAuth: FirebaseAuth by lazy {
        Firebase.auth
    }


    fun returnGoogleSignIn(
        activity: Activity,
        accountId: String
    ) {
        val credential = GoogleAuthProvider.getCredential(accountId, null)
        firebaseAuth.signInWithCredential(credential)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    // Sign in success, update UI with the signed-in user's information
                    getFirebaseDevicesToken(activity)
                    syncCurrentUser(platform = Platform.Google)
                    savePlatform(Platform.Google)
                } else {
                    // If sign in fails, display a message to the user.
                    Log.w(TAG, "signInWithCredential:failure")
                }
            }
    }

    fun loginTwitter(activity: Activity) {
        firebaseAuth.startActivityForSignInWithProvider(activity, twitterProvider)
            .apply {
                addOnSuccessListener {
                    syncCurrentUser(it.user, Platform.Twitter)
                }

                addOnFailureListener {
                }
            }
    }

    private fun signInUser(user: FirebaseUser, platform: Platform?) {
        viewModelScope.launch {
            val result = signInUseCase(user.uid, platform)

            when {
                result.isSuccessful && result.body()?.validate() == true -> {
                    isSignIn.value = true
                    saveUserToken(result.body()?.token)
                    saveUserId(result.body()?.userId)
                    setProfileUrl
                    Log.d(
                        TAG,
                        "로그인성공 user ID : ${result.body()?.userId} || user Token : ${result.body()?.token}"
                    )
                }
                result.code() == 401 -> {
                    needSignUp.value = true
                }
                else -> {
                    Log.d(TAG, "sign in error ${result.code()} : ${result.body()}")
                }
            }
        }
    }

    fun syncCurrentUser(
        user: FirebaseUser? = firebaseAuth.currentUser,
        platform: Platform? = null
    ) {
        val currentUser = user ?: return
        Log.d(TAG, "syncCurrentUser - id : ${currentUser.uid} / platform : ${platform?.id}")
        signInUser(currentUser, platform)
    }

    // firebase messaging token 가져오기
    fun getFirebaseDevicesToken(activity: Activity) {
        Log.d(TAG, "토큰 가져오기")
        val user = firebaseAuth.currentUser
        if (user != null) {
            FirebaseMessaging.getInstance().token.addOnCompleteListener(OnCompleteListener { task ->
                if (!task.isSuccessful) {
                    Log.w(TAG, "FetchingFCM registration token failed", task.exception)
                    return@OnCompleteListener
                }
                val token = task.result
                val msg = activity.getString(R.string.msg_token_fmt, token)
                Log.d(TAG, "fcmTOKEN : ${msg}")
                saveDeviceToken(token)
                updateNotification(token)
            })
        }
    }

    fun updateNotification(deviceToken: String?) {
        viewModelScope.launch {
            val userToken = getUserToken()
            val result = updateNotificationUseCase(userToken, deviceToken!!)

            when {
                result.isSuccessful -> {
                    saveDeviceToken(deviceToken)
                }
                else -> {
                    saveDeviceToken(null)
                }
            }
        }
    }

    companion object {
        const val TAG = "LoginViewModel"
    }
}