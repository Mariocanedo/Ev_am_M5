package com.example.ev_am_m5

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ev_am_m5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {



    private lateinit var binging : ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {


         super.onCreate(savedInstanceState)
         binging = ActivityMainBinding.inflate(layoutInflater)
         setContentView(binging.root)

    }
}