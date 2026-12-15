package com.example.smartration

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.smartration.activities.LoginActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val auth = FirebaseAuth.getInstance()
        if (auth.currentUser == null) {
            startActivity(Intent(this, LoginActivity::class.java))
        } else {
            // Redirect to HomeActivity if already logged in
            // Assuming HomeActivity is your main landing page
            val intent = Intent(this, com.example.smartration.activities.HomeActivity::class.java)
            startActivity(intent)
        }
        finish()
    }
}
