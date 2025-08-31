package com.dangercloz.issue_maker.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dangercloz.issue_maker.data.Notice
import com.dangercloz.issue_maker.data.NoticeItem
import com.dangercloz.issue_maker.domain.DetailNoticeUseCase
import com.dangercloz.issue_maker.domain.ShowNoticeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoticeViewModel @Inject constructor(
    private val showNoticeUseCase: ShowNoticeUseCase,
    private val detailNoticeUseCase: DetailNoticeUseCase
) : ViewModel() {

    val isSuccessful: MutableLiveData<Boolean> by lazy {
        MutableLiveData<Boolean>(false)
    }

    private val _noticeResult = MutableLiveData<Notice>()
    val noticeResult: LiveData<Notice> get() = _noticeResult


    private val _noticeDetailResult = MutableLiveData<NoticeItem>()
    val noticeDetailResult: LiveData<NoticeItem> get() = _noticeDetailResult

    fun showNotice() {
        viewModelScope.launch {
            val result = showNoticeUseCase()
            when {
                result.isSuccessful -> {
                    result.body()?.let { body ->
                        _noticeResult.postValue(body)
                        isSuccessful.value = true
                    }
                }
                result.code() == 404 -> {
                    isSuccessful.value = false
                }
            }
        }
    }

    fun detailNotice(noticeId: Int) {
        viewModelScope.launch {
            val result = detailNoticeUseCase(noticeId)
            when {
                result.isSuccessful -> {
                    result.body()?.let { body ->
                        _noticeDetailResult.postValue(body)
                    }
                }
                result.code() == 404 -> {

                }
            }
        }
    }

    companion object {
        const val TAG = "NoticeViewModel"
    }
}