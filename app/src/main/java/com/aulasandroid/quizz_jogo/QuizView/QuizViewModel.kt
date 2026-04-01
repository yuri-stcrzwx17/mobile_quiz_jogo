package com.aulasandroid.quizz_jogo.QuizView

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel

data class Pergunta(
    val enunciado: String,
    val opcoes: List<String>,
    val respostaCorreta: Int
)

class QuizViewModel : ViewModel() {
    // Desafio: Armazenar o nome do jogador
    var nomeJogador by mutableStateOf("")
    var acertos by mutableStateOf(0)
    var indiceAtual by mutableStateOf(0)
    var jogoFinalizado by mutableStateOf(false)

    // Perguntas (as melhores nego)
    val perguntas = listOf(
        Pergunta("Qual cantos veio do O`block", listOf("King Von", "XXXTENTACION", "TETO", "Baroes da Pisadinha"), 0),
        Pergunta("Na prova da interpol, tinha que falar uma palavra em Ingles, qual palavra usou em ingles?", listOf("Feijao com farinha", "Hi, how are you", "Olá como você está", "Beans with flour"), 3),
        Pergunta("Qual o melhor homem-aranha", listOf("Tobey Maguire", "Tom Holland", "Andrew Garfield", "Miles Morales"),2)
    )

    fun responder(indiceSelecionado: Int) {
        if (indiceSelecionado == perguntas[indiceAtual].respostaCorreta) {
            acertos++
        }

        if (indiceAtual < perguntas.size - 1) {
            indiceAtual++
        } else {
            jogoFinalizado = true
        }
    }

    fun reiniciar() {
        indiceAtual = 0
        acertos = 0
        jogoFinalizado = false
    }
}

