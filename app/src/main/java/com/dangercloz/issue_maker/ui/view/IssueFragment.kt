package com.dangercloz.issue_maker.ui.view

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.Util.ImageResource
import com.dangercloz.issue_maker.data.Issue
import com.dangercloz.issue_maker.databinding.FragmentIssueBinding
import com.dangercloz.issue_maker.ui.adapter.CommentListAdapter
import com.dangercloz.issue_maker.ui.viewmodel.CommentViewModel
import com.dangercloz.issue_maker.ui.viewmodel.IssueViewModel
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class IssueFragment : Fragment() {
    private var _binding: FragmentIssueBinding? = null
    private val binding get() = _binding!!

    private val args by navArgs<IssueFragmentArgs>()

    private lateinit var viewModel: IssueViewModel
    private val commentViewModel: CommentViewModel by activityViewModels()

    private var commentListAdapter: CommentListAdapter? = null
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentIssueBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this).get(IssueViewModel::class.java)
        commentViewModel.commentSort.value = 0
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val issue = args.issue
        val participation = args.participation
        viewModel.showProfile()
        viewModel.loadIssue(issue?.id ?: participation?.issueId!!, 0)

        viewModel.profileResult.observe(viewLifecycleOwner) {
            binding.viewComment.imageProfile.setImageResource(
                ImageResource().imageList[it?.user?.imageUrl ?: 0]
            )
        }

        commentViewModel.commentSort.observe(viewLifecycleOwner) {
            when (it) {
                0 -> {
                    binding.tvOrder.text = resources.getString(R.string.sort_latest)
                }
                1 -> {
                    binding.tvOrder.text = resources.getString(R.string.sort_popularity)
                }
                2 -> {
                    binding.tvOrder.text = resources.getString(R.string.sort_agree)
                }
                3 -> {
                    binding.tvOrder.text = resources.getString(R.string.sort_disagree)
                }
            }
        }

        viewModel.isSuccessful.observe(viewLifecycleOwner) {
            Log.d(TAG, "성공 여부 : ${it}")
            binding.rvComment.visibility = View.INVISIBLE
            when (it) {
                true -> {
                    viewModel.issueResult.observe(viewLifecycleOwner) {
                        if (it != null) {

                            commentListAdapter?.submitList(it.results)
                            setMainSection(viewModel.issueResult)
                            binding.rvComment.visibility = View.VISIBLE
                        }
                    }
                }
                false -> {
                    Log.d(TAG, "인증 실패")
                    findNavController().navigate(R.id.fragment_login)
                }
            }
            initCommentListRecyclerView(viewModel.userId!!)
        }

        binding.viewComment.tvComfirm.setOnClickListener {
            binding.voteSection.visibility = View.VISIBLE
            it.visibility = View.GONE
        }


        binding.tvOrder.setOnClickListener {
            IssuesSortDialogFragment().show(
                this.requireActivity().supportFragmentManager,
                IssuesSortDialogFragment.TAG
            )
        }

        binding.viewComment.edComment.setOnClickListener {
            var dialogView = CommentWarningDialogFragment()
            var bundle = Bundle()
            bundle.putInt("issueId", issue?.id ?: participation?.issueId!!)
            dialogView.arguments = bundle
            dialogView.show(
                this.requireActivity().supportFragmentManager,
                CommentWarningDialogFragment.TAG
            )
        }

        binding.btnMainIssue.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnAgree.setOnClickListener {
            loadIssuesVoteDialogFragment(issue?.id ?: participation?.issueId!!, true)
        }

        binding.btnDisAgree.setOnClickListener {
            loadIssuesVoteDialogFragment(issue?.id ?: participation?.issueId!!, false)
        }

        if (viewModel.isVoted != null) {
            viewModel.isVoted.observe(viewLifecycleOwner) {
                viewModel.issueResult.observe(viewLifecycleOwner) { issue ->
                    when (it) {
                        true -> {
                            binding.btnVoteSection.visibility = View.GONE
                            binding.myVoteSection.visibility = View.VISIBLE
                            binding.myVoteSection.setBackgroundResource(R.drawable.agree_bg_round_rectangle)
                            binding.tvVoteResult.text = issue.agreeTitle
                        }
                        false -> {
                            binding.btnVoteSection.visibility = View.GONE
                            binding.myVoteSection.visibility = View.VISIBLE
                            binding.myVoteSection.setBackgroundResource(R.drawable.disagree_bg_round_rectangle)
                            binding.tvVoteResult.text = issue.disagreeTitle
                        }
                    }
                }
            }
        } else {
            binding.btnVoteSection.visibility = View.VISIBLE
            binding.myVoteSection.visibility = View.GONE
        }

        binding.tvOrder.setOnClickListener {
            var dialogView = CommentSortDialogFragment()
            var bundle = Bundle()
            bundle.putInt("issueId", issue?.id ?: participation?.issueId!!)
            dialogView.arguments = bundle
            dialogView.show(
                this.requireActivity().supportFragmentManager,
                CommentSortDialogFragment.TAG
            )
        }
    }


    private fun loadIssuesVoteDialogFragment(issueId: Int, isAgree: Boolean) {
        var dialogView = IssuesVoteDialogFragment()
        var bundle = Bundle()
        bundle.putInt("issueId", issueId)
        bundle.putBoolean("isAgree", isAgree)
        dialogView.arguments = bundle
        dialogView.show(
            this.requireActivity().supportFragmentManager,
            IssuesVoteDialogFragment.TAG
        )
    }

    private fun setMainSection(issueInfo: LiveData<Issue>) {
        issueInfo.value.let {
            if (it?.my_selection?.isAgree == null) {
                binding.btnVoteSection.visibility = View.VISIBLE
                binding.myVoteSection.visibility = View.GONE
                binding.viewComment.tvComfirm.visibility = View.VISIBLE
                binding.voteSection.visibility = View.GONE
            } else {
                binding.btnVoteSection.visibility = View.GONE
                binding.myVoteSection.visibility = View.VISIBLE
                binding.viewComment.tvComfirm.visibility = View.GONE
                binding.voteSection.visibility = View.VISIBLE
            }
            viewModel.isVoted.value = it?.my_selection?.isAgree
            binding.imgIssue.text = it?.imageUrl
            binding.tvIssue.text = it?.title
            binding.tvAgreeTitle.text = it?.agreeTitle
            binding.tvDisagreeTitle.text = it?.disagreeTitle
            binding.pbAgree.progress = it?.agreeCount ?: 0
            binding.pbDisagree.progress = it?.disagreeCount ?: 0
            binding.btnAgree.text = it?.agreeTitle
            binding.btnDisAgree.text = it?.disagreeTitle
        }
    }

    private fun initCommentListRecyclerView(userId: String) {
        Log.d(TAG, "initCommentListRecyclerView")
        commentListAdapter = CommentListAdapter(this@IssueFragment, userId)
        binding.rvComment.apply {
            setHasFixedSize(true)
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)

            adapter = commentListAdapter
        }

        commentListAdapter!!.setOnLongClickListener {
            var dialogView = CommentDialogFragment()
            var bundle = Bundle()
            bundle.putInt("issueId", it.issueId)
            bundle.putString("mentionId", it.mentionId)
            bundle.putString("nickname", it.mentionNickname)
            dialogView.arguments = bundle
            dialogView.show(
                this.requireActivity().supportFragmentManager,
                CommentUpdateDialogFragment.TAG
            )
        }
    }

    open fun onClickLikeComment(commentId: Int) {
        commentViewModel.likeComment(commentId)
    }

    open fun onClickUnLikeComment(commentId: Int) {
        commentViewModel.unLikeComment(commentId)
    }

    override fun onPause() {
        _binding = null
        Log.d(TAG, "onPause!!!")
        super.onPause()
    }

    override fun onResume() {
        super.onResume()
        val issue = args.issue
        val participation = args.participation
        commentViewModel.isSuccessful.observe(viewLifecycleOwner) {
            if (it == true) {
                Log.d(TAG, "is Successful || ${commentViewModel.commentSort.value}")
                commentViewModel.issueResult.let {
                    commentListAdapter?.submitList(it.value?.results)
                }
                commentViewModel.isSuccessful.value = false
            }
        }

        commentViewModel.isUpdated.observe(viewLifecycleOwner) {
            if (it == true) {
                Log.d(TAG, "is Updated")
                commentViewModel.loadIssue(
                    issue?.id ?: participation?.issueId!!,
                    commentViewModel.commentSort.value!!
                )
                commentListAdapter?.notifyDataSetChanged()
                commentViewModel.isUpdated.value = false
            }
        }

        commentViewModel.isDeleted.observe(viewLifecycleOwner) {
            if (it == true) {
                Log.d(TAG, "is Deleted")
                commentViewModel.loadIssue(
                    issue?.id ?: participation?.issueId!!,
                    commentViewModel.commentSort.value!!
                )
                commentListAdapter?.notifyDataSetChanged()
                commentViewModel.isDeleted.value = false
            }
        }

        commentViewModel.isLike.observe(viewLifecycleOwner) {
            if (it == true) {
                viewModel.loadIssue(
                    issue?.id ?: participation?.issueId!!,
                    commentViewModel.commentSort.value!!
                )
//                commentListAdapter?.notifyDataSetChanged()
                commentViewModel.isLike.value = false
            }
        }

        commentViewModel.isUnLike.observe(viewLifecycleOwner) {
            if (it == true) {
                viewModel.loadIssue(
                    issue?.id ?: participation?.issueId!!,
                    commentViewModel.commentSort.value!!
                )
//                commentListAdapter?.notifyDataSetChanged()
                commentViewModel.isUnLike.value = false
            }
        }

//        commentViewModel.issueResult.observe(viewLifecycleOwner) {
//            if (it != null) {
//                commentListAdapter?.submitList(it.results)
//                commentListAdapter?.notifyDataSetChanged()
//            }
//        }
    }

    override fun onStop() {
        _binding = null
        super.onStop()
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    companion object {
        const val TAG = "IssueFragment"
    }
}