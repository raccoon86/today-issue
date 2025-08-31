package com.dangercloz.issue_maker.ui.view

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.DialogCommentWarningBinding
import com.dangercloz.issue_maker.ui.viewmodel.CommentViewModel
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment


class CommentWarningDialogFragment : BottomSheetDialogFragment() {

    private var issueId: Int = 0
    private var _binding: DialogCommentWarningBinding? = null
    private val binding get() = _binding!!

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
        _binding = DialogCommentWarningBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var bundle = arguments
        issueId = bundle!!.getInt("issueId", issueId)
        binding.btnConfirm.setOnClickListener {
            var dialogView = CommentDialogFragment()
            var bundle = Bundle()
            bundle.putInt("issueId", issueId)
            dialogView.arguments = bundle
            dialogView.show(
                this.requireActivity().supportFragmentManager,
                CommentDialogFragment.TAG
            )
            dismiss()
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = BottomSheetDialog(requireContext(), theme).apply {
            behavior.state = BottomSheetBehavior.STATE_EXPANDED
            behavior.isDraggable = false
        }

        return dialog
    }

    override fun getTheme(): Int = R.style.Theme_NoWiredStrapInNavigationBar


    override fun onResume() {
        viewModel.isClosed.observe(viewLifecycleOwner) {
            if (it == true) {
//                viewModel.isClosed.value = false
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
        const val TAG = "CommentWarningDialogFragment"
        const val ODER_TYPE = "all"
    }
}