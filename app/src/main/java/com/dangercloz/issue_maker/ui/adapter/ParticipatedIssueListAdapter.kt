package com.dangercloz.issue_maker.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.dangercloz.issue_maker.data.ParticipationItem
import com.dangercloz.issue_maker.databinding.ViewItemParticipationListBinding

class ParticipatedIssueListAdapter :
    ListAdapter<ParticipationItem, ParticipatedIssueListViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ParticipatedIssueListViewHolder {
        return ParticipatedIssueListViewHolder(
            ViewItemParticipationListBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: ParticipatedIssueListViewHolder, position: Int) {
        val issue = currentList[position]
        holder.bind(issue)
        holder.itemView.setOnClickListener {
            onItemClickListener?.let { it(issue) }
        }
    }

    private var onItemClickListener: ((ParticipationItem) -> Unit)? = null
    fun setOnItemClickListener(listener: (ParticipationItem) -> Unit) {
        onItemClickListener = listener
    }


    companion object {
        const val TAG = "ParticipatedIssueListAdapter"
        private val DiffCallback = object : DiffUtil.ItemCallback<ParticipationItem>() {
            override fun areItemsTheSame(
                oldItem: ParticipationItem,
                newItem: ParticipationItem
            ): Boolean {
                return oldItem.issueId == newItem.issueId
            }

            override fun areContentsTheSame(
                oldItem: ParticipationItem,
                newItem: ParticipationItem
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}