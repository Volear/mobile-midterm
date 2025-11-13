package com.example.midtermsabakvekvesqiri

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {
    private var productPrice = 0
    private var quantity = 1
    private lateinit var tvQuantity: TextView
    private lateinit var tvTotal: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)
        
        productPrice = intent.getIntExtra("PRODUCT_PRICE", 0)
        
        tvQuantity = findViewById(R.id.tvQuantity)
        tvTotal = findViewById(R.id.tvTotal)
        val btnIncrease = findViewById<Button>(R.id.btnIncrease)
        val btnDecrease = findViewById<Button>(R.id.btnDecrease)
        val btnPlaceOrder = findViewById<Button>(R.id.btnPlaceOrder)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        
        updateUI()
        
        btnIncrease.setOnClickListener {
            quantity++
            updateUI()
        }
        
        btnDecrease.setOnClickListener {
            if (quantity > 1) {
                quantity--
                updateUI()
            }
        }
        
        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java)
            startActivity(intent)
        }
        
        btnBack.setOnClickListener {
            finish()
        }
    }
    
    private fun updateUI() {
        tvQuantity.text = quantity.toString()
        val total = productPrice * quantity
        tvTotal.text = "Total: $$total"
    }
}