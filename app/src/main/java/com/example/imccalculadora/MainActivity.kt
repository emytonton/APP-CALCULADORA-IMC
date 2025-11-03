package com.example.imccalculadora
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.imccalculadora.ui.theme.IMCcalculadoraTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            IMCcalculadoraTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    BmiCalculatorScreen()
                }
            }
        }
    }
}


@Composable
fun BmiCalculatorScreen() {


    var weightInput by remember { mutableStateOf("") }
    var heightInput by remember { mutableStateOf("") }


    var bmiResult by remember { mutableStateOf<Double?>(null) }
    var bmiClassification by remember { mutableStateOf("") }
    var classificationColor by remember { mutableStateOf(Color.Black) }


    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),


        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Calcule o seu IMC!",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFE91E63)
        )


        OutlinedTextField(
            value = weightInput,
            onValueChange = { weightInput = it.replace(",", ".") },
            label = { Text("Peso (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = heightInput,
            onValueChange = { heightInput = it.replace(",", ".") },
            label = { Text("Altura (m)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )


        Button(
            onClick = {

                val weight = weightInput.toDoubleOrNull()
                var height = heightInput.toDoubleOrNull()


                if (weight != null && height != null && height > 0) {


                    if (height > 3.0) {
                        height = height / 100.0
                    }

                    val bmi = weight / (height * height)
                    bmiResult = bmi

                    val (classification, color) = getBmiClassification(bmi)
                    bmiClassification = classification
                    classificationColor = color

                } else {

                    bmiResult = null
                    bmiClassification = "Por favor, insira valores válidos."
                    classificationColor = Color(0xFFD32F2F)
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE91E63)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Calcular")
        }


        if (bmiClassification.isNotEmpty()) {


            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFFCE4EC),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .clip(RoundedCornerShape(8.dp))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                if(bmiResult != null) {
                    Text(
                        text = "Seu IMC: ${String.format("%.2f", bmiResult)}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF56001E)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }


                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Classificação: ",
                        fontSize = 18.sp,
                        color = Color(0xFF56001E)
                    )

                    Text(
                        text = bmiClassification,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = classificationColor,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

private fun getBmiClassification(bmi: Double): Pair<String, Color> {
    return when {
        bmi < 17 -> "Muito abaixo do peso" to Color(0xFFF48FB1)
        bmi < 18.5 -> "Abaixo do peso" to Color(0xFFF06292)
        bmi < 25 -> "Peso normal" to Color(0xFFEC407A)
        bmi < 30 -> "Acima do peso" to Color(0xFFE91E63)
        bmi < 35 -> "Obesidade I" to Color(0xFFD81B60)
        bmi < 40 -> "Obesidade II (severa)" to Color(0xFFC2185B)
        else -> "Obesidade III (mórbida)" to Color(0xFFAD1457)
    }
}



@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    IMCcalculadoraTheme {
        BmiCalculatorScreen()
    }
}

