package com.veggie.handler.ui.stock

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StockSummaryCard(stocks: List<StockItem>) {

    val totalItems = stocks.size
    val totalBags = stocks.sumOf { it.quantity }
    val totalWeight = stocks.sumOf { it.totalWeight }
    val totalValue = stocks.sumOf { it.totalValue }

    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text("Stock Summary", style = MaterialTheme.typography.titleMedium)

            Divider()

            Text("Items: $totalItems")
            Text("Total Bags: $totalBags")
            Text("Total Weight: $totalWeight kg")

            Spacer(Modifier.height(6.dp))

            Text(
                "Total Value: ₹$totalValue",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}