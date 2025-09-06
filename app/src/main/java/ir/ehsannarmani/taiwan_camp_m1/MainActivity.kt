package ir.ehsannarmani.taiwan_camp_m1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import ir.ehsannarmani.taiwan_camp_m1.components.LocalNav
import ir.ehsannarmani.taiwan_camp_m1.components.Navigation
import ir.ehsannarmani.taiwan_camp_m1.ui.theme.Taiwancampm1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Taiwancampm1Theme(true) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()
                    CompositionLocalProvider(LocalNav provides navController) {
                        Navigation(
                            modifier=Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}

