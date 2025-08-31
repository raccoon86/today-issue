package com.dangercloz.issue_maker.ui.view

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.DialogCommentBinding
import com.dangercloz.issue_maker.ui.viewmodel.CommentViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CommentDialogFragment : DialogFragment() {

    private var _binding: DialogCommentBinding? = null
    private val binding get() = _binding!!

    private var issueId: Int = 0
    private var mentionId: String? = null
    private var nickname: String? = null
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
        _binding = DialogCommentBinding.inflate(inflater, container, false)
        return binding.root

    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var bundle = arguments
        issueId = bundle!!.getInt("issueId", issueId)
        mentionId = bundle?.getString("mentionId", mentionId)
        nickname = bundle?.getString("nickname", nickname)
        if (mentionId != null) {
            binding.mentionId.text = "@${nickname}"
        }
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
            val comment = binding.edComment.text.toString()
            if (mentionId != null) {
                viewModel.storeComment(issueId, mentionId, comment)
            } else {
                viewModel.storeComment(issueId, null, comment)
            }

            dismiss()
        }

        binding.tvConfirm.setOnClickListener {
            val comment = binding.edComment.text.toString()
            if (mentionId != null) {
                viewModel.storeComment(issueId, mentionId, comment)
            } else {
                viewModel.storeComment(issueId, null, comment)
            }
            dismiss()
        }

        binding.btnBackSection.setOnClickListener {
            CommentCancelDialogFragment().show(
                requireActivity().supportFragmentManager,
                CommentCancelDialogFragment.TAG
            )
        }
    }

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

        viewModel.isClosed.observe(viewLifecycleOwner) {
            if (it == true) {
                viewModel.isClosed.value = false
                dismiss()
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
        const val TAG = "CommentDialogFragment"
        const val MIN_COMMENT = 5
    }
}