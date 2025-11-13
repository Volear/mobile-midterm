package com.example.midtermsabakvekvesqiri

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {
    private val productPrice = 120
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)
        
        val addToCartButton = findViewById<Button>(R.id.btnAddToCart)
        addToCartButton.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra("PRODUCT_PRICE", productPrice)
            startActivity(intent)
        }
    }
}