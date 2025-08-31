package com.dangercloz.issue_maker.ui.view

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.DialogCommentSortBinding
import com.dangercloz.issue_maker.ui.viewmodel.CommentViewModel
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CommentSortDialogFragment : BottomSheetDialogFragment() {

    private var _binding: DialogCommentSortBinding? = null
    private val binding get() = _binding!!

    private var issueId: Int = 0

    private val viewModel: CommentViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        isCancelable = true
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = DialogCommentSortBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun getTheme(): Int = R.style.Theme_NoWiredStrapInNavigationBar
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var bundle = arguments
        issueId = bundle!!.getInt("issueId", issueId)

        viewModel.commentSort.observe(viewLifecycleOwner) {
            when (it) {
                0 -> {
                    binding.checkedLatest.visibility = View.VISIBLE
                    binding.checkedPopularity.visibility = View.INVISIBLE
                    binding.checkedAgree.visibility = View.INVISIBLE
                    binding.checkedDisagree.visibility = View.INVISIBLE
                }
                1 -> {
                    binding.checkedLatest.visibility = View.INVISIBLE
                    binding.checkedPopularity.visibility = View.VISIBLE
                    binding.checkedAgree.visibility = View.INVISIBLE
                    binding.checkedDisagree.visibility = View.INVISIBLE
                }
                2 -> {
                    binding.checkedLatest.visibility = View.INVISIBLE
                    binding.checkedPopularity.visibility = View.INVISIBLE
                    binding.checkedAgree.visibility = View.VISIBLE
                    binding.checkedDisagree.visibility = View.INVISIBLE
                }
                3 -> {
                    binding.checkedLatest.visibility = View.INVISIBLE
                    binding.checkedPopularity.visibility = View.INVISIBLE
                    binding.checkedAgree.visibility = View.INVISIBLE
                    binding.checkedDisagree.visibility = View.VISIBLE
                }
            }
        }

        binding.tvSortLatest.setOnClickListener {
            viewModel.commentSort.value = 0
            viewModel.loadIssue(issueId, 0)
            onDestroyView()
        }


        binding.tvSortPopularity.setOnClickListener {
            viewModel.commentSort.value = 1
            viewModel.loadIssue(issueId, 1)
            onDestroyView()
        }

        binding.tvSortAgree.setOnClickListener {
            viewModel.commentSort.value = 2
            viewModel.loadIssue(issueId, 2)
            onDestroyView()
        }
        binding.tvSortDisagree.setOnClickListener {
            viewModel.commentSort.value = 3
            viewModel.loadIssue(issueId, 3)
            onDestroyView()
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
        super.onResume()
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
        dismiss()
    }


    companion object {
        const val TAG = "commentSortDialogFragment"
        const val ODER_TYPE = "all"
    }

}
