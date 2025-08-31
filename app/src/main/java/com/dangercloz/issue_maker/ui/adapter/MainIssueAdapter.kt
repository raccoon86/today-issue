package com.dangercloz.issue_maker.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.dangercloz.issue_maker.data.IssueItem
import com.dangercloz.issue_maker.databinding.ViewItemIssueBinding

class MainIssueAdapter : ListAdapter<IssueItem, MainIssueViewHolder>(BookDiffCallback) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainIssueViewHolder {
        return MainIssueViewHolder(
            ViewItemIssueBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: MainIssueViewHolder, position: Int) {
        val issue = currentList[position]
        holder.bind(issue)
        holder.itemView.setOnClickListener {
            onItemClickListener?.let { it(issue) }
        }
    }

    private var onItemClickListener: ((IssueItem) -> Unit)? = null
    fun setOnItemClickListener(listener: (IssueItem) -> Unit) {
        onItemClickListener = listener
    }


    companion object {
        const val TAG = "MainIssueAdapter"
        private val BookDiffCallback = object : DiffUtil.ItemCallback<IssueItem>() {
            override fun areItemsTheSame(oldItem: IssueItem, newItem: IssueItem): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: IssueItem, newItem: IssueItem): Boolean {
                return oldItem == newItem
            }
        }
    }
}