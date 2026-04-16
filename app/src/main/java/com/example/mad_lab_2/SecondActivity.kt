package com.example.mad_lab_2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val message = intent.getStringExtra("message")
        val textView = findViewById<TextView>(R.id.textView)
        textView.text = message

        val btnGoToConstraint = findViewById<Button>(R.id.btnGoToConstraint)
        btnGoToConstraint.setOnClickListener {
            val intent = Intent(this, ConstraintDemoActivity::class.java)
            startActivity(intent)
        }
    }
}