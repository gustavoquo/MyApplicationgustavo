package com.gustavo.myapplicationgustavo.presentation


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorScreen() {
    val bg = Color(0xFF0F172A)
    val displayBg = Color(0xFF111827)
    val btnDark = Color(0xFF1F2937)
    val btnGray = Color(0xFF334155)
    val btnOp = Color(0xFFF59E0B)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Display
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            color = displayBg,
            shape = RoundedCornerShape(16.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = "0",
                    fontSize = 42.sp,
                    color = Color.White,
                    textAlign = TextAlign.End
                )
            }
        }


        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CalcButton("AC", btnGray, Color.White, Modifier.weight(1f))
                CalcButton("+/-", btnGray, Color.White, Modifier.weight(1f))
                CalcButton("%", btnGray, Color.White, Modifier.weight(1f))
                CalcButton("÷", btnOp, Color(0xFF111827), Modifier.weight(1f))
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CalcButton("7", btnDark, Color.White, Modifier.weight(1f))
                CalcButton("8", btnDark, Color.White, Modifier.weight(1f))
                CalcButton("9", btnDark, Color.White, Modifier.weight(1f))
                CalcButton("×", btnOp, Color(0xFF111827), Modifier.weight(1f))
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CalcButton("4", btnDark, Color.White, Modifier.weight(1f))
                CalcButton("5", btnDark, Color.White, Modifier.weight(1f))
                CalcButton("6", btnDark, Color.White, Modifier.weight(1f))
                CalcButton("−", btnOp, Color(0xFF111827), Modifier.weight(1f))
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CalcButton("1", btnDark, Color.White, Modifier.weight(1f))
                CalcButton("2", btnDark, Color.White, Modifier.weight(1f))
                CalcButton("3", btnDark, Color.White, Modifier.weight(1f))
                CalcButton("+", btnOp, Color(0xFF111827), Modifier.weight(1f))
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CalcButton("0", btnDark, Color.White, Modifier.weight(2f))
                CalcButton(".", btnDark, Color.White, Modifier.weight(1f))
                CalcButton("=", btnOp, Color(0xFF111827), Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun CalcButton(
    text: String,
    bgColor: Color,
    textColor: Color,
    modifier: Modifier
) {
    Button(
        onClick = {  },
        modifier = modifier.height(64.dp),
        colors = ButtonDefaults.buttonColors(containerColor = bgColor),
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(text = text, fontSize = 22.sp, color = textColor)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun CalculatorScreenPreview() {
    MaterialTheme {
        CalculatorScreen()
    }
}
