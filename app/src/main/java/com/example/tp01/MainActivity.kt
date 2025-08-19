package com.example.tp01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtNum1 = findViewById<EditText>(R.id.num1);
        val edtNum2 = findViewById<EditText>(R.id.num2);

        val btnAdd = findViewById<Button>(R.id.btnAdic)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMult)
        val btnDiv = findViewById<Button>(R.id.btnDiv)

        val btnOhm = findViewById<Button>(R.id.btnLeiDeOhm)

        val txtResult = findViewById<TextView>(R.id.txtResult);
        val txtResultOhm = findViewById<TextView>(R.id.txtViewOhm);

        btnOhm.setOnClickListener {
            val texto1 = edtNum1.text.toString()
            val texto2 = edtNum2.text.toString()

            if (texto1.isNotEmpty() && texto2.isNotEmpty()) {

                val valor1 = texto1.toDouble()
                val valor2 = texto2.toDouble()
                val resultado = valor1 * valor2

                txtResultOhm.text = "A tensão elétrica é de $resultado v"
            } else {
                txtResultOhm.text = "Por favor, insira os dois números."
            }
        }

        btnAdd.setOnClickListener {

            val texto1 = edtNum1.text.toString()
            val texto2 = edtNum2.text.toString()

            if (texto1.isNotEmpty() && texto2.isNotEmpty()) {
                val valor1 = texto1.toDouble()
                val valor2 = texto2.toDouble()
                val resultado = valor1 + valor2

                txtResult.text = "O resultado é $resultado"
            } else {
                txtResult.text = "Por favor, insira os dois números."
            }
        }

        btnSub.setOnClickListener {

            val texto1 = edtNum1.text.toString()
            val texto2 = edtNum2.text.toString()

            if (texto1.isNotEmpty() && texto2.isNotEmpty()) {
                val valor1 = texto1.toDouble()
                val valor2 = texto2.toDouble()
                val resultado = valor1 - valor2

                txtResult.text = "O resultado é $resultado"
            } else {
                txtResult.text = "Por favor, insira os dois números."
            }
        }

        btnMul.setOnClickListener {
            val texto1 = edtNum1.text.toString()
            val texto2 = edtNum2.text.toString()

            if (texto1.isNotEmpty() && texto2.isNotEmpty()) {
                val valor1 = texto1.toDouble()
                val valor2 = texto2.toDouble()
                val resultado = valor1 * valor2

                txtResult.text = "O resultado é $resultado"
            } else {
                txtResult.text = "Por favor, insira os dois números."
            }
        }

        btnDiv.setOnClickListener {
            val texto1 = edtNum1.text.toString()
            val texto2 = edtNum2.text.toString()

            if (texto1.isNotEmpty() && texto2.isNotEmpty()) {

                if (texto2.toString() == "0") {
                    txtResult.text = "Não é possível dividir por 0"

                } else {

                    val valor1 = texto1.toDouble()
                    val valor2 = texto2.toDouble()
                    val resultado = valor1 / valor2

                    txtResult.text = "O resultado é $resultado"

                }

            } else {
                txtResult.text = "Por favor, insira os dois números."
            }
        }
    }
}