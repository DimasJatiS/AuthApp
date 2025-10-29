package com.example.authapp

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.InputBinding
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.authapp.databinding.ActivityLoginBinding

class LoginActivity: AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PrefManager.getInstance(this)

        with(binding) {
            btnLogin.setOnClickListener {
                val inputUsername = edtUsername.text.toString()
                val inputPassword = edtPassword.text.toString()
                val savedUsername = prefManager.getUsername()
                val savedPassword = prefManager.getPassword()

                when {
                    inputUsername.isEmpty() || inputPassword.isEmpty() -> {
                        Toast.makeText(this@LoginActivity, "Mohon isi semua data", Toast.LENGTH_SHORT).show()
                    }

                    savedUsername.isEmpty() || savedPassword.isEmpty() -> {
                        Toast.makeText(this@LoginActivity, "User belum terdaftar", Toast.LENGTH_SHORT).show()
                    }

                    inputUsername == savedUsername && inputPassword == savedPassword -> {
                        prefManager.setLoggedIn(true)
                        Toast.makeText(this@LoginActivity, "Login berhasil", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                        finish()
                    }

                    else -> {
                        Toast.makeText(this@LoginActivity, "Username atau password salah", Toast.LENGTH_SHORT).show()
                    }
                }
            }

            txtRegister.setOnClickListener {
                startActivity(Intent(
                    this@LoginActivity,
                    RegisterActivity::class.java))
            }
        }
    }

    private fun isValidUsernamePassword(): Boolean {
        val username = prefManager.getUsername()
        val password = prefManager.getPassword()
        val inputUsername = binding.edtUsername.text.toString()
        val inputPassword = binding.edtPassword.text.toString()

        return username == inputUsername && password == inputPassword
    }

    private fun checkLoginStatus() {
        val isLoggedIn = prefManager.isLoggedIn()
        if (isLoggedIn) {
            Toast.makeText(
                this@LoginActivity,
                "Login berhasil",
                Toast.LENGTH_SHORT
            ).show()
            startActivity(
                Intent(
                    this@LoginActivity,
                    MainActivity::class.java
                )
            )
            finish()
        } else {
            Toast.makeText(
                this@LoginActivity,
                "Login gagal",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}