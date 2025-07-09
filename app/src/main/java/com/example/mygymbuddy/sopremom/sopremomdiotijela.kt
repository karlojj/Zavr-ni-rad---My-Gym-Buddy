package com.example.mygymbuddy.sopremom

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class sopremomdiotijela : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.sopremomdiotijela)

        val prsabutton = findViewById<Button>(R.id.prsa)
        val rukebutton = findViewById<Button>(R.id.ruke)
        val ledabutton = findViewById<Button>(R.id.leda)
        val trbuhbutton = findViewById<Button>(R.id.trbuh)
        val nogebutton = findViewById<Button>(R.id.noge)

        prsabutton.setOnClickListener {
            val intent1 = Intent(this,prsasopremom::class.java)
            startActivity(intent1)
        }
        rukebutton.setOnClickListener {
            val intent2 = Intent(this,rukesopremom::class.java)
            startActivity(intent2)
        }
        ledabutton.setOnClickListener {
            val intent3 = Intent(this,ledasopremom::class.java)
            startActivity(intent3)
        }
        trbuhbutton.setOnClickListener {
            val intent4 = Intent(this,trbuhsopremom::class.java)
            startActivity(intent4)
        }
        nogebutton.setOnClickListener {
            val intent5 = Intent(this,nogesopremom::class.java)
            startActivity(intent5)
        }

    }
}