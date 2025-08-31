package com.dangercloz.issue_maker.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.dangercloz.issue_maker.databinding.FragmentAccountBinding
import com.dangercloz.issue_maker.ui.viewmodel.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class AccountFragment : Fragment() {

    private var _binding: FragmentAccountBinding? = null
    private val binding get() = _binding!!

    private val viewModel by activityViewModels<HomeViewModel>()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAccountBinding.inflate(inflater, container, false)

        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.imageUnregister.setOnClickListener {
            UnregisterDialogFragment().show(
                this.requireActivity().supportFragmentManager,
                UnregisterDialogFragment.TAG
            )
        }

        binding.imageLogout.setOnClickListener {
            LogoutDialogFragment().show(
                this.requireActivity().supportFragmentManager,
                LogoutDialogFragment.TAG
            )
        }

        binding.btnBackSection.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    companion object {
        const val TAG = "AccountFragment"
    }
}