package com.rlt.onescalp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rlt.onescalp.databinding.ActivityAccountuccessfullyCreatedBinding

class AccountuccessfullyCreated : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lateinit var binding: ActivityAccountuccessfullyCreatedBinding
        binding = ActivityAccountuccessfullyCreatedBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnDone.setOnClickListener {
            val intent = Intent(this, SetPin::class.java)
            startActivity(intent)
        }


    }
}