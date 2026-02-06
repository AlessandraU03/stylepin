package com.ale.stylepin.features.auth.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RegisterScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Registro", style = MaterialTheme.typography.headlineLarge)
        Button(onClick = onBack, modifier = Modifier.padding(top = 16.dp)) {
            Text("Volver al Login")
        }
    }
}