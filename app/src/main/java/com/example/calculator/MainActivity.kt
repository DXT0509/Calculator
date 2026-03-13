package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculator.ui.theme.CalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorTheme {
                    Greeting()

            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    var calc = remember { CalculatorState() }
    var res = remember { mutableStateOf("0") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = calc.display,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,

            )
        }
        Spacer(modifier = Modifier.height(16.dp) )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = res.value,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            CalcButton("C", {calc.clear()}, Modifier.weight(1f), Color(0xFFFF5722))
            CalcButton("DEL", {calc.delete()}, Modifier.weight(1f), Color(0xFFFF5722))
            CalcButton("%", {calc.percent()}, Modifier.weight(1f), Color(0xFFFF5722))
            CalcButton("/", {calc.inputOperation("/")}, Modifier.weight(1f), Color(0xFFFF5722))
        }
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            CalcButton("7", {calc.inputDigit("7")}, Modifier.weight(1f))
            CalcButton("8", {calc.inputDigit("8")}, Modifier.weight(1f))
            CalcButton("9", {calc.inputDigit("9")}, Modifier.weight(1f))
            CalcButton("x", {calc.inputOperation("x")}, Modifier.weight(1f), Color(0xFFFF5722))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            CalcButton("4", {calc.inputDigit("4")}, Modifier.weight(1f))
            CalcButton("5", {calc.inputDigit("5")}, Modifier.weight(1f))
            CalcButton("6", {calc.inputDigit("6")}, Modifier.weight(1f))
            CalcButton("-", {calc.inputOperation("-")}, Modifier.weight(1f), Color(0xFFFF5722))
        }
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            CalcButton("1", {calc.inputDigit("1")}, Modifier.weight(1f))
            CalcButton("2", {calc.inputDigit("2")}, Modifier.weight(1f))
            CalcButton("3", {calc.inputDigit("3")}, Modifier.weight(1f))
            CalcButton("+", {calc.inputOperation("+")}, Modifier.weight(1f), Color(0xFFFF5722))
        }
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            CalcButton("00", {calc.inputDigit("0")}, Modifier.weight(1f))
            CalcButton("0", {calc.inputDigit("0")}, Modifier.weight(1f))
            CalcButton(".", {calc.inputDecimal()}, Modifier.weight(1f))
            CalcButton("=", {res.value = calc.calc(calc.display)}, Modifier.weight(1f), Color(0xFFFF5722))
        }
    }
}
@Composable
fun CalcButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = Color.Gray
) {
    Button(
        onClick = onClick,
        modifier = modifier.size(85.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Text(
            text = text,
            fontSize = 20.sp
        )
    }
}




