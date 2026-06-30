package com.idowufavour.idowufavourcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow
import kotlin.math.sqrt
import kotlin.math.log10
import kotlin.math.sin
import kotlin.math.cos
import kotlin.math.tan
class MainActivity : AppCompatActivity() {
    private lateinit var txtDisplay: TextView
    private var firstNumber = 0.0
    private var operator = ""
    private var isNewNumber = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtDisplay = findViewById(R.id.txtDisplay)

        val btnAC = findViewById<Button>(R.id.btnAC)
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
        val btnDelete = findViewById<Button>(R.id.btnDelete)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnEquals = findViewById<Button>(R.id.btnEquals)
        val btnSubtract = findViewById<Button>(R.id.btnSubtract)
        val btnMultiply = findViewById<Button>(R.id.btnMultiply)
        val btnDivide = findViewById<Button>(R.id.btnDivide)
        val btnDecimal = findViewById<Button>(R.id.btnDecimal)
        val btnSign = findViewById<Button>(R.id.btnSign)
        val btnPercent = findViewById<Button>(R.id.btnPercent)
        val btnSqrt = findViewById<Button>(R.id.btnSqrt)
        val btnPi = findViewById<Button>(R.id.btnPi)
        val btnPower = findViewById<Button>(R.id.btnPower)
        val btnLog = findViewById<Button>(R.id.btnLog)
        val btnSin = findViewById<Button>(R.id.btnSin)
        val btnCos = findViewById<Button>(R.id.btnCos)
        val btnTan = findViewById<Button>(R.id.btnTan)

        btnAC.setOnClickListener {
            txtDisplay.text = "0"
        }

        btn7.setOnClickListener {
            appendDigit("7")
        }

        btn8.setOnClickListener {
            appendDigit("8")
        }

        btn9.setOnClickListener {
            appendDigit("9")
        }

        btn1.setOnClickListener {
            appendDigit("1")
        }

        btn2.setOnClickListener {
            appendDigit("2")
        }

        btn3.setOnClickListener {
            appendDigit("3")
        }

        btn4.setOnClickListener {
            appendDigit("4")
        }

        btn5.setOnClickListener {
            appendDigit("5")
        }

        btn6.setOnClickListener {
            appendDigit("6")
        }

        btn0.setOnClickListener {
            appendDigit("0")
        }
        btnDelete.setOnClickListener {
            if (txtDisplay.text.toString().length == 1) {
                txtDisplay.text = "0"
            } else {
                txtDisplay.text = txtDisplay.text.toString().dropLast(1)
            }
        }

        btnAdd.setOnClickListener {
            firstNumber = txtDisplay.text.toString().toDouble()
            operator = "+"
            isNewNumber = true
        }

        btnSubtract.setOnClickListener {
            firstNumber = txtDisplay.text.toString().toDouble()
            operator = "-"
            isNewNumber = true
        }

        btnMultiply.setOnClickListener {
            firstNumber = txtDisplay.text.toString().toDouble()
            operator = "*"
            isNewNumber = true
        }

        btnDivide.setOnClickListener {
            firstNumber = txtDisplay.text.toString().toDouble()
            operator = "/"
            isNewNumber = true
        }

        btnDecimal.setOnClickListener {
            if (isNewNumber) {
                txtDisplay.text = "0."
                isNewNumber = false
            } else if (txtDisplay.text.toString().contains(".")) {
                //Do nothing
            } else {
                txtDisplay.text = txtDisplay.text.toString() + "."
            }
        }
        btnSign.setOnClickListener {
            val current = txtDisplay.text.toString()
            if (current == "0") {
                //Do nothing
            } else if (current.startsWith("-")) {
                txtDisplay.text = current.drop(1)
            } else {
                txtDisplay.text = "-" + current
            }
        }
        btnPercent.setOnClickListener {
            val number = txtDisplay.text.toString().toDouble()
            val result = number / 100
            txtDisplay.text = result.toString()

            if (result == result.toInt().toDouble()) {
                txtDisplay.text = result.toInt().toString()
            } else {
                txtDisplay.text = result.toString()
            }
        }
        btnSqrt.setOnClickListener {
            val number = txtDisplay.text.toString().toDouble()
            if (number < 0) {
                txtDisplay.text = "Error"
            } else {
                val result = sqrt(number)
                if (result == result.toInt().toDouble()) {
                    txtDisplay.text = result.toInt().toString()
                } else {
                    txtDisplay.text = result.toString()
                }
            }
        }
        btnPi.setOnClickListener {
            txtDisplay.text = Math.PI.toString()
            isNewNumber = false
        }
        btnPower.setOnClickListener {
            firstNumber = txtDisplay.text.toString().toDouble()
            operator = "^"
            isNewNumber = true
        }
        btnLog.setOnClickListener {
            val number = txtDisplay.text.toString().toDouble()
            if (number <= 0) {
                txtDisplay.text = "Error"
            } else {
                val result = log10(number)

                if (result == result.toInt().toDouble()) {
                    txtDisplay.text = result.toInt().toString()
                }
            }
            isNewNumber = true
        }
        btnSin.setOnClickListener {
            val angle = txtDisplay.text.toString().toDouble()
            val result = sin(Math.toRadians(angle))
            if (result == result.toInt().toDouble()) {
                txtDisplay.text = result.toInt().toString()
            } else {
                txtDisplay.text = result.toString()
            }
            isNewNumber = true
        }
        btnCos.setOnClickListener {
            val angle = txtDisplay.text.toString().toDouble()
            val result = cos(Math.toRadians(angle))
            if (result == result.toInt().toDouble()) {
                txtDisplay.text = result.toInt().toString()
            } else {
                txtDisplay.text = result.toString()
            }
            isNewNumber = true
        }
        btnTan.setOnClickListener {
            val angle = txtDisplay.text.toString().toDouble()
            val result = tan(Math.toRadians(angle))
            if (angle % 180 == 90.0) {
                txtDisplay.text = "Undefined"
                isNewNumber = true
                return@setOnClickListener
            } else {
                if (result == result.toInt().toDouble()) {
                    txtDisplay.text = result.toInt().toString()
                } else {
                    txtDisplay.text = result.toString()
                }
                isNewNumber = true
            }
        }

            btnEquals.setOnClickListener {
                val secondNumber = txtDisplay.text.toString().toDouble()
                var result = 0.0
                when (operator) {
                    "+" -> {
                        result = firstNumber + secondNumber
                    }

                    "-" -> {
                        result = firstNumber - secondNumber
                    }

                    "*" -> {
                        result = firstNumber * secondNumber
                    }

                    "/" -> {
                        if (secondNumber == 0.0) {
                            txtDisplay.text = "Error"
                            return@setOnClickListener
                        } else {
                            result = firstNumber / secondNumber
                        }
                    }

                    "^" -> {
                        result = firstNumber.pow(secondNumber)
                    }
                }
                if (result == result.toInt().toDouble()) {
                    txtDisplay.text = result.toInt().toString()
                } else {
                    txtDisplay.text = result.toString()
                }
            }

        }
    fun appendDigit(digit: String) {
        if (isNewNumber) {
            txtDisplay.text = digit
            isNewNumber = false
        } else {
            if (txtDisplay.text.toString() == "0") {
                txtDisplay.text = digit
            } else {
                txtDisplay.text = txtDisplay.text.toString() + digit
            }
        }
    }
    }

