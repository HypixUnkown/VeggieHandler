package com.veggie.handler.ui.stock

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun AddStockDialog(
    onDismiss: () -> Unit,
    onAdd: (StockItem) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("kg") }
    var weight by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    val qty = quantity.toIntOrNull()
    val wt = weight.toDoubleOrNull()
    val pr = price.toDoubleOrNull()

    val isValid =
        name.isNotBlank() &&
                qty != null && qty > 0 &&
                wt != null && wt > 0 &&
                pr != null && pr > 0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Stock") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

                OutlinedTextField(name, { name = it }, label = { Text("Name") })

                OutlinedTextField(
                    quantity,
                    { quantity = it },
                    label = { Text("Quantity (bags)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                OutlinedTextField(unit, { unit = it }, label = { Text("Unit") })

                OutlinedTextField(
                    weight,
                    { weight = it },
                    label = { Text("Weight per bag (kg)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )

                OutlinedTextField(
                    price,
                    { price = it },
                    label = { Text("Price per kg") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
            }
        },
        confirmButton = {
            Button(
                enabled = isValid,
                onClick = {
                    onAdd(
                        StockItem(
                            id = 0,
                            name = name.trim(),
                            quantity = qty!!,
                            unit = unit,
                            weightKg = wt!!,
                            buyPrice = pr!!
                        )
                    )
                }
            ) { Text("Add") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}