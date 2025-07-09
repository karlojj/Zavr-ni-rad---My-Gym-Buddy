package com.example.mygymbuddy.vjezbe

import android.net.Uri
import android.os.Bundle
import android.widget.MediaController
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import com.example.mygymbuddy.R

class tricepdumbbellextensions : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tricepdumbbellextensions)

        val videoView = findViewById<VideoView>(R.id.videoView)

        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)
        videoView.setMediaController(mediaController)

        val videoUri = Uri.parse("android.resource://" + packageName + "/" + R.raw.tricepdumbbellextensions)
        videoView.setVideoURI(videoUri)

        videoView.setOnPreparedListener {
            videoView.start()
        }
    }
}