package com.example.jsonp10

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("NAME")
        val email = intent.getStringExtra("EMAIL")
        val avatarUrl = intent.getStringExtra("AVATAR_URL")

        val tvName: TextView = findViewById(R.id.tvName)
        val tvEmail: TextView = findViewById(R.id.tvEmail)
        val ivAvatar: ImageView = findViewById(R.id.ivAvatar)

        tvName.text = name
        tvEmail.text = email

        Glide.with(this)
            .load(avatarUrl)
            .into(ivAvatar)
    }
}