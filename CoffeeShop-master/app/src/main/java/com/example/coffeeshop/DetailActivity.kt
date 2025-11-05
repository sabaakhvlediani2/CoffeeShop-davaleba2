package com.example.coffeeshop

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class DetailActivity : AppCompatActivity() {

    private var selectedSize = "M"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("name") ?: "Caffe Mocha"
        val price = intent.getDoubleExtra("price", 4.53)

        // Views
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val detailTitle = findViewById<TextView>(R.id.detailTitle)
        val detailPrice = findViewById<TextView>(R.id.detailPrice)
        val sizeS = findViewById<Button>(R.id.size_s)
        val sizeM = findViewById<Button>(R.id.size_m)
        val sizeL = findViewById<Button>(R.id.size_l)
        val btnBuy = findViewById<Button>(R.id.btnBuy)

        // Set data
        detailTitle.text = name
        detailPrice.text = "$ ${"%.2f".format(price)}"

        // Back button
        btnBack.setOnClickListener {
            finish()
        }

        // Size selection
        sizeS.setOnClickListener { selectSize("S", sizeS, sizeM, sizeL) }
        sizeM.setOnClickListener { selectSize("M", sizeS, sizeM, sizeL) }
        sizeL.setOnClickListener { selectSize("L", sizeS, sizeM, sizeL) }

        // Initial selection
        selectSize("M", sizeS, sizeM, sizeL)

        // Buy button - Navigate to Order screen
        btnBuy.setOnClickListener {
            val intent = android.content.Intent(this, OrderActivity::class.java)
            intent.putExtra("name", name)
            intent.putExtra("price", price)
            startActivity(intent)
        }
    }

    private fun selectSize(size: String, sizeS: Button, sizeM: Button, sizeL: Button) {
        selectedSize = size

        // Reset all buttons
        val whiteColor = ContextCompat.getColor(this, R.color.white)
        val brownColor = ContextCompat.getColor(this, R.color.brown_primary)
        val textDark = ContextCompat.getColor(this, R.color.text_primary)

        sizeS.setBackgroundResource(android.R.drawable.dialog_holo_light_frame)
        sizeS.backgroundTintList = android.content.res.ColorStateList.valueOf(whiteColor)
        sizeS.setTextColor(textDark)

        sizeM.setBackgroundResource(android.R.drawable.dialog_holo_light_frame)
        sizeM.backgroundTintList = android.content.res.ColorStateList.valueOf(whiteColor)
        sizeM.setTextColor(textDark)

        sizeL.setBackgroundResource(android.R.drawable.dialog_holo_light_frame)
        sizeL.backgroundTintList = android.content.res.ColorStateList.valueOf(whiteColor)
        sizeL.setTextColor(textDark)

        // Highlight selected
        when (size) {
            "S" -> {
                sizeS.setBackgroundResource(R.drawable.rounded_button)
                sizeS.backgroundTintList = android.content.res.ColorStateList.valueOf(brownColor)
                sizeS.setTextColor(whiteColor)
            }
            "M" -> {
                sizeM.setBackgroundResource(R.drawable.rounded_button)
                sizeM.backgroundTintList = android.content.res.ColorStateList.valueOf(brownColor)
                sizeM.setTextColor(whiteColor)
            }
            "L" -> {
                sizeL.setBackgroundResource(R.drawable.rounded_button)
                sizeL.backgroundTintList = android.content.res.ColorStateList.valueOf(brownColor)
                sizeL.setTextColor(whiteColor)
            }
        }
    }
}