package com.example.lab_week_11_a

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        const val KEY = "name1"
        const val FILENAME = "myPrefs"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prepareSharedPreferences()
    }

    private fun prepareSharedPreferences() {
        val sp = getSharedPreferences(FILENAME, Context.MODE_PRIVATE)

        val savedName = sp.getString(KEY, getString(R.string.text_default))
        findViewById<EditText>(R.id.text_name).setText(savedName)

        findViewById<Button>(R.id.button_save).setOnClickListener {
            val inputName = findViewById<EditText>(R.id.text_name).text.toString()
            val editor = sp.edit()
            editor.putString(KEY, inputName)
            editor.apply()
        }
    }
}