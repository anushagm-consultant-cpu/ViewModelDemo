package com.example.viewmodeldemo

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.observe

class MainActivity : AppCompatActivity() {

    private  val myViewModel: ViewModelClass by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mytext = findViewById<TextView>(R.id.tvnumber)
        val btngenerate = findViewById<Button>(R.id.mybtn)


        myViewModel.myRandomNum.observe(this){ number ->
         mytext.text = number
            }


        //button action
        btngenerate.setOnClickListener{
          myViewModel.createNum()
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)


            insets
        }
    }
}