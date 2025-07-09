package com.example.mygymbuddy

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class hiittreninzi : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.hiittreninzi)

        val bicycle = findViewById<Button>(R.id.bicycle)
        val bicyclecrunches = findViewById<Button>(R.id.bicyclecrunches)
        val bulgariansplits = findViewById<Button>(R.id.bulgariansplits)
        val candlepose = findViewById<Button>(R.id.candlepose)
        val handplank = findViewById<Button>(R.id.handplank)
        val highknees = findViewById<Button>(R.id.highknees)
        val inclinepushups = findViewById<Button>(R.id.inclinepushups)
        val jogging = findViewById<Button>(R.id.jogging)
        val jumpingjacks = findViewById<Button>(R.id.jumpingjacks)
        val jumpingsquatthrust = findViewById<Button>(R.id.jumpingsquatthrust)
        val lunges = findViewById<Button>(R.id.lunges)
        val climbers = findViewById<Button>(R.id.climbers)
        val plank = findViewById<Button>(R.id.plank)
        val pushups = findViewById<Button>(R.id.pushups)
        val rotatingplank = findViewById<Button>(R.id.rotatingplank)
        val russiantwists = findViewById<Button>(R.id.russiantwists)
        val shouldertaps = findViewById<Button>(R.id.shouldertaps)
        val situps = findViewById<Button>(R.id.situps)
        val splits = findViewById<Button>(R.id.splits)
        val upanddowns = findViewById<Button>(R.id.upanddowns)

        bicycle.setOnClickListener {
            val intent1= Intent(this,com.example.mygymbuddy.hiitsvevjezbe.bicycle::class.java)
            startActivity(intent1)
        }
        bicyclecrunches.setOnClickListener {
            val intent2= Intent(this,com.example.mygymbuddy.vjezbe.bicyclecrunches::class.java)
            startActivity(intent2)
        }
        bulgariansplits.setOnClickListener {
            val intent3= Intent(this,com.example.mygymbuddy.vjezbe.bulgariansplits::class.java)
            startActivity(intent3)
        }
        candlepose.setOnClickListener {
            val intent4= Intent(this,com.example.mygymbuddy.hiitsvevjezbe.candlepose::class.java)
            startActivity(intent4)
        }
        handplank.setOnClickListener {
            val intent5= Intent(this,com.example.mygymbuddy.hiitsvevjezbe.handplank::class.java)
            startActivity(intent5)
        }
        highknees.setOnClickListener {
            val intent6= Intent(this,com.example.mygymbuddy.hiitsvevjezbe.highknees::class.java)
            startActivity(intent6)
        }
        inclinepushups.setOnClickListener {
            val intent7= Intent(this,com.example.mygymbuddy.hiitsvevjezbe.inclinepushups::class.java)
            startActivity(intent7)
        }
        jogging.setOnClickListener {
            val intent8= Intent(this,com.example.mygymbuddy.hiitsvevjezbe.jogging::class.java)
            startActivity(intent8)
        }
        jumpingjacks.setOnClickListener {
            val intent9= Intent(this,com.example.mygymbuddy.hiitsvevjezbe.jumpingjacks::class.java)
            startActivity(intent9)
        }
        jumpingsquatthrust.setOnClickListener {
            val intent10= Intent(this,com.example.mygymbuddy.hiitsvevjezbe.jumpingsquatthrust::class.java)
            startActivity(intent10)
        }
        lunges.setOnClickListener {
            val intent11= Intent(this,com.example.mygymbuddy.vjezbe.lunges::class.java)
            startActivity(intent11)
        }
        climbers.setOnClickListener {
            val intent12= Intent(this,com.example.mygymbuddy.vjezbe.climbers::class.java)
            startActivity(intent12)
        }
        plank.setOnClickListener {
            val intent13= Intent(this,com.example.mygymbuddy.vjezbe.plank::class.java)
            startActivity(intent13)
        }
        pushups.setOnClickListener {
            val intent14= Intent(this,com.example.mygymbuddy.vjezbe.pushups::class.java)
            startActivity(intent14)
        }
        rotatingplank.setOnClickListener {
            val intent15= Intent(this,com.example.mygymbuddy.vjezbe.rotatingplank::class.java)
            startActivity(intent15)
        }
        russiantwists.setOnClickListener {
            val intent16= Intent(this,com.example.mygymbuddy.vjezbe.russiantwists::class.java)
            startActivity(intent16)
        }
        shouldertaps.setOnClickListener {
            val intent17= Intent(this,com.example.mygymbuddy.vjezbe.shouldertaps::class.java)
            startActivity(intent17)
        }
        situps.setOnClickListener {
            val intent18= Intent(this,com.example.mygymbuddy.vjezbe.situps::class.java)
            startActivity(intent18)
        }
        splits.setOnClickListener {
            val intent19= Intent(this,com.example.mygymbuddy.hiitsvevjezbe.splits::class.java)
            startActivity(intent19)
        }
        upanddowns.setOnClickListener {
            val intent20= Intent(this,com.example.mygymbuddy.hiitsvevjezbe.upanddowns::class.java)
            startActivity(intent20)
        }

    }
}