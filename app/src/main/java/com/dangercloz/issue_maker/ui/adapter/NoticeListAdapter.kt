package com.dangercloz.issue_maker.ui.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.dangercloz.issue_maker.data.NoticeItem
import com.dangercloz.issue_maker.databinding.ViewItemNoticeListBinding

class NoticeListAdapter : ListAdapter<NoticeItem, NoticeListViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticeListViewHolder {
        return NoticeListViewHolder(
            ViewItemNoticeListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: NoticeListViewHolder, position: Int) {
        val notice = currentList[position]
        holder.bind(notice)
        holder.itemView.setOnClickListener {
            onItemClickListener?.let { it(notice) }
        }
    }

    private var onItemClickListener: ((NoticeItem) -> Unit)? = null
    fun setOnItemClickListener(listener: (NoticeItem) -> Unit) {
        onItemClickListener = listener
    }

    companion object {
        const val TAG = "NoticeListAdapter"
        private val DiffCallback = object : DiffUtil.ItemCallback<NoticeItem>() {
            override fun areItemsTheSame(oldItem: NoticeItem, newItem: NoticeItem): Boolean {
                Log.d(TAG, "areItemsTheSame oldItem :${oldItem.id} || newItem : ${newItem.id}")
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: NoticeItem, newItem: NoticeItem): Boolean {
                return oldItem == newItem
            }
        }
    }
}