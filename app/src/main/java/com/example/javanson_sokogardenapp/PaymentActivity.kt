package com.example.javanson_sokogardenapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.javanson_sokogardenapp.R.id.mpesa_txt
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here

        //find views
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val  productDescTxt : TextView = findViewById(R.id.product_description)
        val productImageView : ImageView = findViewById(R.id.product_image)
        val productCostTxt : TextView = findViewById(R.id.Product_cost)

        //retrieve product information passed inside intent
        val productName = intent.getStringExtra("product_name")
        val productDesc = intent.getStringExtra("product_description")
        val productImge = intent.getStringExtra("product_image")
        val productCost = intent.getIntExtra("product_cost",0)
        val productId = intent.getIntExtra("product_id",0)

        //put the data inside the corresponding views
        productNameTxt.text = productName
        productDescTxt.text = productDesc
        productNameTxt.text = productName
        productCostTxt.text = "Ksh $productCost"

        val imgUrl = "https://kmuturi.alwaysdata.net/static/images/$productImge"

        //use glide library
        Glide.with(applicationContext)
            .load(imgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImageView)

        //handle mpesa payment

        //find views
        val phoneEditText : EditText = findViewById(mpesa_txt)
        val payNowBtn : Button =findViewById(R.id.pay_btn)

        //pay now onclick listener
        payNowBtn.setOnClickListener {
            //define data
            val data = RequestParams()

            //retrieve data
            val phone= phoneEditText.text.toString()
            if (phone == "" || phone.length <10){
                Toast.makeText(applicationContext,"Enter a valid number", Toast.LENGTH_SHORT).show()
            }else {
                //add data to the data variable
                data.put("phone",phone)
                data.put("amount",productCost)

                //define api make payment end point
                val api = "https://kmuturi.alwaysdata.net/api/mpesa_payment"
                //get helper to make request
                val helper = ApiHelper(applicationContext)
                helper.post(api,data)

            }
        }


    }
}