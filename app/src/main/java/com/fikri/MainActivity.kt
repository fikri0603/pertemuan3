package com.fikri.registrationform

import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import android.widget.RadioButton
import com.fikri.registrationform.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            if (validateForm()) {
                processRegistration()
            } else {
                Toast.makeText(this, "Mohon isi semua data dengan benar. 🚫", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun validateForm(): Boolean {
        val fullName = binding.etFullName.text.toString().trim()
        val username = binding.etUsername.text.toString().trim()
        val ageStr = binding.etAge.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()
        val confirmPassword = binding.etConfirmPassword.text.toString()

        // Reset error
        binding.etFullName.error = null
        binding.etUsername.error = null
        binding.etAge.error = null
        binding.etEmail.error = null
        binding.etPassword.error = null
        binding.etConfirmPassword.error = null

        var isValid = true

        // Validasi Tidak Boleh Kosong
        if (fullName.isEmpty()) { binding.etFullName.error = "Full Name wajib diisi!"; isValid = false }
        if (username.isEmpty()) { binding.etUsername.error = "Username wajib diisi!"; isValid = false }
        if (ageStr.isEmpty()) { binding.etAge.error = "Age wajib diisi!"; isValid = false }
        if (email.isEmpty()) { binding.etEmail.error = "Email wajib diisi!"; isValid = false }
        if (password.isEmpty()) { binding.etPassword.error = "Password wajib diisi!"; isValid = false }
        if (confirmPassword.isEmpty()) { binding.etConfirmPassword.error = "Confirm Password wajib diisi!"; isValid = false }
        if (binding.rgGender.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Harap pilih Gender!", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        if (!isValid) return false

        // Validasi Age
        val age = ageStr.toIntOrNull()
        if (age == null) {
            binding.etAge.error = "Age harus berupa angka!"
            isValid = false
        } else if (age <= 0 || age > 150) {
            binding.etAge.error = "Umur tidak valid!"
            isValid = false
        }

        if (!isValid) return false

        // Validasi Password
        if (password != confirmPassword) {
            binding.etPassword.error = "Password tidak cocok!"
            binding.etConfirmPassword.error = "Password tidak cocok! Perbaiki kembali."
            isValid = false
        }

        // Validasi format email sederhana
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.error = "Format email tidak valid!"
            isValid = false
        }

        return isValid
    }

    private fun processRegistration() {
        val fullName = binding.etFullName.text.toString().trim()
        val username = binding.etUsername.text.toString().trim()
        val age = binding.etAge.text.toString().trim().toInt()
        val email = binding.etEmail.text.toString().trim()

        val selectedId = binding.rgGender.checkedRadioButtonId
        val rbSelected: RadioButton = findViewById(selectedId)
        val gender = rbSelected.text.toString()

        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("fullName", fullName)
        intent.putExtra("username", username)
        intent.putExtra("age", age)
        intent.putExtra("email", email)
        intent.putExtra("gender", gender)
        startActivity(intent)
    }
}