package com.dangercloz.issue_maker.ui.adapter

import androidx.recyclerview.widget.RecyclerView
import com.dangercloz.issue_maker.data.IssueItem
import com.dangercloz.issue_maker.databinding.ViewItemIssueListBinding

class IssueListViewHolder(
    private val binding: ViewItemIssueListBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(issueItem: IssueItem) {
//        var title = issueItem.title
//        var agreeTitle = issueItem.agreeTitle
//        var agreeCount = issueItem.agreeCount
//        var disagreeTitle = issueItem.disagreeTitle
//        var disagreeCount = issueItem.disagreeCount
        itemView.apply {
            binding.tvIssue.text = issueItem.title
            binding.imgIssue.text = issueItem.imageUrl
        }

    }
}