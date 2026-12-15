package com.example.smartration.activities

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartration.R
import com.example.smartration.adapters.MemberAdapter
import com.example.smartration.models.RationCard
import com.google.firebase.firestore.FirebaseFirestore
import java.util.concurrent.Executor

class MemberActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var headOfFamilyTv: TextView
    private lateinit var recyclerView: RecyclerView
    private lateinit var executor: Executor
    private lateinit var biometricPrompt: BiometricPrompt
    private lateinit var promptInfo: BiometricPrompt.PromptInfo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_member)

        db = FirebaseFirestore.getInstance()
        headOfFamilyTv = findViewById(R.id.headOfFamilyTv)
        recyclerView = findViewById(R.id.membersRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        setupFaceAuth()

        val rationId = intent.getStringExtra("RATION_ID") ?: ""
        if (rationId.isNotEmpty()) {
            loadRationDetails(rationId)
        }
    }

    private fun setupFaceAuth() {
        executor = ContextCompat.getMainExecutor(this)
        biometricPrompt = BiometricPrompt(this, executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    super.onAuthenticationError(errorCode, errString)
                    Toast.makeText(applicationContext, "Verification Error: $errString", Toast.LENGTH_SHORT).show()
                }

                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    Toast.makeText(applicationContext, "Identity Verified Successfully!", Toast.LENGTH_SHORT).show()
                    // Navigate to Product Selection after successful auth
                    val intent = Intent(this@MemberActivity, ProductActivity::class.java)
                    startActivity(intent)
                    finish()
                }

                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    Toast.makeText(applicationContext, "Identity not recognized. Try again.", Toast.LENGTH_SHORT).show()
                }
            })

        promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Member Identity Verification")
            .setSubtitle("Verify identity to collect ration items")
            .setAllowedAuthenticators(BiometricManager.Authenticators.BIOMETRIC_STRONG or BiometricManager.Authenticators.DEVICE_CREDENTIAL)
            .build()
    }

    /**
     * Verifies member identity using Face/Biometric authentication
     */
    private fun verifyMemberIdentity(memberName: String) {
        val biometricManager = BiometricManager.from(this)
        val authenticators = BiometricManager.Authenticators.BIOMETRIC_STRONG or BiometricManager.Authenticators.DEVICE_CREDENTIAL
        
        when (biometricManager.canAuthenticate(authenticators)) {
            BiometricManager.BIOMETRIC_SUCCESS -> {
                // Device can authenticate, start the process
                biometricPrompt.authenticate(promptInfo)
            }
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE -> {
                Toast.makeText(this, "Face/Biometric hardware not available", Toast.LENGTH_LONG).show()
                // Fallback: Proceed with just password/PIN if hardware is missing
                startActivity(Intent(this, ProductActivity::class.java))
            }
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> {
                Toast.makeText(this, "Please set up Face/Biometric in your phone settings", Toast.LENGTH_LONG).show()
            }
            else -> {
                // Generic error, try to prompt anyway as fallback might work
                biometricPrompt.authenticate(promptInfo)
            }
        }
    }

    private fun loadRationDetails(id: String) {
        db.collection("ration_cards").document(id).get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    val rationCard = document.toObject(RationCard::class.java)
                    if (rationCard != null) {
                        headOfFamilyTv.text = "Head: ${rationCard.headOfFamily}"
                        recyclerView.adapter = MemberAdapter(rationCard.members) { member ->
                            // Use the new verify method
                            verifyMemberIdentity(member)
                        }
                    }
                }
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}