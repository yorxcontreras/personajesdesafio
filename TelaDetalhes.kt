package com.example.teste
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// O Composable para a segunda tela. Note que ele recebe um objeto 'Contato' completo, não uma string JSON.
@Composable
fun TelaDetalhes(navController: NavHostController, personagemId: Int?) {
    val personagem = listaDePersonagens.find { it.id == personagemId }

    if (personagem != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(text = "Nome: ${personagem.nome}", style = MaterialTheme.typography.headlineMedium)
            Text(text = "Espécie: ${personagem.especie}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Classe: ${personagem.classe}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Level: ${personagem.level}", style = MaterialTheme.typography.bodyLarge)

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { navController.popBackStack() }) {
                Text(text = "Voltar")
            }
        }
    } else {
        Text(text = "Personagem não encontrado.")
    }
}