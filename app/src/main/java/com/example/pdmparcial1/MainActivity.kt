package com.example.pdmparcial1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pdm0126.taller1_00073523.Model

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                val vm: Model = Model()

                when (vm.currentScreen) {
                    "welcome" -> WelcomeScreen(vm)
                    "order" -> OrderScreen(vm)
                    //"resultOrder" -> ResultOrderScreen(vm)
                }
            }
        }
    }
}

@Composable
fun WelcomeScreen(vm: Model) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("OrderUp!", style = MaterialTheme.typography.headlineLarge)
        Text("Ordene ya!", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(32.dp))
        Spacer(Modifier.height(48.dp))
        Button(onClick = { vm.startOrder() }) { Text("Comienze su orden") }
    }
}

@Composable
fun OrderScreen(vm: Model) {
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Adaptive(200.dp),
        verticalItemSpacing = 4.dp,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        content = {

        },
        modifier = Modifier.fillMaxSize()
    )
}

@Composable
fun ProductOrderFinalScreen( vm: Model){

}

//Button(onClick = { vm.startQuiz() }) { Text("Reiniciar Quiz") }
