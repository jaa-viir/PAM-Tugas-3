package com.example.pamtugas3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private lateinit var tvDisplay: TextView

    private var firstNumber = 0.0
    private var secondNumber = 0.0
    private var operation = ""
    private var isOperationPressed = false
    private var isDecimalAdded = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)

        val btn0 = findViewById<Button>(R.id.btn0)
        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)
        val btn6 = findViewById<Button>(R.id.btn6)
        val btn7 = findViewById<Button>(R.id.btn7)
        val btn8 = findViewById<Button>(R.id.btn8)
        val btn9 = findViewById<Button>(R.id.btn9)
        val btnDecimal = findViewById<Button>(R.id.btnDecimal)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSubtract = findViewById<Button>(R.id.btnSubtract)
        val btnMultiply = findViewById<Button>(R.id.btnMultiply)
        val btnDivide = findViewById<Button>(R.id.btnDivide)
        val btnEquals = findViewById<Button>(R.id.btnEquals)

        val btnClear = findViewById<Button>(R.id.btnClear)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        val numberButtons = arrayOf(btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9)

        for (i in numberButtons.indices) {
            numberButtons[i].setOnClickListener {
                onNumberClicked(i.toString())
            }
        }

        btnAdd.setOnClickListener { onOperationClicked("+") }
        btnSubtract.setOnClickListener { onOperationClicked("-") }
        btnMultiply.setOnClickListener { onOperationClicked("*") }
        btnDivide.setOnClickListener { onOperationClicked("/") }

        btnEquals.setOnClickListener { onEqualsClicked() }

        btnDecimal.setOnClickListener { onDecimalClicked() }

        btnClear.setOnClickListener { onClearClicked() }
        btnDelete.setOnClickListener { onDeleteClicked() }
    }

    private fun onNumberClicked(number: String) {
        if (tvDisplay.text == "0" || isOperationPressed) {
            tvDisplay.text = number
            isOperationPressed = false
        } else {
            tvDisplay.text = tvDisplay.text.toString() + number
        }
    }

    private fun onOperationClicked(op: String) {
        if (operation.isNotEmpty() && !isOperationPressed) {
            onEqualsClicked()
        }

        firstNumber = tvDisplay.text.toString().toDouble()
        operation = op
        isOperationPressed = true
        isDecimalAdded = false
    }

    private fun onEqualsClicked() {
        if (operation.isNotEmpty() && !isOperationPressed) {
            secondNumber = tvDisplay.text.toString().toDouble()

            val result = when (operation) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> {
                    if (secondNumber != 0.0) {
                        firstNumber / secondNumber
                    } else {
                        tvDisplay.text = "Error"
                        return
                    }
                }
                else -> 0.0
            }

            tvDisplay.text = if (result == result.toInt().toDouble()) {
                result.toInt().toString()
            } else {
                String.format("%.6f", result).trimEnd('0').trimEnd('.')
            }

            operation = ""
            isOperationPressed = true
            isDecimalAdded = false
            firstNumber = result
        }
    }

    private fun onDecimalClicked() {
        if (!isDecimalAdded) {
            if (tvDisplay.text == "0" || isOperationPressed) {
                tvDisplay.text = "0."
                isOperationPressed = false
            } else {
                tvDisplay.text = tvDisplay.text.toString() + "."
            }
            isDecimalAdded = true
        }
    }

    private fun onClearClicked() {
        tvDisplay.text = "0"
        firstNumber = 0.0
        secondNumber = 0.0
        operation = ""
        isOperationPressed = false
        isDecimalAdded = false
    }

    private fun onDeleteClicked() {
        val currentText = tvDisplay.text.toString()

        if (currentText.length > 1) {
            val newText = currentText.dropLast(1)
            tvDisplay.text = newText

            // Check if decimal was removed
            if (!newText.contains(".")) {
                isDecimalAdded = false
            }
        } else {
            tvDisplay.text = "0"
            isDecimalAdded = false
        }
    }
}