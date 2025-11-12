package com.example.myapplication

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val imieEdit = findViewById<EditText>(R.id.odpowiedz)
        val buttonSend = findViewById<Button>(R.id.button1)
        val buttonReset = findViewById<Button>(R.id.button2)
        val buttonCheck = findViewById<Button>(R.id.button3)
        val textView = findViewById<TextView>(R.id.napis)

        val angielski = findViewById<CheckBox>(R.id.angielski)
        val niemiecki = findViewById<CheckBox>(R.id.niemiecki)
        val francuski = findViewById<CheckBox>(R.id.francuski)
        val wloski = findViewById<CheckBox>(R.id.wloski)


        buttonSend.setOnClickListener {
            val imie = imieEdit.text.toString().trim()
            if (imie.isNotEmpty()) {
                textView.text = "Cześć, $imie!"
            } else {
                Toast.makeText(this, "Wpisz swoje imię!", Toast.LENGTH_SHORT).show()
            }
        }


        buttonReset.setOnClickListener {
            imieEdit.text.clear()
            textView.text = getString(R.string.text4)
            angielski.isChecked = false
            niemiecki.isChecked = false
            francuski.isChecked = false
            wloski.isChecked = false
        }


        buttonCheck.setOnClickListener {
            val selectedLanguages = mutableListOf<String>()
            if (angielski.isChecked) selectedLanguages.add(getString(R.string.text5))
            if (niemiecki.isChecked) selectedLanguages.add(getString(R.string.text6))
            if (francuski.isChecked) selectedLanguages.add(getString(R.string.text7))
            if (wloski.isChecked) selectedLanguages.add(getString(R.string.text8))

            textView.text = if (selectedLanguages.isEmpty()) {
                "Nie wybrano żadnego języka."
            } else {
                "Wybrane języki: ${selectedLanguages.joinToString(", ")}"
            }
        }
    }
}
