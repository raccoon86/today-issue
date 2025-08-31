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
import com.dangercloz.issue_maker.databinding.FragmentParticipationBinding
import com.dangercloz.issue_maker.ui.adapter.ParticipatedIssueListAdapter
import com.dangercloz.issue_maker.ui.viewmodel.IssueViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ParticipationListFragment : Fragment() {
    private var _binding: FragmentParticipationBinding? = null
    private val binding get() = _binding!!
    private val viewModel by activityViewModels<IssueViewModel>()

    private lateinit var participatedIssueAapter: ParticipatedIssueListAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentParticipationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.participatedIssue()

        initRecyclerView()

        viewModel.participationResult.observe(viewLifecycleOwner) {
            Log.d(TAG, "${it}")
            participatedIssueAapter.submitList(it)
        }

        binding.btnBackSection.setOnClickListener {
            findNavController().popBackStack()
        }


    }

    private fun initRecyclerView() {
        participatedIssueAapter = ParticipatedIssueListAdapter()

        binding.rvIssues.apply {
            setHasFixedSize(true)
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            adapter = participatedIssueAapter
        }

        participatedIssueAapter.setOnItemClickListener {
            val action =
                ParticipationListFragmentDirections.actionParticipationListFragmentToFragmentIssue(
                    null, it
                )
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