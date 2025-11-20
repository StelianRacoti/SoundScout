package ui.view

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import application.receivers.BatteryChangedReceiver
import application.receivers.TravelAppReceiver
import application.services.UserInactivityService
import com.example.songcatalogueapp.databinding.MainPageBinding
import core.usecase.SetUserLoggedOutUseCase
import infra.local.SharedPreferencesHelper
import infra.repository.UserRepositoryImpl
import ui.viewmodel.MainViewModel
import ui.viewmodel.factory.MainViewModelFactory
import util.navigateTo

class MainActivity : AppCompatActivity() {

    private var _binding: MainPageBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedPrefs: SharedPreferencesHelper
    private lateinit var mainViewModel: MainViewModel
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

        setUpViewModel()
        enableEdgeToEdge()
        setOnClickListeners()
        setContentView(binding.root)
        setObservers()
        askNotificationPermission()
        setReceivers()
    }

    override fun onStart() {
        super.onStart()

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

    private fun setReceivers() {

        val batteryChangedReceiver: BroadcastReceiver = BatteryChangedReceiver()
        val travelAppReceiver: BroadcastReceiver = TravelAppReceiver()
        val filter = IntentFilter("ACTION_BATTERY_CHANGED")
        registerReceiver(batteryChangedReceiver, filter, RECEIVER_EXPORTED)
        val filterTravelApp = IntentFilter("com.inesengel.travelapp.ACTION_SHOW_ENTITIES")
        registerReceiver(travelAppReceiver, filterTravelApp, RECEIVER_EXPORTED)

    }

    private fun setObservers() {
        mainViewModel.setUserLoggedOut.observe(this) {
            navigateTo(AuthActivity::class.java)
        }
    }

    private fun setOnClickListeners() {
        binding.logoutButton.setOnClickListener {
            mainViewModel.setUserLoggedOut()
        }

        binding.broadcastButton.setOnClickListener {
            val intent = Intent("ACTION_SOUND_SCOUT")
            intent.setClassName(
                "com.inesengel.travelapp",                  // receiver package
                "com.inesengel.travelapp.UI.view.receivers.ColleagueReceiver" // fully qualified receiver class
            )
            sendBroadcast(intent, "com.inesengel.travelapp.permission.ACCESS_MY_ENTITIES")
            Log.i("Broadcast Log", "Broadcast button pressed")
        }
    }

    private fun setUpViewModel() {
        sharedPrefs = SharedPreferencesHelper(this)
        val userRepository = UserRepositoryImpl(sharedPrefs)
        val userLoggedOutUseCase = SetUserLoggedOutUseCase(userRepository)
        val factory = MainViewModelFactory(userLoggedOutUseCase)
        mainViewModel = ViewModelProvider(this, factory).get(MainViewModel::class.java)

    }

    fun askNotificationPermission() {
        // API 33+
        if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            requestNotificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }
}

