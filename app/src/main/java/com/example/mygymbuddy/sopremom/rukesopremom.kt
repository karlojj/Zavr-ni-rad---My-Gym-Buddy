package com.example.mygymbuddy.sopremom

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class rukesopremom : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.rukesopremom)

        val dumbbellcurl=findViewById<Button>(R.id.dumbbellcurl)
        val chestpress=findViewById<Button>(R.id.chestpress)
        val pullups=findViewById<Button>(R.id.pullups)
        val tricepdumbbellextensions=findViewById<Button>(R.id.tricepdumbbellextensions)
        val dumbbellhammercurl=findViewById<Button>(R.id.dumbbellhammercurl)
        val ropepushdowns=findViewById<Button>(R.id.ropepushdowns)

        dumbbellcurl.setOnClickListener {
            val intent1=Intent(this,com.example.mygymbuddy.vjezbe.dumbbellcurl::class.java)
            startActivity(intent1)
        }
        chestpress.setOnClickListener {
            val intent2=Intent(this,com.example.mygymbuddy.vjezbe.chestpress::class.java)
            startActivity(intent2)
        }
        pullups.setOnClickListener {
            val intent3=Intent(this,com.example.mygymbuddy.vjezbe.pullups::class.java)
            startActivity(intent3)
        }
        tricepdumbbellextensions.setOnClickListener {
            val intent4=Intent(this,com.example.mygymbuddy.vjezbe.tricepdumbbellextensions::class.java)
            startActivity(intent4)
        }
        dumbbellhammercurl.setOnClickListener {
            val intent5=Intent(this,com.example.mygymbuddy.vjezbe.dumbbellhammercurl::class.java)
            startActivity(intent5)
        }
        ropepushdowns.setOnClickListener {
            val intent6=Intent(this,com.example.mygymbuddy.vjezbe.ropepushdowns::class.java)
            startActivity(intent6)
        }
    }
}