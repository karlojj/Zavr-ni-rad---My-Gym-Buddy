package com.example.mygymbuddy.bezopreme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class ledabezopreme : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.ledabezopreme)

        val forwardbends=findViewById<Button>(R.id.forwardbends)
        val widepushups=findViewById<Button>(R.id.widepushups)
        val squats=findViewById<Button>(R.id.squats)
        val pikepushups=findViewById<Button>(R.id.pikepushups)
        val planklateralarmraise=findViewById<Button>(R.id.planklateralarmraise)
        val shrugs=findViewById<Button>(R.id.shrugs)

        forwardbends.setOnClickListener {
            val intent1=Intent(this,com.example.mygymbuddy.vjezbe.forwardbends::class.java)
            startActivity(intent1)
        }
        widepushups.setOnClickListener {
            val intent2=Intent(this,com.example.mygymbuddy.vjezbe.widepushups::class.java)
            startActivity(intent2)
        }
        squats.setOnClickListener {
            val intent3=Intent(this,com.example.mygymbuddy.vjezbe.squats::class.java)
            startActivity(intent3)
        }
        pikepushups.setOnClickListener {
            val intent4=Intent(this,com.example.mygymbuddy.vjezbe.pikepushups::class.java)
            startActivity(intent4)
        }
        planklateralarmraise.setOnClickListener {
            val intent5=Intent(this,com.example.mygymbuddy.vjezbe.planklateralarmraise::class.java)
            startActivity(intent5)
        }
        shrugs.setOnClickListener {
            val intent6=Intent(this,com.example.mygymbuddy.vjezbe.shrugs::class.java)
            startActivity(intent6)
        }
    }
}