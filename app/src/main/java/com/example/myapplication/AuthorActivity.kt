package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityAuthorBinding

class AuthorActivity : AppCompatActivity() {

    // ViewBinding (backing property)
    private lateinit var binding: ActivityAuthorBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Назад → finish() возвращает на главный экран
        binding.btnBack.setOnClickListener { finish() }
    }
}