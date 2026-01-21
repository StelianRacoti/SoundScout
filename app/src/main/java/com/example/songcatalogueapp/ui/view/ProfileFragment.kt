package com.example.songcatalogueapp.ui.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.example.songcatalogueapp.ui.ProfilePageScreen
import com.example.songcatalogueapp.ui.viewmodel.ProfilePageViewModel
import com.example.songcatalogueapp.util.navigateTo
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProfileFragment : Fragment() {

    private val profilePageViewModel: ProfilePageViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        startCoroutines()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                ProfilePageScreen(
                    profilePageViewModel = profilePageViewModel,
                    onLogout = { onLogoutButtonPress() })
            }
        }
    }

    private fun onLogoutButtonPress() {

        profilePageViewModel.setUserLoggedOut()
    }

    private fun startCoroutines() {

        lifecycleScope.launch {
            profilePageViewModel.setUserLoggedOutState.flowWithLifecycle(
                lifecycle,
                Lifecycle.State.STARTED
            ).collect {
                navigateTo(AuthActivity::class.java)
                requireActivity().finish()
            }
        }
    }
}