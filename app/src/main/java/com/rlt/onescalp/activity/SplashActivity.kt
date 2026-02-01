package com.rlt.onescalp.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.rlt.onescalp.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)


        // Professional 2-second delay using Coroutines
        lifecycleScope.launch {
            delay(3000) // 2000 milliseconds = 2 seconds

            // Navigate to Sign_up1
            val intent = Intent(this@SplashActivity, SignUpActivity::class.java)
            startActivity(intent)

            // Close Splash Activity so the user can't go back to it
            finish()
        }
    }
}