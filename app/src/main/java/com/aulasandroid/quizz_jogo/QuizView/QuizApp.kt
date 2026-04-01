package com.aulasandroid.quizz_jogo.QuizView

import android.R.attr.contentDescription
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun MainQuizApp(viewModel: QuizViewModel) {
    var telaAtual by remember { mutableStateOf("home") }

    when (telaAtual) {
        "home" -> HomeScreen(viewModel) { telaAtual = "quiz" }
        "quiz" -> QuizScreen(viewModel) { telaAtual = "resultado" }
        "resultado" -> ResultScreen(viewModel) { telaAtual = "home" }
    }
}

@Composable
fun HomeScreen(viewModel: QuizViewModel, onStart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Spacer(modifier = Modifier.height(16.dp))

        // Título conforme solicitado no documento
        Text(text = "QUIZATRON 3000", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(32.dp))


        TextField(
            value = viewModel.nomeJogador,
            onValueChange = { viewModel.nomeJogador = it },
            label = { Text("Nome do Jogador") }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onStart,
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("COMECAR!")
        }
    }
}
// --- TELA DE PERGUNTAS ---
@Composable
fun QuizScreen(viewModel: QuizViewModel, onFinish: () -> Unit) {
    val pergunta = viewModel.perguntas[viewModel.indiceAtual]
    var selecionado by remember { mutableStateOf<Int?>(null) }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        // Indicador de progresso (ex: Pergunta 1 de 3)
        Text("Pergunta ${viewModel.indiceAtual + 1} de ${viewModel.perguntas.size}")

        Spacer(modifier = Modifier.height(24.dp))

        // Enunciado da pergunta
        Text(text = pergunta.enunciado, style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(32.dp))

        pergunta.opcoes.forEachIndexed { index, opcao ->
            // Lógica de cores do DESAFIO
            val containerColor = when {
                selecionado == null -> Color.White
                index == pergunta.respostaCorreta -> Color.Green
                index == selecionado -> Color.Red
                else -> Color.White
            }

            OutlinedButton(
                onClick = {
                    if (selecionado == null) {
                        selecionado = index
                        scope.launch {
                            delay(1000)
                            viewModel.responder(index)
                            if (viewModel.jogoFinalizado) onFinish()
                            selecionado = null
                        }
                    }
                },
                colors = ButtonDefaults.outlinedButtonColors(containerColor = containerColor),
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            ) {
                Text(text = opcao, color = Color.Black)
            }
        }
    }
}

// --- TELA DE RESULTADO ---
@Composable
fun ResultScreen(viewModel: QuizViewModel, onRestart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Z", style = MaterialTheme.typography.displayLarge)

        Spacer(modifier = Modifier.height(16.dp))

        // Exibe o nome do jogador conforme o desafio
        Text(text = "Bom trabalho, ${viewModel.nomeJogador}!", style = MaterialTheme.typography.headlineSmall)

        // Texto de acertos (ex: Você acertou 1 de 3 perguntas)
        Text(text = "Você acertou ${viewModel.acertos} de ${viewModel.perguntas.size} perguntas")

        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = {
            viewModel.reiniciar()
            onRestart()
        }) {
            Text("JOGAR NOVAMENTE")
        }
    }
}

