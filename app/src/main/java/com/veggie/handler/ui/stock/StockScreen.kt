package com.veggie.handler.ui.stock

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StockScreen(
    viewModel: StockViewModel
) {
    var showAdd by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf<StockItem?>(null) }

    val search by viewModel.search.collectAsStateWithLifecycle()
    val stocks by viewModel.stocks.collectAsStateWithLifecycle()
    val totalValue by viewModel.totalValue.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            Column {
                TopAppBar(title = { Text("Stock") })

                OutlinedTextField(
                    value = search,
                    onValueChange = viewModel::onSearch,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    placeholder = { Text("Search stock…") },
                    singleLine = true
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAdd = true }) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // 📊 Summary
            StockSummaryCard(stocks = stocks)

            // 📦 Stock list
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(stocks, key = { it.id }) { stock ->
                    StockCard(stock) {
                        selected = stock
                    }
                }
            }
        }
    }

    // ➕ Add
    if (showAdd) {
        AddStockDialog(
            onDismiss = { showAdd = false },
            onAdd = {
                viewModel.addStock(it)
                showAdd = false
            }
        )
    }

    // ✏️ Edit
    selected?.let { stock ->
        EditStockDialog(
            stock = stock,
            onDismiss = { selected = null },
            onSave = {
                viewModel.updateStock(it)
                selected = null
            },
            onDelete = {
                viewModel.deleteStock(it)
                selected = null
            }
        )
    }
}