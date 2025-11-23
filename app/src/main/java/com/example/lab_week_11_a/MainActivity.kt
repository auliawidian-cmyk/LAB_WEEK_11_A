package com.example.lab_week_11_a

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

val Context.dataStore by preferencesDataStore(name = "my_datastore")

class MainActivity : AppCompatActivity() {

    companion object {
        const val KEY = "name1"
        const val FILENAME = "myPrefs"

        val DS_KEY = stringPreferencesKey("name_ds")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prepareSharedPreferences()
    }

    private fun prepareSharedPreferences() {
        val sp = getSharedPreferences(FILENAME, Context.MODE_PRIVATE)

        // Load dari SharedPreferences
        val savedName = sp.getString(KEY, getString(R.string.text_default))
        findViewById<EditText>(R.id.text_name).setText(savedName)
        findViewById<TextView>(R.id.text_display).text = savedName

        findViewById<Button>(R.id.button_save).setOnClickListener {
            val inputName = findViewById<EditText>(R.id.text_name).text.toString()

            // Tampilkan ke atas
            findViewById<TextView>(R.id.text_display).text = inputName

            // Save ke SharedPreferences
            val editor = sp.edit()
            editor.putString(KEY, inputName)
            editor.apply()

            // Save ke DataStore
            lifecycleScope.launch {
                dataStore.edit { prefs ->
                    prefs[DS_KEY] = inputName
                }
            }
        }

        // Load dari DataStore
        lifecycleScope.launch {
            dataStore.data.collect { prefs ->
                val savedNameDS = prefs[DS_KEY] ?: getString(R.string.text_default)
                findViewById<TextView>(R.id.text_display).text = savedNameDS
            }
        }
    }
}