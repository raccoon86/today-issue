package com.dangercloz.issue_maker.di

import com.dangercloz.issue_maker.data.api.ApiService
import com.dangercloz.issue_maker.data.source.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DataSourceModule {

    @Provides
    @Singleton
    fun providesAuthRemoteDataSource(apiService: ApiService): AuthRemoteDataSource {
        return AuthRemoteDataSourceImp(apiService)
    }

    @Provides
    @Singleton
    fun providesLocalPrefDataSource(appSharedPreference: AppSharedPreference): LocalPrefDataSource {
        return LocalPrefDataSourceImp(appSharedPreference)
    }

    @Provides
    @Singleton
    fun providesUserRemoteDataSource(apiService: ApiService): UserRemoteDataSource {
        return UserRemoteDataSourceImp(apiService)
    }

    @Provides
    @Singleton
    fun providesIssueRemoteDataSource(apiService: ApiService): IssueRemoteDataSource {
        return IssueRemoteDataSourceImp(apiService)
    }

    @Provides
    @Singleton
    fun providesCommentRemoteDataSource(apiService: ApiService): CommentRemoteDataSource {
        return CommentRemoteDataSourceImp(apiService)
    }

    @Provides
    @Singleton
    fun providesNoticeRemoteDataSource(apiService: ApiService): NoticeRemoteDataSource {
        return NoticeRemoteDataSourceImp(apiService)
    }

    @Provides
    @Singleton
    fun providesNotificationRemoteDataSource(apiService: ApiService): NotificationRemoteDataSource {
        return NotificationRemoteDataSourceImp(apiService)
    }
}