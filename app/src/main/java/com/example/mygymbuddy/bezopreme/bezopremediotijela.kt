package com.example.mygymbuddy.bezopreme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class bezopremediotijela : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.bezoprememdiotijela)

        val prsabutton2 = findViewById<Button>(R.id.prsa2)
        val rukebutton2 = findViewById<Button>(R.id.ruke2)
        val ledabutton2 = findViewById<Button>(R.id.leda2)
        val trbuhbutton2 = findViewById<Button>(R.id.trbuh2)
        val nogebutton2 = findViewById<Button>(R.id.noge2)

        prsabutton2.setOnClickListener {
            val intent1 = Intent(this, prsabezopreme::class.java)
                    startActivity(intent1)
        }
        rukebutton2.setOnClickListener {
            val intent2 = Intent(this, rukebezopreme::class.java)
            startActivity(intent2)
        }
        ledabutton2.setOnClickListener {
            val intent3 = Intent(this, ledabezopreme::class.java)
            startActivity(intent3)
        }
        trbuhbutton2.setOnClickListener {
            val intent4 = Intent(this, trbuhbezopreme::class.java)
            startActivity(intent4)
        }
        nogebutton2.setOnClickListener {
            val intent5 = Intent(this, nogebezopreme::class.java)
            startActivity(intent5)
        }
    }
}