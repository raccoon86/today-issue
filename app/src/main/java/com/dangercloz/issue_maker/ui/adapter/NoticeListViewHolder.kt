package com.dangercloz.issue_maker.ui.adapter

import android.util.Log
import androidx.recyclerview.widget.RecyclerView
import com.dangercloz.issue_maker.data.NoticeItem
import com.dangercloz.issue_maker.databinding.ViewItemNoticeListBinding

class NoticeListViewHolder(
    private val binding: ViewItemNoticeListBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(notice: NoticeItem) {
        itemView.apply {
            Log.d("NoticeListViewHolder", "notice ${notice}")
            binding.tvNotice.text = notice.title
        }
    }
}