package com.clumzyforge.p1_jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHost
import com.clumzyforge.p1_jetpack.ui.theme.P1_JetpackTheme
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        installSplashScreen()

        enableEdgeToEdge()
        setContent {
            P1_JetpackTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Row(){}
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Greeting(
                            name = "Android",
                            modifier = Modifier.padding(innerPadding)
                        )

                        Zadanie1()

                    }
                }
            }
        }
    }
}

enum class Screens() {
    Main,
    Second,
    Third
}

@Composable
fun Zadanie1(
    //viewModel: OrderViewModel = viewModel(),
    navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = Screens.Main.name,
        modifier = Modifier.padding(10.dp)
    ) {
        composable(route = Screens.Main.name) {

        }
    }

    val counter = remember { mutableIntStateOf(0) }
    val image = remember { mutableStateOf(false) }

    CreateButton(text = "Dodaj") {
        counter.intValue++
    }

    CreateButton(text = "Odejmij") {
        counter.intValue--
    }

    ShowText(counter.intValue.toString())

    CreateButton(text = "Pokaż obrazek") {
        image.value = true
    }

    CreateButton(text = "Schowaj") {
        image.value = false
    }

    if(image.value) {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_background),
            contentDescription = "Image"
        )
    }
}

@Composable
fun MainScreen() {
    Column (modifier =
        Modifier
            .padding(24.dp)
            .fillMaxWidth()
            .background(Color.Gray)) {
        Text("Main Screen")
    }
}

@Composable
fun CreateButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
    ) {
        Text(text = text)
    }
}

@Composable
fun ShowText(text: String) {
    Text(text)
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    P1_JetpackTheme {
        Greeting("Android")
    }
}