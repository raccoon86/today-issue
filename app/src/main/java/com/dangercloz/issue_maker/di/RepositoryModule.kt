package com.dangercloz.issue_maker.di

import com.dangercloz.issue_maker.data.repository.Auth.AuthRepository
import com.dangercloz.issue_maker.data.repository.Auth.AuthRepositoryImpl
import com.dangercloz.issue_maker.data.repository.Comment.CommentRepository
import com.dangercloz.issue_maker.data.repository.Comment.CommentRepositoryImpl
import com.dangercloz.issue_maker.data.repository.Issue.IssueRepository
import com.dangercloz.issue_maker.data.repository.Issue.IssueRepositoryImpl
import com.dangercloz.issue_maker.data.repository.Notice.NoticeRepository
import com.dangercloz.issue_maker.data.repository.Notice.NoticeRepositoryImpl
import com.dangercloz.issue_maker.data.repository.Notification.NotificationRepository
import com.dangercloz.issue_maker.data.repository.Notification.NotificationRepositoryImpl
import com.dangercloz.issue_maker.data.repository.User.UserRepository
import com.dangercloz.issue_maker.data.repository.User.UserRepositoryImpl
import com.dangercloz.issue_maker.data.source.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {

    @Provides
    @Singleton
    fun providesAuthRepository(
        dataSource: AuthRemoteDataSource,
    ): AuthRepository {
        return AuthRepositoryImpl(dataSource)
    }

    @Provides
    @Singleton
    fun providesUserRepository(
        dataSource: UserRemoteDataSource
    ): UserRepository {
        return UserRepositoryImpl(dataSource)
    }

    @Provides
    @Singleton
    fun providesIssueRepository(
        dataSource: IssueRemoteDataSource
    ): IssueRepository {
        return IssueRepositoryImpl(dataSource)
    }

    @Provides
    @Singleton
    fun providesCommentRepository(
        dataSource: CommentRemoteDataSource
    ): CommentRepository {
        return CommentRepositoryImpl(dataSource)
    }

    @Provides
    @Singleton
    fun providesNoticeRepository(
        dataSource: NoticeRemoteDataSource
    ): NoticeRepository {
        return NoticeRepositoryImpl(dataSource)
    }

    @Provides
    @Singleton
    fun providesNotificationRepository(
        dataSource: NotificationRemoteDataSource
    ): NotificationRepository {
        return NotificationRepositoryImpl(dataSource)
    }
}