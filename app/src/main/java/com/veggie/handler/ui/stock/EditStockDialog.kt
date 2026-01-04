package com.veggie.handler.ui.stock

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun EditStockDialog(
    stock: StockItem,
    onDismiss: () -> Unit,
    onSave: (StockItem) -> Unit,
    onDelete: (StockItem) -> Unit
) {
    var quantity by remember { mutableStateOf(stock.quantity.toString()) }
    var weight by remember { mutableStateOf(stock.weightKg.toString()) }
    var price by remember { mutableStateOf(stock.buyPrice.toString()) }

    val qty = quantity.toIntOrNull()
    val wt = weight.toDoubleOrNull()
    val pr = price.toDoubleOrNull()

    val isValid =
        qty != null && qty > 0 &&
                wt != null && wt > 0 &&
                pr != null && pr > 0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Stock") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

                OutlinedTextField(
                    quantity,
                    { quantity = it },
                    label = { Text("Quantity (bags)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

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
                    onSave(
                        stock.copy(
                            quantity = qty!!,
                            weightKg = wt!!,
                            buyPrice = pr!!
                        )
                    )
                }
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = { onDelete(stock) }) {
                Text("Delete", color = MaterialTheme.colorScheme.error)
            }
        }
    )
}