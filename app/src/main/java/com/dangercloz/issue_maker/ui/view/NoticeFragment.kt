package com.dangercloz.issue_maker.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.dangercloz.issue_maker.databinding.FragmentDetailNoticeBinding
import com.dangercloz.issue_maker.ui.viewmodel.NoticeViewModel

class NoticeFragment : Fragment() {
    private var _binding: FragmentDetailNoticeBinding? = null
    private val binding get() = _binding!!

    private val args by navArgs<NoticeFragmentArgs>()

    private val viewModel by activityViewModels<NoticeViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentDetailNoticeBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val notice = args.notice

        viewModel.detailNotice(notice.id)

        viewModel.noticeDetailResult.observe(viewLifecycleOwner) {
            binding.tvTitle.text = it.title
            binding.tvNotice.text = it.text
        }
        binding.btnBackSection.setOnClickListener {
            findNavController().popBackStack()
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