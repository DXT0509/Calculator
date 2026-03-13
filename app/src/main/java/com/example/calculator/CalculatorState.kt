package com.example.calculator

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.math.abs

/**
 * Simple calculator state for Compose UI.
 * - display: visible string
 * - supports digits, decimal point, + - * /, percent (as unary: current/100), clear, delete, equals
 */
class CalculatorState {
    var display by mutableStateOf("0")
        private set

    private var prev: Double? = null
    private var pendingOp: String? = null
    private var newEntry = true

    private fun currentValue(): Double {
        return display.toDoubleOrNull() ?: 0.0
    }

    fun inputDigit(d: String) {
        if (newEntry) {
            // start new entry
            display = if (d == "0") "0" else d
            newEntry = d == "0"
        } else {
            display = if (display == "0") d else display + d
        }
    }

    fun inputDecimal() {
        if (newEntry) {
            display = "0."
            newEntry = false
            return
        }
        if (!display.contains('.')) {
            display += "."
        }
    }

    fun clear() {
        display = "0"
        prev = null
        pendingOp = null
        newEntry = true
    }

    fun delete() {
        if (newEntry || display == "0") return
        if (display.length <= 1) {
            display = "0"
            newEntry = true
        } else {
            display = display.dropLast(1)
            // if result is just "-" then reset
            if (display == "-" ) {
                display = "0"
                newEntry = true
            }
        }
    }

    fun percent() {

        display += "%"
    }

    fun inputOperation(op: String) {
        display+=op

    }

    fun operation(op: String) {
        // if there's a pending operation and not starting new entry, compute first
        val cur = currentValue()
        if (prev == null) {
            prev = cur
        } else if (!newEntry) {
            // compute previous pending op
            prev = compute(prev!!, cur, pendingOp)
            display = formatResult(prev!!)
        }
        pendingOp = op
        newEntry = true
    }

    fun equals() {
        val cur = currentValue()
        if (pendingOp != null && prev != null) {
            val result = compute(prev!!, cur, pendingOp)
            display = formatResult(result)
            prev = null
            pendingOp = null
            newEntry = true
        } else {
            // nothing to do
            display = formatResult(cur)
            newEntry = true
        }
    }

    private fun compute(a: Double, b: Double, op: String?): Double {
        return when (op) {
            "+" -> a + b
            "-" -> a - b
            "*" -> a * b
            "/" -> if (b == 0.0) Double.NaN else a / b
            else -> b
        }
    }

    private fun formatResult(value: Double): String {
        if (value.isNaN() || value.isInfinite()) return "Error"
        // show integer without decimal when possible
        val longVal = value.toLong()
        return if (abs(value - longVal) < 1e-9) {
            longVal.toString()
        } else {
            // trim trailing zeros
            var s = value.toString()
            if (s.contains('.')) {
                s = s.trimEnd('0').trimEnd('.')
            }
            s
        }
    }
    fun calc(expr: String): String {
        val s = expr.replace(" ", "")
        if (s.isEmpty()) return "error"

        val tokens = mutableListOf<String>()
        var num = ""

        for (c in s) {
            when {
                c.isDigit() || c == '.' -> num += c

                c == '%' -> {
                    if (num.isEmpty()) return "error"
                    val v = num.toDoubleOrNull() ?: return "error"
                    num = (v / 100).toString()
                }

                c in "+-x/" -> {
                    if (num.isEmpty()) return "error"
                    tokens.add(num)
                    tokens.add(c.toString())
                    num = ""
                }

                else -> return "error"
            }
        }

        if (num.isEmpty()) return "error"
        tokens.add(num)

        val numbers = mutableListOf<Double>()
        val ops = mutableListOf<String>()

        for (i in tokens.indices) {
            if (i % 2 == 0) {
                numbers.add(tokens[i].toDoubleOrNull() ?: return "error")
            } else {
                ops.add(tokens[i])
            }
        }

        var i = 0
        while (i < ops.size) {
            if (ops[i] == "x" || ops[i] == "/") {
                val a = numbers[i]
                val b = numbers[i + 1]

                val r = if (ops[i] == "x") a * b else {
                    if (b == 0.0) return "error"
                    a / b
                }

                numbers[i] = r
                numbers.removeAt(i + 1)
                ops.removeAt(i)
            } else i++
        }

        var result = numbers[0]
        for (j in ops.indices) {
            result = if (ops[j] == "+") result + numbers[j + 1]
            else result - numbers[j + 1]
        }

        return BigDecimal(result)
            .setScale(4, RoundingMode.HALF_UP)
            .stripTrailingZeros()
            .toPlainString()
    }
}

