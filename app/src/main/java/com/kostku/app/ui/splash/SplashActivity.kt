package com.kostku.app.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.kostku.app.ui.MainActivity
import com.kostku.app.ui.auth.AuthActivity
import com.kostku.app.ui.pemilik.PemilikActivity
import com.kostku.app.util.SessionManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@SuppressLint("CustomSplashScreen")
@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {

    @Inject
    lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        // Keep splash visible while we check auth
        var keepSplash = true
        splashScreen.setKeepOnScreenCondition { keepSplash }

        lifecycleScope.launch {
            delay(1500) // Min display time

            val destination = when {
                !sessionManager.isLoggedIn() -> AuthActivity::class.java
                sessionManager.getRole() == "pemilik" -> PemilikActivity::class.java
                else -> MainActivity::class.java
            }

            startActivity(Intent(this@SplashActivity, destination))
            finish()
            keepSplash = false
        }
    }
}
