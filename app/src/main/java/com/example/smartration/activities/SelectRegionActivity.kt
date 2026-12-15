package com.example.smartration.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.smartration.R

class SelectRegionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_select_region)

        val stateSpinner: Spinner = findViewById(R.id.stateSpinner)
        val languageSpinner: Spinner = findViewById(R.id.languageSpinner)
        val continueBtn: Button = findViewById(R.id.continueBtn)

        val states = arrayOf("Tamil Nadu", "Kerala", "Karnataka", "Andhra Pradesh")
        val languages = arrayOf("English", "Tamil", "Malayalam", "Kannada", "Telugu")

        stateSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, states)
        languageSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, languages)

        continueBtn.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            // Optionally pass selection via intent
            intent.putExtra("SELECTED_STATE", stateSpinner.selectedItem.toString())
            intent.putExtra("SELECTED_LANGUAGE", languageSpinner.selectedItem.toString())
            startActivity(intent)
            finish()
        }
    }
}