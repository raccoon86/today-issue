package com.dangercloz.issue_maker.data.source

import com.dangercloz.issue_maker.data.Platform
import javax.inject.Inject

interface LocalPrefDataSource {
    var authPlatform: Platform?
    var userToken: String?
    var userId: String?
    var deviceToken: String?
}

class LocalPrefDataSourceImp @Inject constructor(private val pref: AppSharedPreference) :
    LocalPrefDataSource {

    override var authPlatform: Platform?
        get() = when (pref.loadTextData(KEY_PLATFORM_ID)) {
            Platform.Google.id -> Platform.Google
            Platform.Twitter.id -> Platform.Twitter
            Platform.Apple.id -> Platform.Apple
            else -> null
        }
        set(value) {
            pref.saveTextData(KEY_PLATFORM_ID, value?.id)
        }
    override var userToken: String?
        get() = pref.loadTextData(KEY_USER_TOKEN)
        set(value) {
            if (value != null) {
                pref.saveTextData(KEY_USER_TOKEN, "Bearer ${value}")
            } else {
                pref.saveTextData(KEY_USER_TOKEN, null)
            }
        }

    override var userId: String?
        get() = pref.loadTextData(KEY_USER_ID)
        set(value) {
            pref.saveTextData(KEY_USER_ID, value)
        }
    
    override var deviceToken: String?
        get() = pref.loadTextData(KEY_DEVICE_TOKEN)
        set(value) {
            pref.saveTextData(KEY_DEVICE_TOKEN, value)
        }

    companion object {
        const val KEY_PLATFORM_ID = "platformId"
        const val KEY_USER_TOKEN = "userToken"
        const val KEY_USER_ID = "userId"
        const val KEY_DEVICE_TOKEN = "deviceToken"
    }
}