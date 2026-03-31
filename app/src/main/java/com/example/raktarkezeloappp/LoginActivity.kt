package com.example.raktarkezeloappp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
// FONTOS: Beimportáljuk a MainActivity-t a .view csomagból!
import com.example.raktarkezeloappp.view.MainActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val emailEdit = findViewById<EditText>(R.id.emailInput)
        val passwordEdit = findViewById<EditText>(R.id.passwordInput)
        val loginBtn = findViewById<Button>(R.id.loginButton)

        loginBtn.setOnClickListener {
            val email = emailEdit.text.toString().trim()
            val pass = passwordEdit.text.toString().trim()

            // Teszt adatok a vizsgához
            if (email == "admin@aura.ro" && pass == "admin123") {
                Toast.makeText(this, "Sikeres belépés!", Toast.LENGTH_SHORT).show()

                // Átlépés a MainActivity-re (ami a .view csomagban van)
                val intent = Intent(this, MainActivity::class.java)
                // Ez a flag biztosítja, hogy ne lehessen a 'Vissza' gombbal visszajönni a loginra
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            } else {
                Toast.makeText(this, "Hibás email vagy jelszó!", Toast.LENGTH_LONG).show()
            }
        }
    }
}