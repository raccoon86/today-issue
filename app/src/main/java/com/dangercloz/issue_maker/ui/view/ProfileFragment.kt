package com.dangercloz.issue_maker.ui.view

import android.os.Bundle
import android.text.Editable
import android.view.*
import android.widget.FrameLayout
import androidx.core.view.ViewCompat
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.Util.InsetsWithKeyboardCallback
import com.dangercloz.issue_maker.databinding.FragmentProfileBinding
import com.dangercloz.issue_maker.ui.adapter.ProfileAdapter
import com.dangercloz.issue_maker.ui.viewmodel.ProfileViewModel
import com.google.android.material.snackbar.BaseTransientBottomBar
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch


// TODO 닉네임 입력 시 키보드 올라올때 버튼 뒤로 글자 보이는거 수정하기 - 백그라운드 색상 처리
@AndroidEntryPoint
class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel by activityViewModels<ProfileViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requireActivity().window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.buttonConfirm.alpha = 0.2F
        binding.buttonConfirm.isEnabled = false

        val insetsWithKeyboardCallback = InsetsWithKeyboardCallback(requireActivity().window)
        ViewCompat.setOnApplyWindowInsetsListener(
            binding.fragmentProfile,
            insetsWithKeyboardCallback
        )
        ViewCompat.setWindowInsetsAnimationCallback(
            binding.fragmentProfile,
            insetsWithKeyboardCallback
        )

        setupRecyclerView()

        var startTime = System.currentTimeMillis()
        var endTime: Long

        binding.editName.addTextChangedListener { text: Editable? ->
            endTime = System.currentTimeMillis()

            if (endTime - startTime >= SEARCH_BOOKS_TIME_DELAY) {
                text?.let {
                    if (text.isEmpty()) {
                        binding.buttonConfirm.alpha = 0.4F
                    } else {
                        binding.buttonConfirm.alpha = 1.0F
                        binding.buttonConfirm.isEnabled = true
                    }
                }
            }
            startTime = endTime
        }

        // TODO 스냅샷 전반적으로 커스텀 색깔 변경 - 회색으로
        binding.buttonConfirm.setOnClickListener {
            var nickname = binding.editName.text.toString()
            if (TEXT_MINIMUM < nickname.length && nickname.length < TEXT_MAXIMUM) {
                viewModel.sinupUser()
                createProfile(nickname)
            } else {
                val snackBarView =
                    Snackbar.make(it, "닉네임은 3글자 이상 또는 10글자 이내로 만들어주세요", Snackbar.LENGTH_LONG)
                val view = snackBarView.view
                val params = view.layoutParams as FrameLayout.LayoutParams
                params.gravity = Gravity.TOP
                snackBarView.animationMode = BaseTransientBottomBar.ANIMATION_MODE_FADE
                snackBarView.show()

                return@setOnClickListener
            }
        }

        viewModel.isCreateProfile.observe(viewLifecycleOwner) {
            when (it) {
                true -> findNavController().navigate(R.id.action_profileFragment_to_fragment_home)
                false -> {}
            }
        }
    }

    fun createProfile(nickname: String) {
        viewModel.isSignUp.observe(viewLifecycleOwner) {
            when (it) {
                true -> {
                    lifecycleScope.launch {
                        viewModel.setProfileInfo(nickname)
                    }
                }
                false -> {
//                    val snackBarView =
//                        Snackbar.make(
//                            requireView(),
//                            "회원가입이 실패 했습니다. 다시 시도해주세요.",
//                            Snackbar.LENGTH_LONG
//                        )
//                    val view = snackBarView.view
//                    val params = view.layoutParams as FrameLayout.LayoutParams
//                    params.gravity = Gravity.TOP
//                    snackBarView.animationMode = BaseTransientBottomBar.ANIMATION_MODE_FADE
//                    snackBarView.show()
//                    findNavController().navigate(R.id.fragment_login)
                }
            }
        }

    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }


    private fun setupRecyclerView() {
        var listManager = GridLayoutManager(this@ProfileFragment.requireActivity(), 5)
        binding.rvProfileImage.apply {
            setHasFixedSize(true)
            layoutManager = listManager
            adapter = ProfileAdapter(imageList, this@ProfileFragment, null)
        }
    }

    open fun setProfileImage(position: Int) {
        binding.imageProfile.setImageResource(imageList[position])
        viewModel.imageUrl.value = position
    }

    companion object {
        val TAG = "ProfileFragment"

        const val SEARCH_BOOKS_TIME_DELAY = 100L
        const val TEXT_MAXIMUM = 10
        const val TEXT_MINIMUM = 3

        private val imageList: ArrayList<Int>
            get() = arrayListOf(
                R.drawable.profile_00,
                R.drawable.profile_01,
                R.drawable.profile_02,
                R.drawable.profile_03,
                R.drawable.profile_04,
                R.drawable.profile_05,
                R.drawable.profile_06,
                R.drawable.profile_07,
                R.drawable.profile_08,
                R.drawable.profile_09,
                R.drawable.profile_10,
                R.drawable.profile_11,
                R.drawable.profile_12,
                R.drawable.profile_13,
                R.drawable.profile_14,
            )
    }
}