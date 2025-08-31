package com.dangercloz.issue_maker.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.Util.ImageResource
import com.dangercloz.issue_maker.databinding.FragmentSettingsBinding
import com.dangercloz.issue_maker.ui.viewmodel.ProfileViewModel

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel by activityViewModels<ProfileViewModel>()

    private var imageProfile: Int = 0
    private var nickname: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        viewModel.isEdit.observe(viewLifecycleOwner) {
            if (it == false) {
                findNavController().navigate(R.id.fragment_login)
            }
        }

        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.showProfileInfo()

        viewModel.profileResult.observe(viewLifecycleOwner) { _value ->
            binding.imageProfile.setImageResource(
                ImageResource().imageList[_value?.user?.imageUrl ?: 0]
            )
            binding.tvNickname.text = _value?.user?.nickname ?: "알 수 없음"
            imageProfile = _value?.user?.imageUrl ?: 0
            nickname = _value?.user?.nickname ?: "알 수 없음"
        }

        binding.profileEditSection.setOnClickListener {
            val bundle = bundleOf(
                "imageProfile" to imageProfile,
                "nickname" to nickname
            )

            findNavController().navigate(
                R.id.action_settingsFragment_to_profileEditFragment,
                bundle
            )
        }

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }


        binding.tvMyAccount.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_accountFragment)
        }

        binding.tvNotice.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_noticeListFragment)
        }

        binding.tvMyParticipate.setOnClickListener {
            findNavController().navigate(R.id.action_settingsFragment_to_participationListFragment)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    companion object {
        const val TAG = "SettingsFragment"
    }

}