package com.example.travelical

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.travelical.databinding.ActivityLoginBinding
import kotlin.toString

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        //buat logika ketika user belum punya akun maka akan diarahkan ke RegisterActivity
        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        //mengambil data dari RegisterActivity
        val usernameTersimpan =intent.getStringExtra("USERNAME")
        val passwordTersimpan = intent.getStringExtra("PASSWORD")
        val emailTersimpan = intent.getStringExtra("EMAIL")
        val fullnameTersimpan = intent.getStringExtra("FULLNAME")

        //Buat logika ketika button login diklik
        binding.btnLogin.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            val username = binding.etUsername.text.toString()
            val password = binding.etPassword.text.toString()

            intent.putExtra("USERNAME",usernameTersimpan)
            intent.putExtra("EMAIL",emailTersimpan)

//            buat logika ketika user tidak mengisi atau salah isi
            if (username.isEmpty()){
                binding.tilUsername.error = "username cannot be empty"
            } else if (password.isEmpty()){
                binding.tilUsername.error = "password cannot be empty"
            } else if (username != usernameTersimpan){
                binding.tilUsername.error = "username is wrong"
            } else if (password != passwordTersimpan){
                binding.tilPassword.error = "password is wrong"
            } else {
                startActivity(intent)
                finish()
            }
        }


    }
}