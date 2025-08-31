package com.dangercloz.issue_maker.ui.adapter

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.Html
import android.text.TextUtils
import android.util.Log
import android.view.View
import androidx.core.view.doOnLayout
import androidx.recyclerview.widget.RecyclerView
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.data.Result
import com.dangercloz.issue_maker.databinding.ViewItemIssueCommentBinding
import com.dangercloz.issue_maker.ui.view.CommentBlameDialogFragment
import com.dangercloz.issue_maker.ui.view.CommentChangeDialogFragment
import com.dangercloz.issue_maker.ui.view.IssueFragment
import java.text.SimpleDateFormat
import java.util.*


class CommentListViewHolder(
    private val binding: ViewItemIssueCommentBinding,
    private val fragment: IssueFragment,
    private val userId: String
) : RecyclerView.ViewHolder(binding.root) {
    @SuppressLint("SimpleDateFormat")

    fun bind(
        result: Result
    ) {
        itemView.apply {

            var agreeLikeCount: Int? = result.likeCount ?: 0
            var disAgreeLikeCount: Int? = result.likeCount ?: 0
            val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss")
            var formattedDate = parser.parse(result.updatedAt)
            var date = formatTimeString(formattedDate.time)

            val text =
                "<span style='color:#4880EE'>@${result?.mentionNickname ?: "알 수 없음"}</span> ${result.text}"
            when (result.isAgree) {
                true -> {
                    binding.disAgreeCommentSection.visibility = View.GONE
                    binding.agreeCommentSection.visibility = View.VISIBLE
                    binding.agreeImageProfile.setImageResource(
                        imageList[result?.user?.imageUrl ?: 0]
                    )
                    if (result.isLike == "true") {
                        binding.btnAgreeLike.setImageResource(R.drawable.ic_like_24)
                    } else {
                        binding.btnAgreeLike.setImageResource(R.drawable.ic_unlike_24)
                    }
                    binding.tvAgreeUserDate.text = date
                    binding.tvAgreeNickname.text = result?.user?.nickname ?: "알 수 없음"
                    binding.tvAgreeLikeCount.text = result.likeCount.toString()
                    if (userId.equals(result.mentionId)) {
                        binding.tvAgreeContent.text = result.text
                    } else {
                        binding.tvAgreeContent.text = Html.fromHtml(text)
                    }
                    binding.tvAgreeContent.run {
                        doOnLayout {
                            post {
                                val lineCount = binding.tvAgreeContent.lineCount
                                if (lineCount > 4) {
                                    binding.tvAgreeContent.ellipsize = TextUtils.TruncateAt.END
                                    binding.tvAgreeContent.maxLines = 5
                                    binding.tvAgreeMore.visibility = View.VISIBLE
                                } else {
                                    binding.tvAgreeMore.visibility = View.GONE
                                }
                            }
                        }
                    }
                    binding.tvAgreeMore.setOnClickListener {
                        binding.tvAgreeMore.visibility = View.GONE
                        binding.tvAgreeContent.ellipsize = null
                        binding.tvAgreeContent.maxLines = Int.MAX_VALUE
                    }
                    if (userId != result.userId) {
                        binding.btnAgreeReport.setOnClickListener {
                            var dialogView = CommentBlameDialogFragment()
                            var bundle = Bundle()
                            bundle.putInt("targetId", result.id)
                            bundle.putInt("issueId", result.issueId)
                            bundle.putString("targetUserId", result.mentionId)
                            bundle.putString("comment", result.text)
                            dialogView.arguments = bundle
                            dialogView.show(
                                fragment.requireActivity().supportFragmentManager,
                                CommentBlameDialogFragment.TAG
                            )
                        }
                    } else {
                        binding.btnAgreeReport.setOnClickListener {
                            var dialogView = CommentChangeDialogFragment()
                            var bundle = Bundle()
                            bundle.putInt("commentId_u", result.id)
                            bundle.putString("comment", result.text)
                            dialogView.arguments = bundle
                            dialogView.show(
                                fragment.requireActivity().supportFragmentManager,
                                CommentChangeDialogFragment.TAG
                            )
                        }
                    }

                    binding.btnAgreeLike.setOnClickListener {
                        if (result.isLike == "true") {
                            fragment.onClickUnLikeComment(result.id)
                            binding.btnAgreeLike.setImageResource(R.drawable.ic_unlike_24)
                            agreeLikeCount = result.likeCount?.minus(1)
                            binding.tvAgreeLikeCount.text = agreeLikeCount.toString()
                        } else {
                            fragment.onClickLikeComment(result.id)
                            binding.btnAgreeLike.setImageResource(R.drawable.ic_like_24)
                            agreeLikeCount = result.likeCount?.plus(1)
                            binding.tvAgreeLikeCount.text = agreeLikeCount.toString()
                        }
                    }
                }
                false -> {
                    binding.agreeCommentSection.visibility = View.GONE
                    binding.disAgreeCommentSection.visibility = View.VISIBLE
                    binding.imageProfile.setImageResource(imageList[result?.user?.imageUrl ?: 0])
                    if (result.isLike == "true") {
                        binding.btnLike.setImageResource(R.drawable.ic_like_24)
                    } else {
                        binding.btnLike.setImageResource(R.drawable.ic_unlike_24)
                    }
                    binding.tvUserDate.text = date
                    binding.tvNickname.text = result?.user?.nickname ?: "알 수 없음"
                    binding.tvLikeCount.text = result.likeCount.toString()
                    if (userId.equals(result.mentionId)) {
                        binding.tvContent.text = result.text
                    } else {
                        binding.tvContent.text = Html.fromHtml(text)
                    }
                    binding.tvContent.run {
                        doOnLayout {
                            post {
                                val lineCount = binding.tvContent.lineCount
                                if (lineCount > 4) {
                                    binding.tvContent.ellipsize = TextUtils.TruncateAt.END
                                    binding.tvContent.maxLines = 5
                                    binding.tvMore.visibility = View.VISIBLE
                                } else {
                                    binding.tvMore.visibility = View.GONE
                                }
                            }
                        }
                    }
                    binding.tvMore.setOnClickListener {
                        binding.tvMore.visibility = View.GONE
                        binding.tvContent.ellipsize = null
                        binding.tvContent.maxLines = Int.MAX_VALUE
                    }
                    if (userId != result.userId) {
                        binding.btnReport.setOnClickListener {
                            var dialogView = CommentBlameDialogFragment()
                            var bundle = Bundle()
                            bundle.putInt("targetId", result.id)
                            bundle.putInt("issueId", result.issueId)
                            bundle.putString("targetUserId", result.mentionId)
                            bundle.putString("comment", result.text)
                            dialogView.arguments = bundle
                            dialogView.show(
                                fragment.requireActivity().supportFragmentManager,
                                CommentBlameDialogFragment.TAG
                            )
                        }
                    } else {
                        binding.btnReport.setOnClickListener {
                            var dialogView = CommentChangeDialogFragment()
                            var bundle = Bundle()
                            bundle.putInt("commentId_u", result.id)
                            bundle.putString("comment", result.text)
                            dialogView.arguments = bundle
                            dialogView.show(
                                fragment.requireActivity().supportFragmentManager,
                                CommentChangeDialogFragment.TAG
                            )
                        }
                    }
                    binding.btnLike.setOnClickListener {
                        Log.d(TAG, "좋아요 상태 == ${result.isLike}")
                        if (result.isLike == "true") {
                            Log.d(TAG, "비동의")
                            fragment.onClickUnLikeComment(result.id)
                            binding.btnLike.setImageResource(R.drawable.ic_unlike_24)
                            disAgreeLikeCount = result.likeCount?.minus(1)
                            binding.tvLikeCount.text = disAgreeLikeCount.toString()
                        } else {
                            Log.d(TAG, "동의")
                            fragment.onClickLikeComment(result.id)
                            binding.btnLike.setImageResource(R.drawable.ic_like_24)
                            disAgreeLikeCount = result.likeCount?.plus(1)
                            binding.tvLikeCount.text = disAgreeLikeCount.toString()
                        }

                    }
                }
            }
        }
    }

    companion object {
        private const val TAG = "CommentListViewHolder"
        private const val MAX_LINE = 5
        private val imageList: ArrayList<Int>
            get() = arrayListOf(
                R.drawable.profile_00,
                R.drawable.profile_01,
                R.drawable.profile_02,
                R.drawable.profile_03,
                R.drawable.profile_04,
                R.drawable.profile_05,
                R.drawable.profile_06,
                R.drawable.profile_07,
                R.drawable.profile_08,
                R.drawable.profile_09,
                R.drawable.profile_10,
                R.drawable.profile_11,
                R.drawable.profile_12,
                R.drawable.profile_13,
                R.drawable.profile_14,
            )


        private object TIME_MAXIMUM {
            const val SEC = 60
            const val MIN = 60
            const val HOUR = 24
            const val DAY = 30
            const val MONTH = 12
        }

        fun formatTimeString(regTime: Long): String? {
            var today = Calendar.getInstance()
//            val curTime = System.currentTimeMillis()
            var diffTime = (today.time.time - regTime) / 1000
            var msg: String? = null
            if (diffTime < TIME_MAXIMUM.SEC) {
                msg = "방금 전"
            } else if (TIME_MAXIMUM.SEC.let { diffTime /= it; diffTime } < TIME_MAXIMUM.MIN) {
                msg = diffTime.toString() + "분 전"
            } else if (TIME_MAXIMUM.MIN.let { diffTime /= it; diffTime } < TIME_MAXIMUM.HOUR) {
                msg = diffTime.toString() + "시간 전"
            } else if (TIME_MAXIMUM.HOUR.let { diffTime /= it; diffTime } < TIME_MAXIMUM.DAY) {
                msg = diffTime.toString() + "일 전"
            } else if (TIME_MAXIMUM.DAY.let { diffTime /= it; diffTime } < TIME_MAXIMUM.MONTH) {
                msg = diffTime.toString() + "달 전"
            } else {
                msg = diffTime.toString() + "년 전"
            }
            return msg
        }
    }
}