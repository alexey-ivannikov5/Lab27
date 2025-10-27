package com.example.lab27

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var ballView: BallView

    private var ballX: Float = 0f
    private var ballY: Float = 0f
    private var vx: Float = 0f
    private var vy: Float = 0f
    private val elasticValue = 0.7f

    private val sensorListener = object : SensorEventListener {
        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

        override fun onSensorChanged(event: SensorEvent?) {
            if (event?.sensor?.type == Sensor.TYPE_GRAVITY) {

                val ax = -event.values[0]
                val ay = event.values[1]

                updateBallPosition(ax, ay)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ballView = BallView(this)
        setContentView(ballView)

        val sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager

        val sensor = sensorManager.getDefaultSensor(Sensor.TYPE_GRAVITY)

        sensorManager.registerListener(sensorListener, sensor, SensorManager.SENSOR_DELAY_GAME)

    }

    private fun updateBallPosition(ax: Float, ay: Float) {
        vx += ax
        vy += ay

        if (ballX == 0f && ballY == 0f) {
            ballX = ballView.width / 2f
            ballY = ballView.height / 2f
        }

        ballX += vx
        ballY += vy

        val width = ballView.width
        val height = ballView.height
        val radius = ballView.radius

        if (ballX - radius < 0) {
            ballX = radius
            vx *= -elasticValue
        } else if (ballX + radius > width) {
            ballX = width - radius
            vx *= -elasticValue
        }

        if (ballY - radius < 0) {
            ballY = radius
            vy *= -elasticValue
        } else if (ballY + radius > height) {
            ballY = height - radius
            vy *= -elasticValue
        }

        ballView.updatePosition(ballX, ballY)
    }
}