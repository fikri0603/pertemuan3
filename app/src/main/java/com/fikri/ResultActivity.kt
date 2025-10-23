package com.fikri.registrationform

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.fikri.registrationform.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari intent
        val fullName = intent.getStringExtra("fullName") ?: "-"
        val username = intent.getStringExtra("username") ?: "-"
        val age = intent.getIntExtra("age", 0)
        val email = intent.getStringExtra("email") ?: "-"
        val gender = intent.getStringExtra("gender") ?: "-"

        // Tampilkan data menggunakan format "Label: Nilai"
        // TextView di layout (activity_result.xml) sudah disetel textStyle="bold"

        binding.tvFullName.text = "Full Name: $fullName"
        binding.tvUsername.text = "Username: $username"
        binding.tvAge.text = "Age: $age"
        binding.tvEmail.text = "Email: $email"
        binding.tvGender.text = "Gender: $gender"
    }
}