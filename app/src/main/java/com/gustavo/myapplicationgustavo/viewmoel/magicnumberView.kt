package com.gustavo.myapplicationgustavo.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.math.abs
import kotlin.random.Random

data class MagicNumberUiState(
    val rangeStart: Int = 1,
    val rangeEnd: Int = 20,
    val maxAttempts: Int = 10,
    val attempts: Int = 0,
    val livesLeft: Int = 10,
    val usedNumbers: List<Int> = emptyList(),
    val input: String = "",
    val message: String = "Escribe un número del 1 al 20",
    val won: Boolean = false,
    val gameOver: Boolean = false,
    val revealedNumber: Int? = null
)

class MagicNumberViewModel : ViewModel() {

    var uiState by mutableStateOf(MagicNumberUiState())
        private set

    private var target: Int = Random.nextInt(uiState.rangeStart, uiState.rangeEnd + 1)

    fun onInputChange(newValue: String) {
        val filtered = newValue.filter { it.isDigit() }
        uiState = uiState.copy(input = filtered)
    }

    fun onKeyPressed(label: String) {
        if (uiState.won || uiState.gameOver) return
        uiState = uiState.copy(input = label)
    }

    fun submitGuess() {
        if (uiState.won || uiState.gameOver) return

        val guess = uiState.input.toIntOrNull()
        if (guess == null) {
            uiState = uiState.copy(message = "Escribe un número válido ")
            return
        }

        if (guess !in uiState.rangeStart..uiState.rangeEnd) {
            uiState = uiState.copy(
                message = "Debe estar entre ${uiState.rangeStart} y ${uiState.rangeEnd}"
            )
            return
        }

        if (uiState.usedNumbers.contains(guess)) {
            uiState = uiState.copy(message = "Ya usaste el $guess  Prueba otro")
            return
        }


        if (guess == target) {
            uiState = uiState.copy(
                attempts = uiState.attempts + 1,
                usedNumbers = uiState.usedNumbers + guess,
                won = true,
                revealedNumber = target,
                message = " ¡Correcto! Era $target. Intentos: ${uiState.attempts + 1}",
                input = ""
            )
            return
        }

        val newAttempts = uiState.attempts + 1
        val newLives = (uiState.livesLeft - 1).coerceAtLeast(0)

        val hint = hotColdHint(guess, target)
        val dir = if (guess < target) " Más alto" else " Más bajo"


        if (newLives == 0 || newAttempts >= uiState.maxAttempts) {
            uiState = uiState.copy(
                attempts = newAttempts,
                livesLeft = 0,
                usedNumbers = uiState.usedNumbers + guess,
                gameOver = true,
                revealedNumber = target,
                message = " Sin vidas. El número era $target. Intentos: $newAttempts",
                input = ""
            )
            return
        }

        uiState = uiState.copy(
            attempts = newAttempts,
            livesLeft = newLives,
            usedNumbers = uiState.usedNumbers + guess,
            message = "$hint — $dir. Te quedan $newLives vidas.",
            input = ""
        )
    }

    fun resetGame() {
        target = Random.nextInt(uiState.rangeStart, uiState.rangeEnd + 1)
        uiState = uiState.copy(
            attempts = 0,
            livesLeft = uiState.maxAttempts,
            usedNumbers = emptyList(),
            input = "",
            won = false,
            gameOver = false,
            revealedNumber = null,
            message = "Nuevo juego: escribe un número del ${uiState.rangeStart} al ${uiState.rangeEnd}"
        )
    }

    private fun hotColdHint(guess: Int, target: Int): String {
        val diff = abs(guess - target)
        return when {
            diff >= 10 -> " Fríiio"
            diff in 6..9 -> " Frío"
            diff in 3..5 -> "️ Tibio"
            diff in 1..2 -> " Caliente"
            else -> "¡Hirviendo!"
        }
    }
}
