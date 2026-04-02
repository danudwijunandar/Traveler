package com.example.travelical

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.travelical.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

//        Buat logika ketika user meng klik button create
        binding.btnCreate.setOnClickListener {
//        buat variable untuk menampung data user dan diubah ke string
            val username = binding.etUsername.text.toString()
            val password = binding.etPassword.text.toString()
            val email = binding.etEmail.text.toString()
            val fullname = binding.etFullname.text.toString()
            val address = binding.etAddres.text.toString()

//            buat logika ketika user tidak mengisi semua field nya
            if (username.isEmpty() && password.isEmpty() && email.isEmpty() && fullname.isEmpty() && address.isEmpty()){
                Toast.makeText(this, "All fields must be filled in", Toast.LENGTH_SHORT).show()
            } else {
                val intent =  Intent(this, LoginActivity::class.java)
//                mengirim data dari RegisterActivity ke LoginActivity
                intent.putExtra("USERNAME",username)
                intent.putExtra("PASSWORD",password)
                intent.putExtra("EMAIL",email)
                intent.putExtra("FULLNAME",fullname)
                startActivity(intent)
                finish()
            }
        }

    }
}