package com.example.coffeeshop

import android.graphics.Paint
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class OrderActivity : AppCompatActivity() {

    private var quantity = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val name = intent.getStringExtra("name") ?: "Caffe Mocha"
        val price = intent.getDoubleExtra("price", 4.53)

        // Views
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnDeliver = findViewById<Button>(R.id.btnDeliver)
        val btnPickUp = findViewById<Button>(R.id.btnPickUp)
        val btnMinus = findViewById<ImageView>(R.id.btnMinus)
        val btnPlus = findViewById<ImageView>(R.id.btnPlus)
        val tvQuantity = findViewById<TextView>(R.id.tvQuantity)
        val tvOriginalPrice = findViewById<TextView>(R.id.tvOriginalPrice)
        val btnOrder = findViewById<Button>(R.id.btnOrder)

        // Add strikethrough to original price
        tvOriginalPrice.paintFlags = tvOriginalPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG

        // Back button
        btnBack.setOnClickListener {
            finish()
        }

        // Delivery type toggle
        btnDeliver.setOnClickListener {
            selectDeliveryType(true, btnDeliver, btnPickUp)
        }

        btnPickUp.setOnClickListener {
            selectDeliveryType(false, btnDeliver, btnPickUp)
        }

        // Quantity controls
        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                tvQuantity.text = quantity.toString()
            }
        }

        btnPlus.setOnClickListener {
            quantity++
            tvQuantity.text = quantity.toString()
        }

        // Order button
        btnOrder.setOnClickListener {
            Toast.makeText(this, "Order placed: $quantity x $name", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun selectDeliveryType(isDeliver: Boolean, btnDeliver: Button, btnPickUp: Button) {
        val whiteColor = ContextCompat.getColor(this, R.color.white)
        val brownColor = ContextCompat.getColor(this, R.color.brown_primary)
        val textDark = ContextCompat.getColor(this, R.color.text_primary)

        if (isDeliver) {
            btnDeliver.setBackgroundResource(R.drawable.rounded_button)
            btnDeliver.setTextColor(whiteColor)

            btnPickUp.setBackgroundResource(android.R.color.transparent)
            btnPickUp.setTextColor(textDark)
        } else {
            btnPickUp.setBackgroundResource(R.drawable.rounded_button)
            btnPickUp.setTextColor(whiteColor)

            btnDeliver.setBackgroundResource(android.R.color.transparent)
            btnDeliver.setTextColor(textDark)
        }
    }
}