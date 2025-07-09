package com.example.mygymbuddy

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.bezopreme.bezopremediotijela
import com.example.mygymbuddy.sopremom.sopremomdiotijela

class bodybuildingizbornik : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.bodybuildingizbornik)

        val sopremombutton = findViewById<Button>(R.id.sopremom)
        val bezopremebutton = findViewById<Button>(R.id.bezopreme)

        sopremombutton.setOnClickListener {
            val intent1 = Intent(this, sopremomdiotijela::class.java)
            startActivity(intent1)
        }

        bezopremebutton.setOnClickListener {
            val intent2 = Intent(this,bezopremediotijela::class.java)
            startActivity(intent2)
        }

    }
}