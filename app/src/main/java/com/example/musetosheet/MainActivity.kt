package com.example.musetosheet

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // 1. Set up the modern File Picker
    private val selectAudioLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        if (uri != null) {
            // A file was successfully picked!
            tvStatus.text = "Ready to process: \n$uri"
        } else {
            // The user closed the file manager without picking anything
            tvStatus.text = "No file selected"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 2. Connect your XML UI to Kotlin
        val btnSelectAudio = findViewById<Button>(R.id.btnSelectAudio)

        // 3. Listen for the button click
        btnSelectAudio.setOnClickListener {
            // Launch the file manager, filtering specifically for audio files
            selectAudioLauncher.launch("audio/*")
        }
    }
}