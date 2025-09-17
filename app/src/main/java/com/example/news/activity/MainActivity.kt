package com.example.news.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.news100.R
import com.example.news100.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}