package com.example.teste
data class Personagem(
    val id: Int,
    val nome: String,
    val especie: String,
    val classe: String,
    val level: Int
)

// Lista de dados fictícios para o app
val listaDePersonagens = listOf(
    Personagem(
        id = 1,
        nome = "Legolas",
        especie = "Elfo",
        classe = "Ranger",
        level = 12
    ),
    Personagem(
        id = 2,
        nome = "Gimli",
        especie = "Anão",
        classe = "Guerreiro",
        level = 10
    ),
    Personagem(
        id = 3,
        nome = "Gandalf",
        especie = "Maia",
        classe = "Mago",
        level = 20
    )
)
