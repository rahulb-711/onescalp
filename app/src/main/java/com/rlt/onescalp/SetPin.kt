package com.rlt.onescalp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import com.rlt.onescalp.databinding.ActivitySetPinBinding
import com.rlt.onescalp.controls.CEditText

class SetPin : AppCompatActivity() {

    private lateinit var binding: ActivitySetPinBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySetPinBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.layoutHeader.txtHeaderTitle.text = "Set PIN for easy access"

        setupPinForwarding()

        binding.btnSetPin.setOnClickListener {
            val intent = Intent(this, AccountPINset::class.java)
            startActivity(intent)
        }
    }

    private fun setupPinForwarding() {
        // Link Box 1 to Box 2
        addAutoMoveListener(binding.setPin1, binding.setPin2)
        // Link Box 2 to Box 3
        addAutoMoveListener(binding.setPin2, binding.setPin3)
        // Link Box 3 to Box 4
        addAutoMoveListener(binding.setPin3, binding.setPin4)
        // Box 4 is the last one
        addAutoMoveListener(binding.setPin4, null)
    }

    private fun addAutoMoveListener(current: CEditText, next: CEditText?) {
        current.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // If 1 digit is entered, move focus to next box
                if (s?.length == 1) {
                    next?.requestFocus()
                }
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }
}