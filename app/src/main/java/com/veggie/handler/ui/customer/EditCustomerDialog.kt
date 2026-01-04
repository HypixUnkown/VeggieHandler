package com.veggie.handler.ui.customer

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp

@Composable
fun EditCustomerDialog(
    customer: Customer,
    onDismiss: () -> Unit,
    onSave: (Customer) -> Unit,
    onDelete: () -> Unit,
    onAddPayment: (amount: Double, note: String) -> Unit // new callback
) {
    var payment by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(customer.name) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

                // Show current due
                Text("Current Due: ₹${customer.dueAmount}", style = MaterialTheme.typography.bodyLarge)

                // Add Payment (CREDIT)
                OutlinedTextField(
                    value = payment,
                    onValueChange = { payment = it },
                    label = { Text("Add Payment") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )

                // Optional note for payment
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Note") }
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val amount = payment.toDoubleOrNull()
                    if (amount != null && amount > 0) {
                        onAddPayment(amount, note)
                    }
                    onSave(customer) // Save other info like name/phone/address if edited
                }
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDelete) {
                Text("Delete", color = MaterialTheme.colorScheme.error)
            }
        }
    )
}