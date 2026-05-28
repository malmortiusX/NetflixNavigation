package me.fabiansuarez.compose.lab.netflixbasicnavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.screen.HomeScreen
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.screen.LoginScreen
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.screen.RegisterScreen
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.screen.RegisterStep2Screen
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.screen.RegisterStep3Screen
import me.fabiansuarez.compose.lab.netflixbasicnavigation.ui.theme.NetflixBasicNavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val myNavController = rememberNavController()

            NavHost(
                navController = myNavController,
                startDestination = Routes.LOGIN,
                modifier = Modifier.fillMaxSize()
            ){
                composable(route = Routes.LOGIN){
                    LoginScreen(
                        onClickSuscribirse = {
                            myNavController.navigate(Routes.REGISTER)
                        }
                    )
                }

                composable(route = Routes.REGISTER){
                    RegisterScreen(
                        onClickVolver = {
                            myNavController.popBackStack()
                        },
                        onClickSiguiente = {
                            myNavController.navigate(Routes.REGISTER2)
                        }
                    )
                }

                composable(route = Routes.REGISTER2){
                    RegisterStep2Screen(
                        onClickVolver = {
                            myNavController.popBackStack()
                        },
                        onClickSiguiente = {
                            myNavController.navigate(Routes.REGISTER2)
                        }
                    )
                }

                composable(route = Routes.REGISTER3){
                    RegisterStep3Screen(
                        onClickVolver = {
                            myNavController.popBackStack()
                        },
                        onClickSiguiente = {
                            myNavController.navigate(Routes.HOME)
                        }
                    )
                }

                composable(route = Routes.HOME){
                    HomeScreen()
                }
            }

        }
    }
}

object Routes {
    const val HOME = "home"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val REGISTER2 = "register_step_2"
    const val REGISTER3 = "register_step_3"
}