package com.example.mygymbuddy.sopremom

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class nogesopremom : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.nogesopremom)

        val squatswithweights=findViewById<Button>(R.id.squatswithweights)
        val lungeswithweights=findViewById<Button>(R.id.lungeswithweights)
        val legpress=findViewById<Button>(R.id.legpress)
        val lyinglegcurls=findViewById<Button>(R.id.lyinglegcurls)
        val calfraiseswithweights=findViewById<Button>(R.id.calfraiseswithweights)
        val deadlifts=findViewById<Button>(R.id.deadlifts)

        squatswithweights.setOnClickListener {
            val intent1=Intent(this,com.example.mygymbuddy.vjezbe.squatswithweights::class.java)
            startActivity(intent1)
        }
        lungeswithweights.setOnClickListener {
            val intent2=Intent(this,com.example.mygymbuddy.vjezbe.lungeswithweights::class.java)
            startActivity(intent2)
        }
        legpress.setOnClickListener {
            val intent3=Intent(this,com.example.mygymbuddy.vjezbe.legpress::class.java)
            startActivity(intent3)
        }
        lyinglegcurls.setOnClickListener {
            val intent4=Intent(this,com.example.mygymbuddy.vjezbe.lyinglegcurls::class.java)
            startActivity(intent4)
        }
        calfraiseswithweights.setOnClickListener {
            val intent5=Intent(this,com.example.mygymbuddy.vjezbe.calfraiseswithweights::class.java)
            startActivity(intent5)
        }
        deadlifts.setOnClickListener {
            val intent6=Intent(this,com.example.mygymbuddy.vjezbe.deadlifts::class.java)
            startActivity(intent6)
        }
    }
}