package com.example.navigationsample

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FirstScreen(navigationToSecondScreen: (String, Int) -> Unit) {

    val name = remember { mutableStateOf("") }
    val age = remember { mutableStateOf("") }

    val nameError = remember { mutableStateOf(false) }
    val ageError = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("This is the First Screen", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name.value,
            onValueChange = {
                // allow only letters
                if (it.all { ch -> ch.isLetter() || ch.isWhitespace() }) {
                    name.value = it
                    nameError.value = false
                }
            },
            label = { Text("Name *") },
            placeholder = { Text("Enter your name") },
            isError = nameError.value
        )
        if (nameError.value) {
            Text(
                text = "Name is required and must contain only letters",
                color = androidx.compose.ui.graphics.Color.Red,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = age.value,
            onValueChange = {
                if (it.all { ch -> ch.isDigit() }) {
                    age.value = it
                    ageError.value = false
                }
            },
            label = { Text("Age *") },
            placeholder = { Text("Enter your age") },
            isError = ageError.value,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        if (ageError.value) {
            Text(
                text = "Age is required and must be a valid number",
                color = androidx.compose.ui.graphics.Color.Red,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                var valid = true

                if (name.value.isBlank()) {
                    nameError.value = true
                    valid = false
                }

                if (age.value.isBlank()) {
                    ageError.value = true
                    valid = false
                }

                if (valid) {
                    val ageInt = age.value.toIntOrNull() ?: 0
                    navigationToSecondScreen(name.value, ageInt)
                }
            }
        ) {
            Text("Go to Second Screen")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun FirstPreview(){
    FirstScreen{_,_-> }
}