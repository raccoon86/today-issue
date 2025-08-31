package com.dangercloz.issue_maker.ui.view

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.DialogIssuesSortBinding
import com.dangercloz.issue_maker.ui.viewmodel.HomeViewModel
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class IssuesSortDialogFragment : BottomSheetDialogFragment() {


    private var _binding: DialogIssuesSortBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        isCancelable = true
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = DialogIssuesSortBinding.inflate(inflater, container, false)
//        viewModel = ViewModelProvider(this).get(HomeViewModel::class.java)
        return binding.root

    }

    override fun getTheme(): Int = R.style.Theme_NoWiredStrapInNavigationBar
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.issuesSort.observe(viewLifecycleOwner) {
            when (it) {
                0 -> {
                    binding.checkedLatest.visibility = View.VISIBLE
                    binding.checkedVote.visibility = View.INVISIBLE
                    binding.checkedComment.visibility = View.INVISIBLE
                }
                1 -> {
                    binding.checkedLatest.visibility = View.INVISIBLE
                    binding.checkedVote.visibility = View.VISIBLE
                    binding.checkedComment.visibility = View.INVISIBLE
                }
                2 -> {
                    binding.checkedLatest.visibility = View.INVISIBLE
                    binding.checkedVote.visibility = View.INVISIBLE
                    binding.checkedComment.visibility = View.VISIBLE
                }
            }
        }

        binding.tvSortLatest.setOnClickListener {
//            viewModel.issuesSort.value = 0
            viewModel.setSort(0)
            onDestroyView()
        }


        binding.tvSortVote.setOnClickListener {
//            viewModel.issuesSort.value = 1
            viewModel.setSort(1)
            onDestroyView()
        }

        binding.tvSortComment.setOnClickListener {
//            viewModel.issuesSort.value = 2
            viewModel.setSort(2)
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
        const val TAG = "IssuesSortDialogFragment"
        const val ODER_TYPE = "all"
    }
}
