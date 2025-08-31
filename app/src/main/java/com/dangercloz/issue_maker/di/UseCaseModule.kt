package com.dangercloz.issue_maker.di

import com.dangercloz.issue_maker.data.repository.Auth.AuthRepository
import com.dangercloz.issue_maker.data.repository.Comment.CommentRepository
import com.dangercloz.issue_maker.data.repository.Issue.IssueRepository
import com.dangercloz.issue_maker.data.repository.Notice.NoticeRepository
import com.dangercloz.issue_maker.data.repository.Notification.NotificationRepository
import com.dangercloz.issue_maker.data.repository.User.UserRepository
import com.dangercloz.issue_maker.data.source.LocalPrefDataSource
import com.dangercloz.issue_maker.domain.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class UseCaseModule {

    @Provides
    @Singleton
    fun providesSignInUseCase(
        repository: AuthRepository,
        localPrefDataSource: LocalPrefDataSource
    ): SignInUseCase {
        return SignInUseCase(Dispatchers.IO, repository, localPrefDataSource)
    }

    @Provides
    @Singleton
    fun providesTermUseCase(repository: AuthRepository): GetTermUseCase {
        return GetTermUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesAgreeTermUseCase(
        repository: AuthRepository,
        localPrefDataSource: LocalPrefDataSource
    ): AgreeTermUseCase {
        return AgreeTermUseCase(Dispatchers.IO, repository, localPrefDataSource)
    }

    @Provides
    @Singleton
    fun providesUnregisterUseCase(
        repository: AuthRepository,
        localPrefDataSource: LocalPrefDataSource
    ): UnregisterUseCase {
        return UnregisterUseCase(Dispatchers.IO, repository, localPrefDataSource)
    }


    @Provides
    @Singleton
    fun providesSinUpUseCase(
        repository: AuthRepository,
        localPrefDataSource: LocalPrefDataSource
    ): SignUpUseCase {
        return SignUpUseCase(Dispatchers.IO, repository, localPrefDataSource)
    }

    @Provides
    @Singleton
    fun providesProfileUseCase(
        repository: UserRepository,
    ): ProfileUseCase {
        return ProfileUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesIssuesUseCase(
        repository: IssueRepository,
    ): IssuesUseCase {
        return IssuesUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesIssueUseCase(
        repository: IssueRepository,
    ): IssueUseCase {
        return IssueUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesParticipatedIssuesUseCase(
        repository: IssueRepository
    ): ParticipatedIssuesUseCase {
        return ParticipatedIssuesUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesVoteIssueUseCase(
        repository: IssueRepository
    ): VoteIssueUseCase {
        return VoteIssueUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesProfileInfoUseCase(
        repository: UserRepository
    ): ProfileInfoUseCase {
        return ProfileInfoUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun proviedsStoreCommentUseCase(
        repository: CommentRepository
    ): StoreCommentUseCase {
        return StoreCommentUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun proviedsUpdateCommentUseCase(
        repository: CommentRepository
    ): UpdateCommentUseCase {
        return UpdateCommentUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesDeleteCommentUseCase(
        repository: CommentRepository
    ): DeleteCommentUseCase {
        return DeleteCommentUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesLikeCommentUseCase(
        repository: CommentRepository
    ): LikeCommentUseCase {
        return LikeCommentUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesUnLikeCommentUseCase(
        repository: CommentRepository
    ): UnLikeCommentUseCase {
        return UnLikeCommentUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesBlameCommentUseCase(
        repository: CommentRepository
    ): BlameCommentUseCase {
        return BlameCommentUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesShowNoticeUseCase(
        repository: NoticeRepository
    ): ShowNoticeUseCase {
        return ShowNoticeUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesDetailNoticeUseCase(
        repository: NoticeRepository
    ): DetailNoticeUseCase {
        return DetailNoticeUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesNotificationUseCase(
        repository: NotificationRepository,
    ): NotificationUseCase {
        return NotificationUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesSetNotificationUseCase(
        repository: NotificationRepository,
    ): SetNotificationUseCase {
        return SetNotificationUseCase(Dispatchers.IO, repository)
    }

    @Provides
    @Singleton
    fun providesUpdateNotificationUseCase(
        repository: NotificationRepository,
    ): UpdateNotificationUseCase {
        return UpdateNotificationUseCase(Dispatchers.IO, repository)
    }
}