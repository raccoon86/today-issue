package com.dangercloz.issue_maker.ui.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.dangercloz.issue_maker.data.Result
import com.dangercloz.issue_maker.databinding.ViewItemIssueCommentBinding
import com.dangercloz.issue_maker.ui.view.IssueFragment

class CommentListAdapter(
    fragment: IssueFragment,
    userId: String
) : ListAdapter<Result, CommentListViewHolder>(IssueDiffCallback) {

    private val fragment: IssueFragment = fragment
    private val userId: String = userId

    override fun onViewRecycled(holder: CommentListViewHolder) {

        super.onViewRecycled(holder)
        Log.d(TAG, "onViewRecycled ${holder.adapterPosition}")
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommentListViewHolder {
        return CommentListViewHolder(
            ViewItemIssueCommentBinding.inflate(LayoutInflater.from(parent.context), parent, false),
            fragment,
            userId
        )
    }

    override fun onBindViewHolder(holder: CommentListViewHolder, position: Int) {
        val result = currentList[position]
        holder.bind(result)
        holder.itemView.setOnLongClickListener {
            setOnLongClickListener?.let { it(result) }

            return@setOnLongClickListener (true)
        }
    }

    private var setOnLongClickListener: ((Result) -> Unit)? = null
    fun setOnLongClickListener(listener: (Result) -> Unit) {
        setOnLongClickListener = listener
    }

    companion object {
        const val TAG = "CommentListAdapter"
        private val IssueDiffCallback = object : DiffUtil.ItemCallback<Result>() {

            override fun areItemsTheSame(oldItem: Result, newItem: Result): Boolean {
                return oldItem == newItem
            }

            override fun areContentsTheSame(oldItem: Result, newItem: Result): Boolean {
                return oldItem == newItem
            }
        }

    }

}

