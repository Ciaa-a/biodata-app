package com.example.biodataapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ini buat ngambil view dari layout
        val imgProfile = findViewById<ImageView>(R.id.imgProfile)
        val tvName = findViewById<TextView>(R.id.tvName)
        val tvMajor = findViewById<TextView>(R.id.tvMajor)
        val tvPhone = findViewById<TextView>(R.id.tvPhone)
        val tvDesc = findViewById<TextView>(R.id.tvDesc)

        // isi datanya
        tvName.text = "Alicia Gracia"
        tvMajor.text = "Computer Science"
        tvPhone.text = "082245481515"
        tvDesc.text = "Student at Binus University"

        // buat foto
        imgProfile.setImageResource(R.drawable.profile)
    }
}



//package com.example.biodataapp
//
//import androidx.appcompat.app.AppCompatActivity
//import android.os.Bundle
//
//class MainActivity : AppCompatActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_main)
//    }
//}