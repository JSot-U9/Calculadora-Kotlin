package com.JulioSotelo.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import net.objecthunter.exp4j.ExpressionBuilder

// Archivo: MainActivity.kt
// Autor : Julio Cesar Sotelo Quispe
// Fecha : 24/08/2025
// Descripción: Esta clase representa la actividad principal realizada por la aplicacion.
class MainActivity : AppCompatActivity() {
    // Definimos las variables que vamos a utilizar para ingresar valores
    // en la calculadora (etInput) y mostrar el resultado (tvResult).
    private lateinit var etInput: EditText
    private lateinit var tvResult: TextView

    // La funcion onCreate nos ayuda a iniciar el programa.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // se hallan las variables dentro de la implementacion grafica:
        etInput = findViewById(R.id.etInput)
        tvResult = findViewById(R.id.tvResult)
        // se hallan los botones dentro de la implementacion grafica:
        val botones = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btnPlus, R.id.btnMinus, R.id.btnMul, R.id.btnDiv,
            R.id.btnDot, R.id.btnParenOpen, R.id.btnParenClose
        )

        // Condicional de los botones numéricos y operadores
        for (id in botones) {
            findViewById<Button>(id).setOnClickListener {
                etInput.text.insert(etInput.selectionStart, (it as Button).text)
            }
        }

        // funcion para el boton AC (All Clear)
        findViewById<Button>(R.id.btnAC).setOnClickListener {
            etInput.setText("")
            tvResult.text = "0"
        }

        // Boton de retroceso (Para borrar los caracteres ingresados):
        findViewById<Button>(R.id.btnBack).setOnClickListener {
            val pos = etInput.selectionStart
            if (pos > 0) etInput.text.delete(pos - 1, pos)
        }

        // Calcular el valor resultante
        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            calcular()
        }
    }

    private fun calcular() {
        val expresion = etInput.text.toString()
            .replace("÷", "/")
            .replace("×", "*")

        try {
            val resultado = ExpressionBuilder(expresion).build().evaluate()
            tvResult.text = resultado.toString()
        } catch (e: Exception) {
            // En caso de existir algun caracter no reconocido por la calculadora:
            tvResult.text = "Error"
        }
    }
}
