package com.example.ranum

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ranum.ui.theme.RanumTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RanumTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RanumUI(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun RanumUI(modifier:Modifier = Modifier){

    var firstInput by remember { mutableStateOf("") }
    var secondInput by remember {mutableStateOf("")}

    var firstValue = firstInput.toIntOrNull()?: 0
    val secondValue = secondInput.toIntOrNull()?: 0
    Column(
        modifier.fillMaxSize().background(Color(0xFFFEF7FF)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = stringResource(R.string.app_name),
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
        )
        Column(
            modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            UserTextField(
                label= "Up To",
                value = secondInput,
                onValueChange = {
                    secondInput = it
                }
            )

            UserTextField(
                label= "From",
                value = firstInput,
                onValueChange = {
                    firstInput = it
                }
            )


        }
        Spacer(
            modifier
        )
        val random: Int
        if (firstValue<secondValue){
            random = (firstValue..secondValue).random()
        }
        else{
            random = 0
        }
        var phase by remember{mutableStateOf(0)}
        Button(
            onClick = {
                phase ++
            }
        ) {
            Text("Generate")
        }
        Spacer(
            modifier
        )
        if (phase>0){
            Text(
                text = "$random",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Composable
fun UserTextField(
    label: String,
    value: String,
    onValueChange : (String) -> Unit,
    modifier:Modifier = Modifier
){
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(label)
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = modifier.padding(20.dp)
    )
}

