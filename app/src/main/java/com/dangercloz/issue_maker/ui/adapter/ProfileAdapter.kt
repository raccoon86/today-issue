package com.dangercloz.issue_maker.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.ViewItemProfileImageBinding
import com.dangercloz.issue_maker.ui.view.ProfileEditFragment
import com.dangercloz.issue_maker.ui.view.ProfileFragment


class ProfileAdapter(
    private val profileImage: ArrayList<Int>,
    private val profileFragment: ProfileFragment? = null,
    private val profileEditFragment: ProfileEditFragment? = null
) :
    RecyclerView.Adapter<ProfileAdapter.ProfileViewHolder>() {


    //view 대신 binding으로 넣어준다. view-> recyclerview.viewholder안에도 binding.root로 변환.
    class ProfileViewHolder(val binding: ViewItemProfileImageBinding) :
        RecyclerView.ViewHolder(binding.root)

    //binding의 타입은 item ViewItemProfileImageBinding인 이유는 리사이클러뷰에 각각 하나씩 들어가는 itemlayout의 이름이 item_todo이기때문이다.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.view_item_profile_image, parent, false)
        //binding을 access하기위해 itemTodoBinding.bind(view)로
        return ProfileViewHolder(ViewItemProfileImageBinding.bind(view))
    }

    //findviewbyId대신 viewholder:binding으로 view access
    override fun onBindViewHolder(holder: ProfileViewHolder, position: Int) {
        holder.binding.imageProfile.setImageResource(profileImage[position])
        if (profileFragment == null) {
            holder.itemView.setOnClickListener {
                profileEditFragment?.setProfileImage(position)
            }
        } else {
            holder.itemView.setOnClickListener {
                profileFragment?.setProfileImage(position)
            }
        }
    }

    override fun getItemCount(): Int = profileImage.size
}