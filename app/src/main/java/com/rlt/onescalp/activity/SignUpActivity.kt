package com.rlt.onescalp.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rlt.onescalp.databinding.ActivitySignUp1Binding

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lateinit var binding: ActivitySignUp1Binding
        binding = ActivitySignUp1Binding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnEmail.setOnClickListener {
            val intent = Intent(this, CreateYourAccount::class.java)
            startActivity(intent)

        }
    }
}