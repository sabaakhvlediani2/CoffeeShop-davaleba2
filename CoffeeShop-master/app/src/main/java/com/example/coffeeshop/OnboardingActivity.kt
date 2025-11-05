package com.example.coffeeshop

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.coffeeshop.databinding.ActivityOnboardingBinding

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnGetStarted.setOnClickListener {
            // Navigate to DetailActivity with default coffee data
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("name", "Caffe Mocha")
            intent.putExtra("price", 4.53)
            startActivity(intent)
            finish()
        }
    }
}
