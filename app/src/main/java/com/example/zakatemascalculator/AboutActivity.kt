package com.example.zakatemascalculator

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        val tvGithubUrl = findViewById<TextView>(R.id.tvGithubUrl)

        // Logik menjadikan URL boleh diklik ke browser/pelayar web
        tvGithubUrl.setOnClickListener {
            val url = tvGithubUrl.text.toString()
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}