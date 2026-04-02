package com.example.travelical

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        //Buat handler untuk menunda perpindahan ke MainActivity
        Handler(Looper.getMainLooper()).postDelayed({
//            buat inten untuk berpindah ke MainActivity
            startActivity(Intent(this, LoginActivity::class.java))
//            Tutup Splashactivity agar tidak kembali ke sini
            finish()
        },7000)//jeda 2000 maka 2 detik

    }
}