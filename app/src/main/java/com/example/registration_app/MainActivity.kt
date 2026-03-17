package com.example.registration_app

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameLayout = findViewById<TextInputLayout>(R.id.layoutName)
        val studentLayout = findViewById<TextInputLayout>(R.id.layoutStudentNumber)
        val emailLayout = findViewById<TextInputLayout>(R.id.layoutEmail)
        val passwordLayout = findViewById<TextInputLayout>(R.id.layoutPassword)

        val nameInput = findViewById<TextInputEditText>(R.id.textName)
        val studentInput = findViewById<TextInputEditText>(R.id.textStudentNumber)
        val emailInput = findViewById<TextInputEditText>(R.id.textEmail)
        val passwordInput = findViewById<TextInputEditText>(R.id.textPassword)

        val registerButton = findViewById<Button>(R.id.btnRegister)

        registerButton.setOnClickListener {

            nameLayout.error = null
            studentLayout.error = null
            emailLayout.error = null
            passwordLayout.error = null

            val name = nameInput.text.toString().trim()
            val studentNumber = studentInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            var valid = true


            if (name.isEmpty()) {
                nameLayout.error = "Name is required"
                valid = false
            }
            if (studentNumber.isEmpty()) {
                studentLayout.error = "Student Number is required"
                valid = false
            }
            if (email.isEmpty()) {
                emailLayout.error = "Email is required"
                valid = false
            }
            if (password.isEmpty()) {
                passwordLayout.error = "Password is required"
                valid = false
            }

            if (valid) {
                // Displays a formatted registration message
                val message = "Registration Successful!\n\nName: $name\nStudent Number: $studentNumber\nEmail: $email"
                AlertDialog.Builder(this)
                    .setTitle("Success")
                    .setMessage(message)
                    .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                    .show()
            }
        }
    }
}