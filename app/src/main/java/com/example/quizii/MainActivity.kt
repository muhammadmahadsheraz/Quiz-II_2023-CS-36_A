package com.example.quizii

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.quizii.screens.DetailScreen
import com.example.quizii.screens.HomeScreen
import com.example.quizii.screens.SplashScreen
import com.example.quizii.ui.theme.QuizIITheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            QuizIITheme {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "splash"
                ) {

                    composable("splash") {

                        SplashScreen {

                            navController.navigate("home") {

                                popUpTo("splash") {
                                    inclusive = true
                                }
                            }
                        }
                    }

                    composable("home") {

                        HomeScreen { article ->

                            navController.navigate(
                                "detail/" +
                                        Uri.encode(article.title) + "/" +
                                        Uri.encode(article.description ?: "") + "/" +
                                        Uri.encode(article.content ?: "") + "/" +
                                        Uri.encode(article.image ?: "") + "/" +
                                        Uri.encode(article.source.name) + "/" +
                                        Uri.encode(article.publishedAt) + "/" +
                                        Uri.encode(article.url)
                            )
                        }
                    }

                    composable(
                        route = "detail/{title}/{description}/{content}/{image}/{source}/{date}/{url}",
                        arguments = listOf(
                            navArgument("title") {
                                type = NavType.StringType
                            },
                            navArgument("description") {
                                type = NavType.StringType
                            },
                            navArgument("content") {
                                type = NavType.StringType
                            },
                            navArgument("image") {
                                type = NavType.StringType
                            },
                            navArgument("source") {
                                type = NavType.StringType
                            },
                            navArgument("date") {
                                type = NavType.StringType
                            },
                            navArgument("url") {
                                type = NavType.StringType
                            }
                        )
                    ) { backStackEntry ->

                        DetailScreen(
                            title = backStackEntry.arguments?.getString("title") ?: "",
                            description = backStackEntry.arguments?.getString("description") ?: "",
                            content = backStackEntry.arguments?.getString("content") ?: "",
                            image = backStackEntry.arguments?.getString("image") ?: "",
                            source = backStackEntry.arguments?.getString("source") ?: "",
                            date = backStackEntry.arguments?.getString("date") ?: "",
                            url = backStackEntry.arguments?.getString("url") ?: ""
                        )
                    }
                }
            }
        }
    }
}