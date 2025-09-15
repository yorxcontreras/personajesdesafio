package com.example.teste
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "lista_personagens") {

        // Rota para a tela inicial
        composable("lista_personagens") {
            TelaPersonagens(navController)
        }

        // Rota para a tela de detalhes, esperando um argumento (o ID do personagem)
        composable(
            "detalhes/{personagemId}",
            arguments = listOf(navArgument("personagemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val personagemId = backStackEntry.arguments?.getInt("personagemId")
            TelaDetalhes(navController, personagemId)
        }
    }
}