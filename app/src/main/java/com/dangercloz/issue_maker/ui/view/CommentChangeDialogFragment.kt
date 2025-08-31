package com.dangercloz.issue_maker.ui.view

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.DialogCommentChangeBinding
import com.dangercloz.issue_maker.ui.viewmodel.CommentViewModel
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CommentChangeDialogFragment : BottomSheetDialogFragment() {

    private var commentId_u: Int? = null
    private var comment: String? = null

    private var _binding: DialogCommentChangeBinding? = null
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
        _binding = DialogCommentChangeBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun getTheme(): Int = R.style.Theme_NoWiredStrapInNavigationBar

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var bundle = arguments
        commentId_u = bundle?.getInt("commentId_u")
        comment = bundle?.getString("comment")

        binding.tvUpdate.setOnClickListener {
            var dialogView = CommentUpdateDialogFragment()
            var bundle = Bundle()
            bundle.putInt("commentId_u", commentId_u!!)
            bundle.putString("comment", comment)
            dialogView.arguments = bundle
            dialogView.show(
                this.requireActivity().supportFragmentManager,
                CommentUpdateDialogFragment.TAG
            )
            dismiss()
        }

        binding.tvDelete.setOnClickListener {
            viewModel.deleteComment(commentId_u!!)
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
