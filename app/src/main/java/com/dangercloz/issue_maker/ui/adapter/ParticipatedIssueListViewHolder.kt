package com.dangercloz.issue_maker.ui.adapter

import android.util.Log
import androidx.recyclerview.widget.RecyclerView
import com.dangercloz.issue_maker.data.ParticipationItem
import com.dangercloz.issue_maker.databinding.ViewItemParticipationListBinding

class ParticipatedIssueListViewHolder(
    private val binding: ViewItemParticipationListBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(issueItem: ParticipationItem) {
        itemView.apply {
            Log.d("TAG", "${issueItem}")
            binding.tvIssue.text = issueItem.title
            binding.imgIssue.text = issueItem.imageUrl
        }

    }
}