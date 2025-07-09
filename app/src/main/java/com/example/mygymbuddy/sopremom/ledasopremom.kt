package com.example.mygymbuddy.sopremom

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class ledasopremom : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.ledasopremom)

        val dumbbellshrugs=findViewById<Button>(R.id.dumbbellshrugs)
        val shoulderpress=findViewById<Button>(R.id.shoulderpress)
        val tricepdumbbellextensions=findViewById<Button>(R.id.tricepdumbbellextensions)
        val lateralraises=findViewById<Button>(R.id.lateralraises)
        val deadlifts=findViewById<Button>(R.id.deadlifts)
        val pullups=findViewById<Button>(R.id.pullups)

        dumbbellshrugs.setOnClickListener {
            val intent1=Intent(this,com.example.mygymbuddy.vjezbe.dumbbellshrugs::class.java)
            startActivity(intent1)
        }
        shoulderpress.setOnClickListener {
            val intent2=Intent(this,com.example.mygymbuddy.vjezbe.shoulderpress::class.java)
            startActivity(intent2)
        }
        tricepdumbbellextensions.setOnClickListener {
            val intent3=Intent(this,com.example.mygymbuddy.vjezbe.tricepdumbbellextensions::class.java)
            startActivity(intent3)
        }
        lateralraises.setOnClickListener {
            val intent4=Intent(this,com.example.mygymbuddy.vjezbe.lateralraises::class.java)
            startActivity(intent4)
        }
        deadlifts.setOnClickListener {
            val intent5=Intent(this,com.example.mygymbuddy.vjezbe.deadlifts::class.java)
            startActivity(intent5)
        }
        pullups.setOnClickListener {
            val intent6=Intent(this,com.example.mygymbuddy.vjezbe.pullups::class.java)
            startActivity(intent6)
        }
    }
}