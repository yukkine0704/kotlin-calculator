package com.learningktln.calculator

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
import com.learningktln.calculator.ui.theme.CalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculatorScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier) {
    var expressionToCalculate by remember {mutableStateOf("")}
    var answer by remember {mutableStateOf("")}

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.End
    ){
        Text(
            text = expressionToCalculate,
            modifier = Modifier.fillMaxWidth().weight(1f)
        )
        Text(
            text = answer,
            modifier = Modifier.fillMaxWidth().weight(1f)
        )
        Spacer(
            Modifier.height(16.dp)
        )
        val layout = listOf(
            listOf ("C", "(",")", "/"),
            listOf("7","8","9","*"),
            listOf("6","5","4","-"),
            listOf("3","2","1","+"),
            listOf("0",".","DEL","=")
        )
        layout.forEach { rowSymbols ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ){
                rowSymbols.forEach{symbol ->
                    Button(
                        onClick = {
                            when(symbol){
                                "C"->{
                                    expressionToCalculate = ""
                                    answer = ""
                                }
                                "DEL"-> expressionToCalculate.dropLast(1)
                                "="-> answer = evaluateExpression(expressionToCalculate)
                                else ->{
                                    expressionToCalculate += symbol
                                    answer = ""
                                }
                            }
                        },
                        modifier = Modifier.weight(1f).aspectRatio(1f).padding(4.dp)
                    ){
                        Text(symbol)
                    }
                }
            }

        }
    }
}
