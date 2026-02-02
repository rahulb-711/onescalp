package com.rlt.onescalp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rlt.onescalp.databinding.ActivitySetPasswordBinding
import kotlin.jvm.java

class SetPassword : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lateinit var binding: ActivitySetPasswordBinding
        binding = ActivitySetPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.layoutHeader.txtHeaderTitle.text = "Set Password"
        binding.btnNext.setOnClickListener {
            val intent = Intent(this, AccountuccessfullyCreated::class.java)
            startActivity(intent)

        }
    }
}