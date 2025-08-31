package com.dangercloz.issue_maker.ui.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dangercloz.issue_maker.data.Term
import com.dangercloz.issue_maker.domain.AgreeTermUseCase
import com.dangercloz.issue_maker.domain.GetTermUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TermViewModel @Inject constructor(
    private val getTermUseCase: GetTermUseCase,
    private val agreeTermUseCase: AgreeTermUseCase
) : ViewModel() {

    val term: MutableLiveData<Term> by lazy {
        MutableLiveData<Term>()
    }

    init {
        viewModelScope.launch {
            getTermUseCase("1").apply {
                term.value = this.body()
            }
        }
    }

    fun agreeTerms(loadEvent: (Boolean) -> Unit) {
        viewModelScope.launch {
            agreeTermUseCase("1").apply {
                loadEvent(this.isSuccessful)
            }
        }
    }

}