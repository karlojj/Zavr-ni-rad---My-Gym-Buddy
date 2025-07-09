package com.example.mygymbuddy.bezopreme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class nogebezopreme : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.nogebezopreme)

        val squats=findViewById<Button>(R.id.squats)
        val sumosquats=findViewById<Button>(R.id.sumosquats)
        val bulgariansplits=findViewById<Button>(R.id.bulgariansquats)
        val lunges=findViewById<Button>(R.id.lunges)
        val calfraises=findViewById<Button>(R.id.calfraises)
        val climbers=findViewById<Button>(R.id.climbers)

        squats.setOnClickListener {
            val intent1 = Intent(this,com.example.mygymbuddy.vjezbe.squats::class.java)
            startActivity(intent1)
        }
        sumosquats.setOnClickListener {
            val intent2 = Intent(this,com.example.mygymbuddy.vjezbe.sumosquats::class.java)
            startActivity(intent2)
        }
        bulgariansplits.setOnClickListener {
            val intent3 = Intent(this,com.example.mygymbuddy.vjezbe.bulgariansplits::class.java)
            startActivity(intent3)
        }
        lunges.setOnClickListener {
            val intent4 = Intent(this,com.example.mygymbuddy.vjezbe.lunges::class.java)
            startActivity(intent4)
        }
        calfraises.setOnClickListener {
            val intent5 = Intent(this,com.example.mygymbuddy.vjezbe.calfraises::class.java)
            startActivity(intent5)
        }
        climbers.setOnClickListener {
            val intent6 = Intent(this,com.example.mygymbuddy.vjezbe.climbers::class.java)
            startActivity(intent6)
        }
    }
}