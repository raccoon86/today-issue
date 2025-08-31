package com.dangercloz.issue_maker.ui.view

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.DialogConfirmMyVoteBinding
import com.dangercloz.issue_maker.ui.viewmodel.IssueViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class IssuesVoteDialogFragment constructor(
    private var isAgree: Boolean = false,
    private var issueId: Int = 0
) : DialogFragment() {

    private var _binding: DialogConfirmMyVoteBinding? = null
    private val binding get() = _binding!!

    private val viewModel by activityViewModels<IssueViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        isCancelable = true
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = DialogConfirmMyVoteBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnConfirm.setOnClickListener {
            var bundle = arguments
            issueId = bundle!!.getInt("issueId", issueId)
            isAgree = bundle!!.getBoolean("isAgree", isAgree)
            viewModel.voteIssue(issueId, isAgree)
            dismiss()
        }
    }

//    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
//        val dialog = BottomSheetDialog(requireContext(), theme).apply {
//            behavior.state = BottomSheetBehavior.STATE_EXPANDED
//            behavior.isDraggable = false
//        }
//
//        return dialog
//    }

    override fun getTheme(): Int = R.style.Theme_NoWiredStrapInNavigationBar
    override fun onResume() {
        super.onResume()
        dialog?.window?.apply {
            setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            setGravity(Gravity.BOTTOM)
            setWindowAnimations(R.style.AnimationSlideUpStyle)
            setBackgroundDrawable(
                ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.bottom_sheet_background
                )
            )
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
        dismiss()
    }


    companion object {
        const val TAG = "IssuesVoteDialogFragment"
        const val ODER_TYPE = "all"
    }

}
