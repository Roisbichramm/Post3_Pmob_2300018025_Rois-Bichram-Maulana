package com.rois.post3_025

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rois.post3_025.HasilActivity.Companion.DATA_AGE
import com.rois.post3_025.HasilActivity.Companion.DATA_EMAIL
import com.rois.post3_025.HasilActivity.Companion.DATA_KELAMIN
import com.rois.post3_025.HasilActivity.Companion.DATA_NAMA
import com.rois.post3_025.HasilActivity.Companion.DATA_PASS
import com.rois.post3_025.HasilActivity.Companion.DATA_PASS2
import com.rois.post3_025.HasilActivity.Companion.DATA_USER
import com.rois.post3_025.databinding.ActivityMainBinding
import kotlin.toString

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    private var jenisKelamin = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.apply{
            btnSubmit.setOnClickListener {
                val nama = nama.text.toString()
                val username = username.text.toString()
                val age = age.text.toString()
                val email = email.text.toString()
                val password = inputpass.text.toString()
                val password2 = inputpass2.text.toString()
                if (rdb1.isChecked) {
                    jenisKelamin = "Laki-laki"
                } else if (rdb2.isChecked) {
                    jenisKelamin = "Perempuan"
                }
                if (password != password2) {
                    inputpass2.error = "Password tidak sama"
                    return@setOnClickListener
                }
                if (nama.isEmpty() || username.isEmpty() || age.isEmpty() ||
                    email.isEmpty() || password.isEmpty() || password2.isEmpty())
                {
                    btnSubmit.error = "Harap Isi Semua Formulir"
                    return@setOnClickListener
                }

                val intent = Intent(this@MainActivity, HasilActivity::class.java)
                    .putExtra(DATA_NAMA, nama)
                    .putExtra(DATA_USER, username)
                    .putExtra(DATA_AGE, age)
                    .putExtra(DATA_EMAIL, email)
                    .putExtra(DATA_PASS, password)
                    .putExtra(DATA_PASS2, password2)
                    .putExtra(DATA_KELAMIN, jenisKelamin)
                startActivity(intent)
            }
        }
    }
}