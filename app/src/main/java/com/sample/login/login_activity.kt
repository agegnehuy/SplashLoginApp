package com.sample.login  // Make sure this matches your package name

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Make sure this matches your layout file exactly
        setContentView(R.layout.activity_login)
    }
}
