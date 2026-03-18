package com.davi.navegacaofluxotelasstart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.internal.composableLambda
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.davi.navegacaofluxotelasstart.screens.LoginScreen
import com.davi.navegacaofluxotelasstart.screens.PerfilScreen
import com.davi.navegacaofluxotelasstart.screens.menuScreen
import com.davi.navegacaofluxotelasstart.screens.pedidosScreen
import com.davi.navegacaofluxotelasstart.ui.theme.NavegacaoFluxoTelasStartTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacaoFluxoTelasStartTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination  = "Login",
                        exitTransition = {
                            slideOutOfContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                animationSpec = tween (1000)
                            )
                        },
                        enterTransition = {
                            slideIntoContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                animationSpec = tween(durationMillis = 1000)
                            )
                        }
                    ) {
                        composable(route = "login",
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                                    animationSpec = tween( 1000)
                                ) + fadeOut(animationSpec = tween(durationMillis = 1000))
                            }){ LoginScreen(navController = navController)}

                        composable(route = "menu") {menuScreen(navController = navController)}

                        composable(route = "perfil/{nome}/{idade}",
                            arguments = listOf(
                                navArgument(name = "nome"){
                                 type = NavType.StringType
                                },
                                navArgument( name = "idade"){
                                  type = NavType.IntType
                                }
                            )
                        ) { rota ->
                            val nome = rota.arguments?.getString("nome")
                            val idade = rota.arguments?.getInt("idade")

                            PerfilScreen(
                                navController = navController,
                                nome = nome!!,
                                idade = idade!!
                            )
                        }
                        composable(route = "pedidos?numeroPedido={numeroPedido}",
                            arguments = listOf(
                                navArgument("numeroPedido"){
                                    defaultValue = "Sem pedidos"
                                }
                            )
                        ){

                            val numeroPedido = it.arguments?.getString( "numeroPedido")

                        pedidosScreen(navController = navController,
                            numeroPedido = numeroPedido!!)}
                    }
                   //  LoginScreen()
                  // menuScreen()
                  //  PerfilScreen()
                  //  pedidosScreen()
                }
            }
        }
    }
}



