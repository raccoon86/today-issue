package com.dangercloz.issue_maker.ui.view

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.FragmentTermsBinding
import com.dangercloz.issue_maker.ui.viewmodel.TermViewModel
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class TermsDialogFragment @Inject constructor() : DialogFragment() {

    private var _binding: FragmentTermsBinding? = null
    private val binding get() = _binding!!

    private val viewModel by viewModels<TermViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentTermsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonClose.apply {
            setOnClickListener {
                Firebase.auth.signOut()
                dismiss()
            }
        }

        binding.buttonConfirm.apply {
            setOnClickListener {
                viewModel.agreeTerms {
                    when (it) {
                        true -> {
                            findNavController().navigate(R.id.profileFragment)
                            dismiss()
                        }
                        false -> {
                            Toast.makeText(
                                requireContext(),
                                "이미 동의하셨습니다.",
                                Toast.LENGTH_SHORT
                            ).show()
                            findNavController().navigate(R.id.profileFragment)
                        }
                    }
                }
            }
        }

        viewModel.term.observe(viewLifecycleOwner) {
            binding.tvTitle.text = it.title
            binding.tvMessage.text = it.text
        }
    }

    override fun onResume() {
        super.onResume()
        dialog?.window?.apply {
            setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                (resources.displayMetrics.heightPixels * 0.95).toInt()
            )
            setGravity(Gravity.BOTTOM)
            setWindowAnimations(R.style.AnimationSlideUpStyle)
            setBackgroundDrawable(
                ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.bottom_sheet_background
                )
            )
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    companion object {
        const val TAG = "TermsDialogFragment"

        @JvmStatic
        fun newInstance() =
            TermsDialogFragment()
    }

}