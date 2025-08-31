package com.dangercloz.issue_maker.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.FragmentHomeBinding
import com.dangercloz.issue_maker.ui.adapter.MainCarouselAdapter
import com.dangercloz.issue_maker.ui.adapter.MainIssueAdapter
import com.dangercloz.issue_maker.ui.viewmodel.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: HomeViewModel
//    private val profileViewModel by activityViewModels<ProfileViewModel>()

    private lateinit var mainCarouselAdapter: MainCarouselAdapter
    private lateinit var mainIssueAdapter: MainIssueAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        viewModel = ViewModelProvider(this).get(HomeViewModel::class.java)
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        binding.rvMainIssue.overScrollMode = RecyclerView.OVER_SCROLL_NEVER
        binding.rvMainIssue.isNestedScrollingEnabled = false
        binding.rvMainIssue.isFocusableInTouchMode = true
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.loadIssues("recent", 0)
        initMainIssueRecyclerView()
        initMainCarouselRecyclerView()

        viewModel.issuesResult.observe(viewLifecycleOwner) {
            if (it.isNotEmpty()) {
                mainIssueAdapter.submitList(it.slice(1..4))
                mainCarouselAdapter.submitList(it.slice(0..0))
            }
        }

        binding.btnMainIssue.setOnClickListener {
            findNavController().navigate(R.id.action_fragment_home_to_fragment_issue_list)
        }

        binding.btnMenu.setOnClickListener {
            findNavController().navigate(R.id.action_fragment_home_to_settingsFragment)
        }
    }


    private fun initMainCarouselRecyclerView() {
        mainCarouselAdapter = MainCarouselAdapter(this@HomeFragment)
        binding.rvMainCarousel.apply {
            setHasFixedSize(true)
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = mainCarouselAdapter
        }
    }

    private fun initMainIssueRecyclerView() {
        mainIssueAdapter = MainIssueAdapter()

        binding.rvMainIssue.apply {
            setHasFixedSize(true)
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            adapter = mainIssueAdapter
        }

        mainIssueAdapter.setOnItemClickListener {
            val action = HomeFragmentDirections.actionFragmentHomeToFragmentIssue(it)
            findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    companion object {
        const val TAG = "HomeFragment"
    }
}