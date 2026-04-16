package com.example.mad_lab_2

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ConstraintDemoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_constraint_demo)

        val button = findViewById<Button>(R.id.button)
        button.setOnClickListener {
            finish()
        }
    }
}