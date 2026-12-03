package com.maaz.radar

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    lateinit var radarView: RadarView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        radarView = RadarView(this)
        setContentView(radarView)
        // Yahan baad me USB Serial jodege
        // Test ke liye abhi dummy data
        radarView.update(45, 30)
    }
}