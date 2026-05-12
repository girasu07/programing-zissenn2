package com.example.myapplication

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View

class DrowingView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    // 描いた「線」と「色」のペアを保存するリスト
    private val paths = mutableListOf<Pair<Path, Int>>()

    // 今現在描いている最中の線と色
    private var currentPath = Path()
    private var currentColor = Color.BLACK

    // 筆の基本設定
    private val paint = Paint().apply {
        isAntiAlias = true
        strokeWidth = 10f
        style = Paint.Style.STROKE
        strokeJoin = Paint.Join.ROUND
        strokeCap = Paint.Cap.ROUND
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        // 1. 過去に描いたすべての線を、当時の色で描画する
        for ((path, color) in paths) {
            paint.color = color
            canvas.drawPath(path, paint)
        }
        // 2. 今描いている途中の線を、今の色で描画する
        paint.color = currentColor
        canvas.drawPath(currentPath, paint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val x = event.x
        val y = event.y

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                // 指が触れたとき：新しい線を描き始める準備
                currentPath = Path()
                currentPath.moveTo(x, y)
                return true
            }
            MotionEvent.ACTION_MOVE -> {
                // 指が動いているとき
                currentPath.lineTo(x, y)
            }
            MotionEvent.ACTION_UP -> {
                // 指が離れたとき：描き終わった線と色をリストに保存する
                paths.add(Pair(currentPath, currentColor))
            }
        }
        invalidate()
        return true
    }

    // 外（ボタン）から色を変更できるようにするメソッド
    fun setColor(newColor: Int) {
        currentColor = newColor
    }

    fun clearCanvas() {
        paths.clear()
        currentPath.reset()
        invalidate()
    }
}