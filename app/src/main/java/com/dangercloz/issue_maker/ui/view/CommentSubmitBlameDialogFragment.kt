package com.dangercloz.issue_maker.ui.view

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.fragment.app.activityViewModels
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.DialogSubmitBlameCommentBinding
import com.dangercloz.issue_maker.ui.viewmodel.CommentViewModel
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CommentSubmitBlameDialogFragment : BottomSheetDialogFragment() {

    private var _binding: DialogSubmitBlameCommentBinding? = null
    private val binding get() = _binding!!

    private var targetId: Int? = null
    private var issueId: Int? = null
    private var targetUserId: String? = null
    private var comment: String? = null

    private val viewModel by activityViewModels<CommentViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        isCancelable = true
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = DialogSubmitBlameCommentBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun getTheme(): Int = R.style.Theme_NoWiredStrapInNavigationBar

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var bundle = arguments
        targetId = bundle?.getInt("targetId")
        issueId = bundle?.getInt("issueId")
        targetUserId = bundle?.getString("targetUserId")
        comment = bundle?.getString("comment")

        binding.btnNo.setOnClickListener {
            viewModel.isClosed.value = true
            dismiss()
        }
        binding.btnYes.setOnClickListener {
            viewModel.blameComment(targetId!!, issueId!!, targetUserId!!, comment ?: "")
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = BottomSheetDialog(requireContext(), theme).apply {
            behavior.state = BottomSheetBehavior.STATE_EXPANDED
            behavior.isDraggable = false
        }

        return dialog
    }

    override fun onResume() {
        dialog?.window!!.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
        viewModel.isBlame.observe(viewLifecycleOwner) {
            if (it == true) {
                dismiss()
            } else {
                //TODO 처리
            }
        }
        super.onResume()
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
        dismiss()
    }


    companion object {
        const val TAG = "CommentCancelDialogFragment"
        const val ODER_TYPE = "all"
    }

}
