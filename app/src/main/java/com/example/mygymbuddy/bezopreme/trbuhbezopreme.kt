package com.example.mygymbuddy.bezopreme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class trbuhbezopreme : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.trbuhbezopreme)

        val situps=findViewById<Button>(R.id.situps)
        val bicyclecrunches=findViewById<Button>(R.id.bicyclecrunches)
        val legraises=findViewById<Button>(R.id.legraises)
        val plank=findViewById<Button>(R.id.plank)
        val russiantwists=findViewById<Button>(R.id.russiantwists)
        val reversecrunches=findViewById<Button>(R.id.reversecrunches)

        situps.setOnClickListener {
            val intent1=Intent(this,com.example.mygymbuddy.vjezbe.situps::class.java)
            startActivity(intent1)
        }
        bicyclecrunches.setOnClickListener {
            val intent2=Intent(this,com.example.mygymbuddy.vjezbe.bicyclecrunches::class.java)
            startActivity(intent2)
        }
        legraises.setOnClickListener {
            val intent3=Intent(this,com.example.mygymbuddy.vjezbe.legraises::class.java)
            startActivity(intent3)
        }
        plank.setOnClickListener {
            val intent4=Intent(this,com.example.mygymbuddy.vjezbe.plank::class.java)
            startActivity(intent4)
        }
        russiantwists.setOnClickListener {
            val intent5=Intent(this,com.example.mygymbuddy.vjezbe.russiantwists::class.java)
            startActivity(intent5)
        }
        reversecrunches.setOnClickListener {
            val intent6=Intent(this,com.example.mygymbuddy.vjezbe.reversecrunches::class.java)
            startActivity(intent6)
        }
    }
}