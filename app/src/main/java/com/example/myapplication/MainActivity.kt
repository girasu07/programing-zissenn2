package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val drawingView = findViewById<DrowingView>(R.id.drawingView)
        val clearButton = findViewById<Button>(R.id.clearButton)

        // 色ボタンを見つけてくる
        val blackButton = findViewById<Button>(R.id.blackButton)
        val redButton = findViewById<Button>(R.id.redButton)
        val blueButton = findViewById<Button>(R.id.blueButton)

        // クリアボタンの処理
        clearButton.setOnClickListener {
            drawingView.clearCanvas()
        }

        // 色ボタンを押したときの処理
        blackButton.setOnClickListener {
            drawingView.setColor(Color.BLACK)
        }
        redButton.setOnClickListener {
            drawingView.setColor(Color.RED)
        }
        blueButton.setOnClickListener {
            drawingView.setColor(Color.BLUE)
        }
    }
}