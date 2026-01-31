package com.gustavo.myapplicationgustavo.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HangmanScreen(vm: MagicNumberViewModel = viewModel()) {
    val bg = Color(0xFF0F172A)
    val card = Color(0xFF111827)
    val key = Color(0xFF1F2937)
    val accent = Color(0xFFF59E0B)

    val state = vm.uiState
    val locked = state.won || state.gameOver

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Juego: numero magico",
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                modifier = Modifier.weight(1f),
                color = card,
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Intentos: ${state.attempts}/${state.maxAttempts}", color = Color.White)
                    Text("Vidas: ${state.livesLeft}/${state.maxAttempts}", color = Color(0xFFCBD5E1))

                    val usedText = if (state.usedNumbers.isEmpty()) "—"
                    else state.usedNumbers.joinToString(", ")

                    Text("numeros usados: $usedText", color = Color(0xFFCBD5E1))
                    Divider(color = Color(0xFF334155))
                    Text("Rango: ${state.rangeStart} - ${state.rangeEnd}", color = Color(0xFFCBD5E1), fontSize = 14.sp)
                }
            }

            Surface(
                modifier = Modifier.weight(1f),
                color = card,
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("numero", color = Color.White)

                    Text(
                        text = state.revealedNumber?.toString() ?: "?",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        fontSize = 42.sp,
                        color = Color.White
                    )

                    Text(
                        text = "Mensaje: ${state.message}",
                        color = Color(0xFFCBD5E1)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { vm.submitGuess() },
                            modifier = Modifier.weight(1f),
                            enabled = !locked,
                            colors = ButtonDefaults.buttonColors(containerColor = accent),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Probar", color = Color(0xFF111827))
                        }

                        OutlinedButton(
                            onClick = { vm.resetGame() },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Reiniciar")
                        }
                    }
                }
            }
        }

        OutlinedTextField(
            value = state.input,
            onValueChange = { vm.onInputChange(it) },
            label = { Text("elige un numero") },
            placeholder = { Text("Ej: 7") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            enabled = !locked
        )

        Text(
            text = "DEBUG input: ${state.input}",
            color = Color(0xFF94A3B8),
            fontSize = 12.sp
        )

        Text(
            text = "Teclado",
            color = Color.White,
            style = MaterialTheme.typography.titleMedium
        )

        KeyRow(keys = listOf("1","2","3","4","5","6"), keyColor = key, enabled = !locked, onKey = vm::onKeyPressed)
        KeyRow(keys = listOf("7","8","9","10","11","12"), keyColor = key, enabled = !locked, onKey = vm::onKeyPressed)
        KeyRow(keys = listOf("13","14","15","16","17","18"), keyColor = key, enabled = !locked, onKey = vm::onKeyPressed)
        KeyRow(keys = listOf("19","20"), keyColor = key, enabled = !locked, onKey = vm::onKeyPressed)
    }
}

@Composable
private fun KeyRow(
    keys: List<String>,
    keyColor: Color,
    enabled: Boolean,
    onKey: (String) -> Unit
) {
    val columns = 6

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        keys.forEach { label ->
            val font = if (label.length == 1) 22.sp else 18.sp

            Button(
                onClick = { onKey(label) },
                enabled = enabled,
                modifier = Modifier
                    .weight(1f)
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = keyColor),
                shape = RoundedCornerShape(9.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = label,
                    color = Color.White,
                    fontSize = font,
                    maxLines = 1,
                    softWrap = false,
                    textAlign = TextAlign.Center
                )
            }
        }

        repeat((columns - keys.size).coerceAtLeast(0)) {
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HangmanScreenPreview() {
    MaterialTheme {
        HangmanScreen()
    }
}
