package com.dangercloz.issue_maker.ui.view

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.DialogUpdateCommentBinding
import com.dangercloz.issue_maker.ui.viewmodel.CommentViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CommentUpdateDialogFragment : DialogFragment() {

    private var _binding: DialogUpdateCommentBinding? = null
    private val binding get() = _binding!!

    private var commentId_u: Int? = null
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
        _binding = DialogUpdateCommentBinding.inflate(inflater, container, false)
        return binding.root

    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var bundle = arguments
        commentId_u = bundle?.getInt("commentId_u")
        comment = bundle?.getString("comment")
        Log.d(TAG, "댓글 아이디 : ${commentId_u}")
        binding.edComment.setText(comment)
        binding.edComment.addTextChangedListener { text: Editable? ->
            if (MIN_COMMENT < text!!.length) {
                binding.tvConfirm.setTextColor(Color.parseColor("#4880EE"))
                binding.tvConfirm.isEnabled = true
                binding.btnConfirm.isEnabled = true
            } else {
                binding.tvConfirm.setTextColor(Color.parseColor("#B1B8C0"))
                binding.tvConfirm.isEnabled = false
                binding.btnConfirm.isEnabled = false
            }
        }
        binding.btnConfirm.setOnClickListener {
            val updateComment = binding.edComment.text.toString()
            viewModel.updateComment(commentId_u!!, updateComment)
            dismiss()
        }

        binding.tvConfirm.setOnClickListener {
            val updateComment = binding.edComment.text.toString()
            viewModel.updateComment(commentId_u!!, updateComment)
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
                (resources.displayMetrics.heightPixels * 0.95).toInt()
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
        const val TAG = "CommentUpdateDialogFragment"
        const val MIN_COMMENT = 5
    }
}