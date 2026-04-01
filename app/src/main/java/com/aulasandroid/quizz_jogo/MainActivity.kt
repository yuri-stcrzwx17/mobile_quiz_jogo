package com.aulasandroid.quizz_jogo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.aulasandroid.quizz_jogo.QuizView.MainQuizApp
import com.aulasandroid.quizz_jogo.QuizView.QuizViewModel

class MainActivity : ComponentActivity() {

    // Inicializa a ViewModel para que os dados sobrevivam a rotações de tela
    private val quizViewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Aplica o tema do seu projeto
            MaterialTheme {
                // Um container que usa a cor de fundo do tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Chama a função principal que gerencia as trocas de tela
                    MainQuizApp(quizViewModel)
                }
            }
        }
    }
}