package ru.lyceum.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.lyceum.android.ui.theme.LyceumCourseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LyceumCourseTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        TextFieldExample()
                    }
                }
            }
        }
    }
}

enum class UiState(val message: String) {
    WRONG("Wrong password!"),
    SHORT("Password must be 6 digits or more"),
    SUCCESS("Password cofirmed!")
}

@Composable
fun TextFieldExample() {
    var firstPassword by remember { mutableStateOf("") }
    var secondPassword by remember { mutableStateOf("") }
    var state by remember { mutableStateOf<UiState?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp)
    ) {
        OutlinedTextField(
            value = firstPassword,
            onValueChange = { firstPassword = it },
            label = { Text("Password") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            )
        )

        OutlinedTextField(
            value = secondPassword,
            onValueChange = { secondPassword = it },
            label = { Text("Confirm password") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            )
        )

        Button(
            onClick = {
                state = if (firstPassword != secondPassword) {
                    UiState.WRONG
                } else if (firstPassword.length < 6) {
                    UiState.SHORT
                } else {
                    UiState.SUCCESS
                }
            },
            enabled = firstPassword.isNotBlank() && secondPassword.isNotBlank()
        ) {
            Text("Check")
        }

        state?.let {
            Text(it.message)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TextFieldExamplePreview() {
    TextFieldExample()
}