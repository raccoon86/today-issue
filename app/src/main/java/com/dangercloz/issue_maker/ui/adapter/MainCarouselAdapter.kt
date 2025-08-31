package com.dangercloz.issue_maker.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.dangercloz.issue_maker.data.IssueItem
import com.dangercloz.issue_maker.databinding.ViewItemIssueMainBinding
import com.dangercloz.issue_maker.ui.view.HomeFragment

class MainCarouselAdapter constructor(
    fragment: HomeFragment
) : ListAdapter<IssueItem, MainCarouselViewHolder>(BookDiffCallback) {

    private var homeFragment: HomeFragment = fragment
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainCarouselViewHolder {
        return MainCarouselViewHolder(
            ViewItemIssueMainBinding.inflate(LayoutInflater.from(parent.context), parent, false),
            homeFragment
        )
    }

    override fun onBindViewHolder(holder: MainCarouselViewHolder, position: Int) {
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
        const val TAG = "MainCarouselAdapter"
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