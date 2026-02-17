package com.example.myapplicationem

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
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

        val pantalla = findViewById<TextView>(R.id.pantalla)
        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)
        val btn6 = findViewById<Button>(R.id.btn6)
        val btn7 = findViewById<Button>(R.id.btn7)
        val btn8 = findViewById<Button>(R.id.btn8)
        val btn9 = findViewById<Button>(R.id.btn9)
        val btn0 = findViewById<Button>(R.id.btn0)
        val suma = findViewById<Button>(R.id.suma)
        val resta = findViewById<Button>(R.id.resta)
        val multi = findViewById<Button>(R.id.multi)
        val entre = findViewById<Button>(R.id.entre)
        val punto = findViewById<Button>(R.id.punto)
        val igual = findViewById<Button>(R.id.igual)
        val reseteo = findViewById<Button>(R.id.reset)

        btn1.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "1"
        }
        btn2.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "2"
        }
        btn3.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "3"
        }
        btn4.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "4"
        }
        btn5.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "5"
        }
        btn6.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "6"
        }
        btn7.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "7"
        }
        btn8.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "8"
        }
        btn9.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "9"
        }
        btn0.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "0"
        }
        suma.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "+"
        }
        resta.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "-"
        }
        entre.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "/"
        }
        multi.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "X"
        }
        punto.setOnClickListener {
            pantalla.text = pantalla.text.toString() + "."
        }
        reseteo.setOnClickListener {
            pantalla.text = null
        }
        igual.setOnClickListener {
            val valores = pantalla.text.toString().split("+","X","-","/",".")
            val resultado = eval(pantalla.text.toString())
            pantalla.text = resultado.toString()
            Log.v("igual","valores ${valores.toString()}")
        }
    }
    fun eval(str: String): Double {
        return object {
            var pos = -1
            var ch: Char? = null

            fun nextChar() {
                ch = if (++pos < str.length) str[pos] else null
            }

            fun eat(charToEat: Char): Boolean {
                while (ch == ' ') nextChar()
                if (ch == charToEat) {
                    nextChar()
                    return true
                }
                return false
            }

            fun parse(): Double {
                nextChar()
                val x = parseExpression()
                if (pos < str.length) throw RuntimeException("Introduzca un valor correcto")
                return x
            }

            fun parseExpression(): Double {
                var x = parseTerm()
                while (true) {
                    if (eat('+')) {
                        x += parseTerm()
                    } else if (eat('-')) {
                        x -= parseTerm()
                    } else {
                        return x
                    }
                }
            }

            fun parseTerm(): Double {
                var x = parseFactor()
                while (true) {
                    if (eat('X')) {
                        x *= parseFactor()
                    } else if (eat('/')) {
                        x /= parseFactor()
                    } else {
                        return x
                    }
                }
            }

            fun parseFactor(): Double {
                if (eat('+')) return parseFactor()
                if (eat('-')) return -parseFactor()

                val startPos = pos
                var x: Double

                if (ch != null && (ch!!.isDigit() || ch == '.')) {
                    while (ch != null && (ch!!.isDigit() || ch == '.')) nextChar()
                    x = str.substring(startPos, pos).toDouble()
                } else {
                    throw RuntimeException("Me esperaba un numero")
                }

                return x
            }
        }.parse()
    }

}