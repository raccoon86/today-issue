package com.dangercloz.issue_maker.data.source

import android.content.Context
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Inject

@Module
@InstallIn(SingletonComponent::class)
class AppSharedPreference @Inject constructor(context: Context) {

    private val sharedPref = context.getSharedPreferences("issue_maker_pref", Context.MODE_PRIVATE)

    fun saveTextData(key: String, value: String?) {
        with(sharedPref.edit()) {
            putString(key, value)
            apply()
        }
    }

    fun loadTextData(key: String, default: String? = null): String? {
        return sharedPref.getString(key, default)
    }

}