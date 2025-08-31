package com.dangercloz.issue_maker.ui.view

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.dangercloz.issue_maker.R
import com.dangercloz.issue_maker.databinding.FragmentLoginBinding
import com.dangercloz.issue_maker.ui.viewmodel.LoginViewModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!


    // Google
    private lateinit var getResult: ActivityResultLauncher<Intent>
    private lateinit var googleSignInClient: GoogleSignInClient

    private val viewModel by viewModels<LoginViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        getResult = registerForActivityResult(ActivityResultContracts.StartActivityForResult())
        {
            val task = GoogleSignIn.getSignedInAccountFromIntent(it.data)
            if (it.resultCode == Activity.RESULT_OK) {
                try {
                    val account = task.getResult(ApiException::class.java)!!
                    viewModel.returnGoogleSignIn(requireActivity(), account.idToken!!)
                } catch (e: ApiException) {
                    Toast.makeText(requireContext(), e.localizedMessage, Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
        setGoogleLogin()
    }

    private fun setGoogleLogin() {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(requireActivity().getString(R.string.default_web_client_id))
            .requestEmail()
            .build()
        googleSignInClient = GoogleSignIn.getClient(requireActivity(), gso)
    }

    private fun loginGoogle() {
        getResult.launch(googleSignInClient.signInIntent)
    }

    override fun onStart() {
        super.onStart()
        viewModel.syncCurrentUser()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentLoginBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.getFirebaseDevicesToken(requireActivity())
        if (viewModel.getDeviceToken() != null) {
            
        }

        if (viewModel.getUserToken() != null) {
            findNavController().navigate(R.id.action_loginFragment_to_fragment_home)
        }

        binding.loginTwitter.apply {
            setOnClickListener {
                viewModel.loginTwitter(requireActivity())
            }
        }

        binding.loginGoogle.apply {
            setOnClickListener {
                loginGoogle()
            }
        }


        viewModel.needSignUp.observe(viewLifecycleOwner) {
            when (it) {
                true -> {
                    findNavController().navigate(R.id.termsDialogFragment)
                    viewModel.needSignUp.value = false
                }
                else -> {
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
                }
            }
        }

        viewModel.isSignIn.observe(viewLifecycleOwner) {
            when (it) {
                true -> {
                    findNavController().navigate(R.id.action_loginFragment_to_fragment_home)
                    viewModel.isSignIn.value = false
                }
                else -> {
                }
            }
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    companion object {
        const val TAG = "LoginFragment"
    }
}