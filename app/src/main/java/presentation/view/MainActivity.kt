package presentation.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.demoapplication.util.SharedPreferencesHelper
import com.example.songcatalogueapp.databinding.ActivityAuthBinding
import com.example.songcatalogueapp.databinding.MainPageBinding

class MainActivity : AppCompatActivity() {

    private var _binding: MainPageBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedPrefs: SharedPreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        _binding = MainPageBinding.inflate(layoutInflater)
        sharedPrefs = SharedPreferencesHelper(this)
        enableEdgeToEdge()
        setContentView(binding.root)
    }
}

