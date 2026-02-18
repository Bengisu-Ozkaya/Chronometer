package com.bngs0.chronometer

import android.os.Bundle
import android.os.Looper
import android.os.Handler
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.bngs0.chronometer.databinding.ActivityMainBinding
import kotlinx.coroutines.Runnable

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    var number = 0
    var runnable : Runnable = Runnable {}
    var handler : Handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
    }

    fun start(view : View){
        runnable = object : Runnable {
            override fun run() {
                number++
                binding.timeText.text = "Time : ${number}"
                handler.postDelayed(runnable,1000)
            }
        }
        handler.post(runnable)
        binding.startButton.isEnabled = false
        binding.resetButton.isEnabled = true
        binding.resumeButton.isEnabled = true

    }

    fun reset(view : View){
        binding.resetButton.isEnabled = false
        binding.startButton.isEnabled = true
        binding.resumeButton.isEnabled = true
        number = 0
        binding.timeText.text = "Time : ${number}"
        handler.removeCallbacks(runnable)
    }

    fun resume(view : View){
        binding.resumeButton.isEnabled = false
        binding.startButton.isEnabled = true
        binding.resetButton.isEnabled = true
        binding.timeText.text = "Time : ${number}"
        handler.removeCallbacks(runnable)
    }


}