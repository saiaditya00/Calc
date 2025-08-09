package com.example.mycalc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var previousCalculationTextView: TextView
    private lateinit var resultTextView: TextView

    private var firstNumber = 0.0
    private var secondNumber = 0.0
    private var operation = ""
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        previousCalculationTextView = findViewById<TextView>(R.id.previousCalculationTextView)
        resultTextView = findViewById<TextView>(R.id.resultTextView)
        val btn0:Button = findViewById<Button>(R.id.btn0)
        val btn1:Button = findViewById<Button>(R.id.btn1)
        val btn2:Button = findViewById<Button>(R.id.btn2)
        val btn3:Button = findViewById<Button>(R.id.btn3)
        val btn4:Button = findViewById<Button>(R.id.btn4)
        val btn5:Button = findViewById<Button>(R.id.btn5)
        val btn6:Button = findViewById<Button>(R.id.btn6)
        val btn7:Button = findViewById<Button>(R.id.btn7)
        val btn8:Button = findViewById<Button>(R.id.btn8)
        val btn9:Button = findViewById<Button>(R.id.btn9)

        val btnAdd:Button = findViewById<Button>(R.id.btnAdd)
        val btnSubtraction:Button = findViewById<Button>(R.id.btnSubtraction)
        val btnMultiplication:Button = findViewById<Button>(R.id.btnMultiplication)
        val btnDivision:Button = findViewById<Button>(R.id.btnDivision)
        val btnPercentage:Button = findViewById<Button>(R.id.btnPercentage)
        val btnDot:Button = findViewById<Button>(R.id.btnDot)
        val btnEqualTo:Button = findViewById<Button>(R.id.btnEqualTo)
        val btnClear:Button = findViewById<Button>(R.id.btnClear)
        val btnBackspace:Button = findViewById<Button>(R.id.btnBackspace)

        btn0.setOnClickListener {appendNumber("0")}
        btn1.setOnClickListener {appendNumber("1")}
        btn2.setOnClickListener {appendNumber("2")}
        btn3.setOnClickListener {appendNumber("3")}
        btn4.setOnClickListener {appendNumber("4")  }
        btn5.setOnClickListener {appendNumber("5")}
        btn6.setOnClickListener {appendNumber("6")}
        btn7.setOnClickListener {appendNumber("7")}
        btn8.setOnClickListener {appendNumber("8")}
        btn9.setOnClickListener {appendNumber("9")}
        btnDot.setOnClickListener {appendNumber(".")}

        btnAdd.setOnClickListener {setOperation("+")}
        btnSubtraction.setOnClickListener {setOperation("-")}
        btnMultiplication.setOnClickListener {setOperation("*")}
        btnDivision.setOnClickListener {setOperation("/")}
        btnPercentage.setOnClickListener {setOperation("%")}
        btnEqualTo.setOnClickListener { calculateResult() }
        btnClear.setOnClickListener { clearCalculator() }
        btnBackspace.setOnClickListener { deletNumber() }





    }

    private fun deletNumber() {

        val currentText = resultTextView.text.toString()

        if (currentText == "Error") {
            resultTextView.text = "0"
            isNewOperation = true
            return
        }

        if (currentText.length > 1) {
            resultTextView.text = currentText.dropLast(1)
        } else {
            resultTextView.text = "0"
            isNewOperation = true
        }



    }

    private fun clearCalculator() {
        firstNumber = 0.0
        secondNumber = 0.0
        operation = ""
        isNewOperation = true
        previousCalculationTextView.text = ""
        resultTextView.text = "0"
    }

    private fun calculateResult(){
        try {
            secondNumber = resultTextView.text.toString().toDouble()

            val result :Double = when(operation){
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*"-> firstNumber * secondNumber
                "/" -> if(secondNumber==0.0){
                    resultTextView.text = "Error"
                    isNewOperation = true

                    return

                }else{firstNumber / secondNumber}
                "%" -> (firstNumber * secondNumber)/100
                else -> secondNumber
            }
            previousCalculationTextView.text = "$firstNumber $operation $secondNumber  ="
            resultTextView.text = result.toString()
            isNewOperation = true


        }catch (e: Exception){
            resultTextView.text = "Error"
            isNewOperation = true


        }

    }

    private fun setOperation(operator: String) {
        try {
            firstNumber = resultTextView.text.toString().toDouble()
        }catch (e:Exception){
            firstNumber = 0.0
        }
        operation = operator
        isNewOperation = true
        previousCalculationTextView.text = "$firstNumber$operation"
        resultTextView.text = "0"


    }

    private fun appendNumber(number :String){
        val currentText = resultTextView.text.toString()
        if(number == "." && currentText.contains("."))return

        if(currentText == "0" && number != "."){
            resultTextView.text = number
            isNewOperation = false
            return
        }
        if (isNewOperation){
            resultTextView.text = number
            isNewOperation = false
        }else{
           resultTextView.text = "${resultTextView.text}$number"


        }
    }



}


