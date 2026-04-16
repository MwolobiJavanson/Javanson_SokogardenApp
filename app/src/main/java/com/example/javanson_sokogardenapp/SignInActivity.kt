package com.example.javanson_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here
        //view variables
        val emailEditText : EditText = findViewById(R.id.email)
        val passwordEditText : EditText = findViewById(R.id.password)
        val loginBtn : Button = findViewById(R.id.signin_btn)
        val signupTxt : TextView = findViewById(R.id.signup_txt)

        //go to sign up intent
        signupTxt.setOnClickListener {
            startActivity(Intent(applicationContext, SignUpActivity::class.java))
        }
        //end of signupTxt

        //handle login
        loginBtn.setOnClickListener {
            //api signin end point
            val api ="https://kmuturi.alwaysdata.net/api/signin"

            //create user data form
            val user_data = RequestParams()

            //retrieve text i.e email and password from the views
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

           if (email != "" && password != ""){
               //add the email and password to user data
               user_data.put("email",email)
               user_data.put("password",password)

               // send data to server using api helper
               val helper = ApiHelper(applicationContext)
               // call the login function and pass our data
               helper.post_login(api,user_data)
           }else{
               Toast.makeText(applicationContext,"Please fill out the form completely", Toast.LENGTH_SHORT).show()
           }
        }
    }
}