package com.example.mygymbuddy.bezopreme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class prsabezopreme : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.prsabezopreme)

        val rotatingplank=findViewById<Button>(R.id.rotatingplank)
        val pushups=findViewById<Button>(R.id.pushups)
        val chestsqueezes=findViewById<Button>(R.id.chestsqueezes)
        val shouldertaps=findViewById<Button>(R.id.shouldertaps)
        val widepushups=findViewById<Button>(R.id.widepushups)
        val pikepushups=findViewById<Button>(R.id.pikepushups)

        rotatingplank.setOnClickListener {
            val intent1= Intent(this,com.example.mygymbuddy.vjezbe.rotatingplank::class.java)
            startActivity(intent1)
        }
        pushups.setOnClickListener {
            val intent2= Intent(this,com.example.mygymbuddy.vjezbe.pushups::class.java)
            startActivity(intent2)
        }
        chestsqueezes.setOnClickListener {
            val intent3= Intent(this,com.example.mygymbuddy.vjezbe.chestsqueezes::class.java)
            startActivity(intent3)
        }
        shouldertaps.setOnClickListener {
            val intent4= Intent(this,com.example.mygymbuddy.vjezbe.shouldertaps::class.java)
            startActivity(intent4)
        }
        widepushups.setOnClickListener {
            val intent5= Intent(this,com.example.mygymbuddy.vjezbe.widepushups::class.java)
            startActivity(intent5)
        }
        pikepushups.setOnClickListener {
            val intent6= Intent(this,com.example.mygymbuddy.vjezbe.pikepushups::class.java)
            startActivity(intent6)
        }

    }
}