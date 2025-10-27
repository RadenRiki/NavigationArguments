package com.example.navigationarguments

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun HomeScreen(navController: NavHostController) {
    var productName by rememberSaveable { mutableStateOf("") }
    var quantityText by rememberSaveable { mutableStateOf("") }
    val ctx = LocalContext.current

    val pinkColor = Color(0xFFE91E63)
    val lightPinkColor = Color(0xFFFCE4EC)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Your Order Details",
            style = MaterialTheme.typography.titleMedium,
            color = pinkColor
        )
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = productName,
            onValueChange = { productName = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = { Text("Product Name") },
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = pinkColor,
                unfocusedIndicatorColor = pinkColor,
                focusedLabelColor = pinkColor,
                unfocusedLabelColor = pinkColor,
                cursorColor = pinkColor,
                focusedContainerColor = lightPinkColor,
                unfocusedContainerColor = lightPinkColor
            )
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = quantityText,
            onValueChange = { quantityText = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Quantity") },
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = pinkColor,
                unfocusedIndicatorColor = pinkColor,
                focusedLabelColor = pinkColor,
                unfocusedLabelColor = pinkColor,
                cursorColor = pinkColor,
                focusedContainerColor = lightPinkColor,
                unfocusedContainerColor = lightPinkColor
            )
        )

        Spacer(Modifier.height(20.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = {
                productName = ""
                quantityText = ""
            }) { Text("Clear") }

            Button(
                onClick = {
                    val qty = quantityText.toIntOrNull()
                    if (productName.isBlank() || qty == null) {
                        Toast.makeText(
                            ctx,
                            "Isi product name dan quantity (angka) dengan benar.",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {

                        navController.navigate(OrderDetails(productName = productName, quantity = qty))
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = pinkColor)
            ) { Text("Submit") }
        }
    }
}