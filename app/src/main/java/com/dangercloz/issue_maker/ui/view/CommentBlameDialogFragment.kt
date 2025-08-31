package com.dangercloz.issue_maker.ui.view

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.DialogCommentBlameBinding
import com.dangercloz.issue_maker.ui.viewmodel.CommentViewModel
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CommentBlameDialogFragment : BottomSheetDialogFragment() {

    private var targetId: Int? = null
    private var issueId: Int? = null
    private var targetUserId: String? = null
    private var comment: String? = null

    private var _binding: DialogCommentBlameBinding? = null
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
        _binding = DialogCommentBlameBinding.inflate(inflater, container, false)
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

        binding.tvBlame.setOnClickListener {
            var dialogView = CommentSubmitBlameDialogFragment()
            var bundle = Bundle()
            bundle.putInt("targetId", targetId!!)
            bundle.putInt("issueId", issueId!!)
            bundle.putString("targetUserId", targetUserId)
            bundle.putString("comment", comment)
            dialogView.arguments = bundle
            dialogView.show(
                this.requireActivity().supportFragmentManager,
                CommentUpdateDialogFragment.TAG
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

    override fun onResume() {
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
        const val TAG = "CommentBlameDialogFragment"
    }

}
