package com.example.teste

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.gson.Gson

// O Composable que representa a primeira tela. Ele recebe o NavController para poder navegar.
@Composable
fun TelaPersonagens(navController: NavHostController) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(listaDePersonagens) { personagem ->
            PersonagemCard(personagem) {
                // Ao clicar, navega para a tela de detalhes
                navController.navigate("detalhes/${personagem.id}")
            }
        }
    }
}

@Composable
fun PersonagemCard(personagem: Personagem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = personagem.nome, style = MaterialTheme.typography.headlineSmall)
            Text(text = "Espécie: ${personagem.especie}")
        }
    }
}