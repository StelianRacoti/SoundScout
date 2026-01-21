package com.example.songcatalogueapp.ui.view

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.activity.addCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import com.example.songcatalogueapp.R
import com.example.songcatalogueapp.application.receivers.BatteryChangedReceiver
import com.example.songcatalogueapp.application.receivers.TravelAppReceiver
import com.example.songcatalogueapp.application.services.UserInactivityService
import com.example.songcatalogueapp.core.model.Page
import com.example.songcatalogueapp.databinding.MainPageBinding
import com.example.songcatalogueapp.ui.PageHeader
import com.example.songcatalogueapp.ui.viewmodel.MainViewModel
import com.example.songcatalogueapp.util.navigateTo
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private var _binding: MainPageBinding? = null
    private val binding get() = _binding!!
    private val mainViewModel: MainViewModel by viewModels()

    private var selectedPage: Page = Page.HOME
    private val requestNotificationPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                Log.i("Permission", "Notifications permission granted")
            } else {
                Log.w("Permission", "Notifications permission denied")
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        _binding = MainPageBinding.inflate(layoutInflater)
        setContentView(binding.root)
        WindowInsetsControllerCompat(window, window.decorView)
            .isAppearanceLightStatusBars = true
        //enableEdgeToEdge()


        startCoroutines()
        askNotificationPermission()
        setReceivers()
        setOnClickListeners()
        setupNavControllerListener()
        setupBackNavigation()
    }

    override fun onResume() {

        super.onResume()
        val intent = Intent(this, UserInactivityService::class.java)
        stopService(intent)
    }

    override fun onStop() {

        super.onStop()
        val intent = Intent(this, UserInactivityService::class.java)
        startService(intent)
    }

    private fun startCoroutines() {

        lifecycleScope.launch {
            mainViewModel.setUserLoggedOutState.flowWithLifecycle(
                lifecycle,
                Lifecycle.State.STARTED
            ).collect {
                navigateTo(AuthActivity::class.java)
            }
        }
    }

    private fun setReceivers() {

        val batteryChangedReceiver: BroadcastReceiver = BatteryChangedReceiver()
        val travelAppReceiver: BroadcastReceiver = TravelAppReceiver()
        val filter = IntentFilter("ACTION_BATTERY_CHANGED")
        registerReceiver(batteryChangedReceiver, filter, RECEIVER_EXPORTED)
        val filterTravelApp = IntentFilter("com.inesengel.travelapp.ACTION_SHOW_ENTITIES")
        registerReceiver(travelAppReceiver, filterTravelApp, RECEIVER_EXPORTED)

    }

    private fun setOnClickListeners() {
        binding.logoutButton.setOnClickListener {
            mainViewModel.setUserLoggedOut()
        }

//        binding.broadcastButton.setOnClickListener {
//            val intent = Intent("ACTION_SOUND_SCOUT")
//            intent.setClassName(
//                "com.inesengel.travelapp",                  // receiver package
//                "com.inesengel.travelapp.UI.view.receivers.ColleagueReceiver" // fully qualified receiver class
//            )
//            sendBroadcast(intent, "com.inesengel.travelapp.permission.ACCESS_MY_ENTITIES")
//        }


        // need to further check why I needed this !!

        // Find NavController safely
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_main) as NavHostFragment
        val navController = navHostFragment.navController

        binding.homeButton.setOnClickListener {
            navController.navigate(R.id.action_global_songListFragment)
        }

        binding.artistsButton.setOnClickListener {
            navController.navigate(R.id.action_global_artistsPageFragment)
        }

        binding.playlistButton.setOnClickListener {
            navController.navigate(R.id.action_global_playlistsPageFragment)
        }

//        binding.logoutButton.setOnClickListener {
//            mainViewModel.setUserLoggedOut()
//        }

        binding.logoutButton.setOnClickListener {
            navController.navigate(R.id.action_global_profileFragment)
        }
    }

    private fun setupNavControllerListener() {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_main) as NavHostFragment
        val navController = navHostFragment.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->
            selectedPage = when (destination.id) {
                R.id.songListFragment -> Page.HOME
                R.id.artistsPageFragment -> Page.ARTISTS
                R.id.playlistPageFragment -> Page.PLAYLISTS
                R.id.profileFragment -> Page.PROFILE
                else -> selectedPage // keep current
            }

            updateMenuColors()
        }
    }

    private fun updateMenuColors() {
        val defaultTint = ContextCompat.getColor(this, R.color.md_theme_onSecondary_mediumContrast)
        val selectedTint = ContextCompat.getColor(this, R.color.md_theme_primary)

        val defaultTextColor = defaultTint
        val selectedTextColor = selectedTint

        // Home
        binding.homeButton.setColorFilter(if (selectedPage == Page.HOME) selectedTint else defaultTint)
        binding.homeMenuText.setTextColor(if (selectedPage == Page.HOME) selectedTextColor else defaultTextColor)

        // Artists
        binding.artistsButton.setColorFilter(if (selectedPage == Page.ARTISTS) selectedTint else defaultTint)
        binding.artistsMenuText.setTextColor(if (selectedPage == Page.ARTISTS) selectedTextColor else defaultTextColor)

        // Playlists
        binding.playlistButton.setColorFilter(if (selectedPage == Page.PLAYLISTS) selectedTint else defaultTint)
        binding.playlistsMenuText.setTextColor(if (selectedPage == Page.PLAYLISTS) selectedTextColor else defaultTextColor)

        // Profile / Logout
        binding.logoutButton.setColorFilter(if (selectedPage == Page.PROFILE) selectedTint else defaultTint)
        binding.logoutMenuText.setTextColor(if (selectedPage == Page.PROFILE) selectedTextColor else defaultTextColor)
    }

    fun askNotificationPermission() {
        // API 33+
        if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            requestNotificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    private fun setupBackNavigation() {
        onBackPressedDispatcher.addCallback(this) {
            val navHostFragment =
                supportFragmentManager.findFragmentById(R.id.nav_host_main) as NavHostFragment
            val navController = navHostFragment.navController

            when (navController.currentDestination?.id) {
                R.id.songListFragment -> {
                    // Always exit when Home is visible
                    finish()
                }
                else -> {
                    navController.popBackStack()
                }
            }
        }
    }


}

