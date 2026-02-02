package com.rlt.onescalp.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.rlt.onescalp.AccountVerification
import com.rlt.onescalp.R
import com.rlt.onescalp.databinding.ActivityCreateYourAccountBinding
import com.rlt.onescalp.databinding.ActivitySignUp1Binding
import kotlin.jvm.java

class CreateYourAccount : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lateinit var binding: ActivityCreateYourAccountBinding
        binding = ActivityCreateYourAccountBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.layoutHeader.txtHeaderTitle.text = "Create Your Account"

binding.btnProceed.setOnClickListener {
val intent = Intent(this, AccountVerification::class.java)
startActivity(intent)}
    }
}