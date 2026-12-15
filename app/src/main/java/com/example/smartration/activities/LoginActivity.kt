package com.example.smartration.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.smartration.R
import com.google.firebase.firestore.FirebaseFirestore

class LoginActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var rationIdEdit: EditText
    private lateinit var passwordEdit: EditText
    private lateinit var loginBtn: Button
    private lateinit var ownerLoginBtn: Button
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        db = FirebaseFirestore.getInstance()
        rationIdEdit = findViewById(R.id.rationIdEdit)
        passwordEdit = findViewById(R.id.passwordEdit)
        loginBtn = findViewById(R.id.loginBtn)
        ownerLoginBtn = findViewById(R.id.ownerLoginBtn)
        progressBar = findViewById(R.id.progressBar)

        loginBtn.setOnClickListener {
            val rationId = rationIdEdit.text.toString().trim()
            val password = passwordEdit.text.toString().trim()
            
            if (rationId.isEmpty()) {
                Toast.makeText(this, "Please enter Ration Card Number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                Toast.makeText(this, "Please enter a Password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            handleLogin(rationId, password)
        }

        ownerLoginBtn.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }

    private fun handleLogin(id: String, pass: String) {
        progressBar.visibility = View.VISIBLE
        db.collection("ration_cards").document(id).get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    val existingPassword = document.getString("password")
                    
                    if (existingPassword == null) {
                        // First time login - set the password
                        db.collection("ration_cards").document(id)
                            .update("password", pass)
                            .addOnSuccessListener {
                                progressBar.visibility = View.GONE
                                Toast.makeText(this, "Password set successfully!", Toast.LENGTH_SHORT).show()
                                navigateToNext(id)
                            }
                            .addOnFailureListener { e ->
                                progressBar.visibility = View.GONE
                                Toast.makeText(this, "Failed to set password: ${e.message}", Toast.LENGTH_SHORT).show()
                            }
                    } else {
                        // Regular login - check password
                        progressBar.visibility = View.GONE
                        if (existingPassword == pass) {
                            navigateToNext(id)
                        } else {
                            Toast.makeText(this, "Incorrect Password", Toast.LENGTH_SHORT).show()
                        }
                    }
                } else {
                    progressBar.visibility = View.GONE
                    Toast.makeText(this, "Ration Card Number not found", Toast.LENGTH_SHORT).show()
                }
            }
            .addOnFailureListener { e ->
                progressBar.visibility = View.GONE
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
    
    private fun navigateToNext(id: String) {
        val intent = Intent(this, MemberActivity::class.java)
        intent.putExtra("RATION_ID", id)
        startActivity(intent)
        finish()
    }
}
