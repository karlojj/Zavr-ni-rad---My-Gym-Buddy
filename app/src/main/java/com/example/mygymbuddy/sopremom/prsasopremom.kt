package com.example.mygymbuddy.sopremom

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class prsasopremom : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.prsasopremom)

        val chestpress=findViewById<Button>(R.id.chestpress)
        val machinechestpress=findViewById<Button>(R.id.machinechestpress)
        val dips=findViewById<Button>(R.id.dips)
        val chestfly=findViewById<Button>(R.id.chestfly)
        val dumbbellpullover=findViewById<Button>(R.id.dumbbellpullover)
        val machinefly=findViewById<Button>(R.id.machinefly)

        chestpress.setOnClickListener {
            val intent1=Intent(this,com.example.mygymbuddy.vjezbe.chestpress::class.java)
            startActivity(intent1)
        }
        machinechestpress.setOnClickListener {
            val intent2=Intent(this,com.example.mygymbuddy.vjezbe.machinechestpress::class.java)
            startActivity(intent2)
        }
        dips.setOnClickListener {
            val intent3=Intent(this,com.example.mygymbuddy.vjezbe.dips::class.java)
            startActivity(intent3)
        }
        chestfly.setOnClickListener {
            val intent4=Intent(this,com.example.mygymbuddy.vjezbe.chestfly::class.java)
            startActivity(intent4)
        }
        dumbbellpullover.setOnClickListener {
            val intent5=Intent(this,com.example.mygymbuddy.vjezbe.dumbbellpullover::class.java)
            startActivity(intent5)
        }
        machinefly.setOnClickListener {
            val intent6=Intent(this,com.example.mygymbuddy.vjezbe.machinefly::class.java)
            startActivity(intent6)
        }
    }
}