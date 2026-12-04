package com.belajar.myapplication
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.math.BigDecimal

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView

    private var currentInput = "0"
    private var firstNumber = 0.0
    private var operator = ""
    private var newInput = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.tvDisplay)

        // Tombol angka
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2,
            R.id.btn3, R.id.btn4, R.id.btn5,
            R.id.btn6, R.id.btn7, R.id.btn8,
            R.id.btn9
        )

        numberButtons.forEachIndexed { index, id ->
            findViewById<Button>(id).setOnClickListener {
                addNumber(index.toString())
            }
        }

        // Tombol operasi
        findViewById<Button>(R.id.btnPlus).setOnClickListener {
            setOperator("+")
        }

        findViewById<Button>(R.id.btnMinus).setOnClickListener {
            setOperator("-")
        }

        findViewById<Button>(R.id.btnMultiply).setOnClickListener {
            setOperator("*")
        }

        findViewById<Button>(R.id.btnDivide).setOnClickListener {
            setOperator("/")
        }

        // Tombol lainnya
        findViewById<Button>(R.id.btnDot).setOnClickListener {
            addDecimal()
        }

        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            calculate()
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            clearAll()
        }

        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            deleteNumber()
        }

        findViewById<Button>(R.id.btnPercent).setOnClickListener {
            percentage()
        }
    }

    private fun addNumber(number: String) {
        if (newInput || currentInput == "0") {
            currentInput = number
            newInput = false
        } else {
            currentInput += number
        }
        updateDisplay()
    }

    private fun addDecimal() {
        if (newInput) {
            currentInput = "0"
            newInput = false
        }

        if (!currentInput.contains(".")) {
            currentInput += "."
        }

        updateDisplay()
    }

    private fun setOperator(op: String) {
        firstNumber = currentInput.toDoubleOrNull() ?: 0.0
        operator = op
        newInput = true
    }

    private fun calculate() {
        val secondNumber = currentInput.toDoubleOrNull() ?: 0.0

        val result = when (operator) {
            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "*" -> firstNumber * secondNumber
            "/" -> {
                if (secondNumber == 0.0) {
                    currentInput = "Error"
                    operator = ""
                    newInput = true
                    updateDisplay()
                    return
                }
                firstNumber / secondNumber
            }
            else -> return
        }

        currentInput = formatResult(result)
        operator = ""
        newInput = true
        updateDisplay()
    }

    private fun percentage() {
        val number = currentInput.toDoubleOrNull() ?: return
        currentInput = formatResult(number / 100)
        newInput = true
        updateDisplay()
    }

    private fun deleteNumber() {
        if (currentInput == "Error") {
            clearAll()
            return
        }

        if (currentInput.length > 1) {
            currentInput = currentInput.dropLast(1)
        } else {
            currentInput = "0"
        }

        if (currentInput == "-") {
            currentInput = "0"
        }

        updateDisplay()
    }

    private fun clearAll() {
        currentInput = "0"
        firstNumber = 0.0
        operator = ""
        newInput = true
        updateDisplay()
    }

    private fun formatResult(number: Double): String {
        if (!number.isFinite()) return "Error"
        return BigDecimal.valueOf(number)
            .stripTrailingZeros()
            .toPlainString()
    }

    private fun updateDisplay() {
        display.text = currentInput
    }
}
