package com.veggie.handler.ui.stock

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StockCard(
    stock: StockItem,
    onClick: () -> Unit
) {
    val totalWeight = stock.weightKg * stock.quantity
    val totalCost =
        (stock.buyPrice * stock.weightKg * stock.quantity) +
                (20 * stock.quantity)

    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            Text(
                text = stock.name,
                style = MaterialTheme.typography.titleMedium
            )

            Text("Quantity: ${stock.quantity} ${stock.unit}")
            Text("Weight per bag: ${stock.weightKg} kg")

            Divider(modifier = Modifier.padding(vertical = 4.dp))

            Text("Total weight: $totalWeight kg")
            Text("Tax: ₹${20 * stock.quantity}")

            Text(
                text = "Total cost: ₹$totalCost",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}