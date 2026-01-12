package dev.javiersantoyo.counterlivedata.counter.view

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import dev.javiersantoyo.counterlivedata.counter.viewmodel.CounterViewModel

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun CounterScreen() {
    val counterViewModel = CounterViewModel(LocalContext.current)
    Scaffold() { padding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier =
                Modifier
                    .padding(padding)
        ) {
            CounterValue(counterViewModel)
            CounterButtons(counterViewModel)
        }
    }
}