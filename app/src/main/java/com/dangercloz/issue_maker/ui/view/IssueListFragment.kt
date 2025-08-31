package com.dangercloz.issue_maker.ui.view

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.FragmentIssueListBinding
import com.dangercloz.issue_maker.ui.adapter.IssueListAdapter
import com.dangercloz.issue_maker.ui.viewmodel.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class IssueListFragment : Fragment() {
    private var _binding: FragmentIssueListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by activityViewModels()

    private lateinit var issueListAdapter: IssueListAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView")
        _binding = FragmentIssueListBinding.inflate(inflater, container, false)
//        viewModel = ViewModelProvider(this).get(HomeViewModel::class.java)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //        initMainCarouselRecyclerView()
        initIssueRecyclerView()

        viewModel.issuesResult.observe(viewLifecycleOwner) {
            issueListAdapter.submitList(it)
        }

        binding.tvOrder.setOnClickListener {
            IssuesSortDialogFragment().show(
                this.requireActivity().supportFragmentManager,
                IssuesSortDialogFragment.TAG
            )
        }

        binding.btnBackSection.setOnClickListener {
            findNavController().navigate(R.id.action_fragment_issue_list_to_fragment_home)
        }

        viewModel.issuesSort.observe(viewLifecycleOwner) {
            Log.d(TAG, "Sort Number ${it}")
            when (it) {
                0 -> {
                    binding.tvOrder.text = resources.getString(R.string.sort_latest)
                    viewModel.loadIssues("all", 0)
                }
                1 -> {
                    binding.tvOrder.text = resources.getString(R.string.sort_vote)
                    viewModel.loadIssues("all", 1)
                }
                2 -> {
                    binding.tvOrder.text = resources.getString(R.string.sort_comment)
                    viewModel.loadIssues("all", 2)
                }
                else -> {
                    binding.tvOrder.text = resources.getString(R.string.sort_latest)
                    viewModel.loadIssues("all", 0)
                }
            }
//            viewModel.loadIssues("all", 0)
        }
    }

    override fun onStart() {
        Log.d(TAG, "onStart")
        super.onStart()
    }

    override fun onResume() {
        Log.d(TAG, "onResume")
        super.onResume()
    }

    override fun onStop() {
        Log.d(TAG, "onStop")
        super.onStop()
    }

    private fun initIssueRecyclerView() {
        issueListAdapter = IssueListAdapter()

        binding.rvIssues.apply {
            setHasFixedSize(true)
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            adapter = issueListAdapter
        }

        issueListAdapter.setOnItemClickListener {
            val action =
                IssueListFragmentDirections.actionFragmentIssueListToFragmentIssue(it, null)
            findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    companion object {
        const val TAG = "IssueListFragment"
    }
}