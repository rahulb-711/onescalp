package com.rlt.onescalp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rlt.onescalp.databinding.ActivityAccountVerificationBinding

class AccountVerification : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lateinit var binding: ActivityAccountVerificationBinding
        binding = ActivityAccountVerificationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.layoutHeader.txtHeaderTitle.text = "Account Verification"
        binding.btnProceed.setOnClickListener {
            val intent = Intent(this, SetPassword::class.java)
            startActivity(intent)
        }


    }
}