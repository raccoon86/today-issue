package com.dangercloz.issue_maker.ui.adapter

import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.RecyclerView
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.data.IssueItem
import com.dangercloz.issue_maker.databinding.ViewItemIssueMainBinding
import com.dangercloz.issue_maker.ui.view.HomeFragment

class MainCarouselViewHolder(
    private val binding: ViewItemIssueMainBinding,
    private val fragment: HomeFragment
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(issueItem: IssueItem) {
        var title = issueItem.title
        var agreeCount = issueItem.agreeCount
        var disagreeCount = issueItem.disagreeCount
        itemView.apply {
            if (disagreeCount ?: 0 < agreeCount ?: 0) {
                binding.mainCarouselIssue.setBackgroundResource(R.drawable.drawable_main_carousel_blue_bg_round_rectangle)
                binding.pbAgree.progressDrawable = AppCompatResources.getDrawable(
                    fragment.requireContext(),
                    R.drawable.drawable_main_blue_agree_progressbar
                )
                binding.pbDisagree.progressDrawable = AppCompatResources.getDrawable(
                    fragment.requireContext(),
                    R.drawable.drawable_main_blue_disgree_progressbar
                )
            } else {
                binding.mainCarouselIssue.setBackgroundResource(R.drawable.drawable_main_carousel_red_bg_round_rectangle)
                binding.pbAgree.progressDrawable = AppCompatResources.getDrawable(
                    fragment.requireContext(),
                    R.drawable.drawable_main_red_agree_progressbar
                )
                binding.pbDisagree.progressDrawable = AppCompatResources.getDrawable(
                    fragment.requireContext(),
                    R.drawable.drawable_main_red_disgree_progressbar
                )
            }
            binding.tvHotIssueMain.text = title
            binding.pbAgree.progress = agreeCount ?: 0
            binding.pbDisagree.progress = disagreeCount ?: 0
        }

    }
}