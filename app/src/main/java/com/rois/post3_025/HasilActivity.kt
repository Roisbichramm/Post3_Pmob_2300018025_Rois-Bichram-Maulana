package com.rois.post3_025

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rois.post3_025.databinding.ActivityHasilBinding

class HasilActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHasilBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHasilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USER)
        val age = intent.getStringExtra(DATA_AGE)
        val email = intent.getStringExtra(DATA_EMAIL)
        val pass = intent.getStringExtra(DATA_PASS)
        val pass2 = intent.getStringExtra(DATA_PASS2)
        val kelamin = intent.getStringExtra(DATA_KELAMIN)

        binding.apply {
            tampilNama.text = nama
            tampilUser.text = username
            tampilAge.text = age
            tampilEmail.text = email
//            tampilPass.text = pass
//            tampilPass.text = pass2
            tampilJenisKelamin.text = kelamin
        }

    }
    companion object{
        const val DATA_NAMA = "data_nama"
        const val DATA_USER = "data_username"
        const val DATA_AGE = "data_age"
        const val DATA_EMAIL = "data_email"
        const val DATA_PASS = "data_pass"
        const val DATA_PASS2 = "data_pass2"
        const val DATA_KELAMIN = "data_kelamin"
    }
}
