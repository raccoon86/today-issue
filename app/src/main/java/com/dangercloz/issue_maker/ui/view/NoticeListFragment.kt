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
import com.dangercloz.issue_maker.databinding.FragmentNoticeBinding
import com.dangercloz.issue_maker.ui.adapter.NoticeListAdapter
import com.dangercloz.issue_maker.ui.viewmodel.NoticeViewModel

class NoticeListFragment : Fragment() {
    private var _binding: FragmentNoticeBinding? = null
    private val binding get() = _binding!!

    private val viewModel by activityViewModels<NoticeViewModel>()
    private lateinit var noticeListAdapter: NoticeListAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentNoticeBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initNoticeRecyclerView()
        viewModel.showNotice()
        binding.btnBackSection.setOnClickListener {
            findNavController().popBackStack()
        }
        viewModel.isSuccessful.observe(viewLifecycleOwner) {
            if (it == true) {
                viewModel.noticeResult.observe(viewLifecycleOwner) {
                    noticeListAdapter.submitList(it)
                }
            }
        }
    }


    private fun initNoticeRecyclerView() {

        Log.d(TAG, "initNoticeRecyclerView")
        noticeListAdapter = NoticeListAdapter()

        binding.rvNotices.apply {
            setHasFixedSize(true)
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            adapter = noticeListAdapter
        }

        noticeListAdapter.setOnItemClickListener {
            val action = NoticeListFragmentDirections.actionNoticeListFragmentToNoticeFragment(it)
            findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    companion object {
        const val TAG = "NoticeListFragment"
    }
}