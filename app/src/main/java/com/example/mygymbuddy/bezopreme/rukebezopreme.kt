package com.example.mygymbuddy.bezopreme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class rukebezopreme : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.rukebezopreme)

        val pseudopushups=findViewById<Button>(R.id.pseudopushups)
        val diamondpushups=findViewById<Button>(R.id.diamondpushups)
        val tricepdips=findViewById<Button>(R.id.tricepdips)
        val tricepextensions=findViewById<Button>(R.id.tricepextensions)
        val shouldertaps=findViewById<Button>(R.id.shouldertaps)
        val elevatedskullcrushers=findViewById<Button>(R.id.elevatedskullcrushers)

        pseudopushups.setOnClickListener {
            val intent1=Intent(this,com.example.mygymbuddy.vjezbe.pseudopushups::class.java)
            startActivity(intent1)
        }
        diamondpushups.setOnClickListener {
            val intent2=Intent(this,com.example.mygymbuddy.vjezbe.diamondpushups::class.java)
            startActivity(intent2)
        }
        tricepdips.setOnClickListener {
            val intent3=Intent(this,com.example.mygymbuddy.vjezbe.tricepdips::class.java)
            startActivity(intent3)
        }
        tricepextensions.setOnClickListener {
            val intent4=Intent(this,com.example.mygymbuddy.vjezbe.tricepextensions::class.java)
            startActivity(intent4)
        }
        shouldertaps.setOnClickListener {
            val intent5=Intent(this,com.example.mygymbuddy.vjezbe.shouldertaps::class.java)
            startActivity(intent5)
        }
        elevatedskullcrushers.setOnClickListener {
            val intent6=Intent(this,com.example.mygymbuddy.vjezbe.elevatedskullcrushers::class.java)
            startActivity(intent6)
        }
    }
}