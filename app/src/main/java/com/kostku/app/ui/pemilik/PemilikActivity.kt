package com.kostku.app.ui.pemilik

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.kostku.app.R
import com.kostku.app.databinding.ActivityPemilikBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PemilikActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPemilikBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPemilikBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment_pemilik) as NavHostFragment
        navController = navHostFragment.navController

        binding.bottomNavPemilik.setupWithNavController(navController)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.pemilikChatDetailFragment,
                R.id.kelolKamarFormFragment -> {
                    binding.bottomNavPemilik.animate()
                        .translationY(binding.bottomNavPemilik.height.toFloat())
                        .setDuration(200).start()
                }
                else -> {
                    binding.bottomNavPemilik.animate()
                        .translationY(0f)
                        .setDuration(200).start()
                }
            }
        }
    }
}
