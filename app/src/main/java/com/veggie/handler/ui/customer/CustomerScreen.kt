package com.veggie.handler.ui.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerScreen(
    onBack: () -> Unit,
    viewModel: CustomerViewModel = viewModel()
) {
    val scope = rememberCoroutineScope()
    var showAddDialog by remember { mutableStateOf(false) }
    var editingCustomer by remember { mutableStateOf<Customer?>(null) }

    val customers by viewModel.customers.collectAsState()
    val totalDue by viewModel.totalDue.collectAsState()
    val search by viewModel.search.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Customers") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true }
            ) {
                Icon(Icons.Default.Add, null)
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // 🔍 Search
            OutlinedTextField(
                value = search,
                onValueChange = viewModel::onSearch,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Search customer") }
            )

            // 💰 Total Due Card
            Card {
                Column(Modifier.padding(16.dp)) {
                    Text("Total Customer Due")
                    Text(
                        text = "₹$totalDue",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            // 👥 Customer List
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(customers) { customer ->

                    // Get due dynamically
                    var due by remember { mutableStateOf(0.0) }
                    LaunchedEffect(customer.id) {
                        viewModel.getCustomerDue(customer.id).collectLatest {
                            due = it
                        }
                    }

                    CustomerCard(
                        customer = customer.copy(dueAmount = due),
                        onClick = { editingCustomer = customer.copy(dueAmount = due) }
                    )
                }
            }
        }
    }

    // ➕ Add Customer
    if (showAddDialog) {
        AddCustomerDialog(
            onDismiss = { showAddDialog = false },
            onAdd = {
                viewModel.addCustomer(it)
                showAddDialog = false
            }
        )
    }

    // ✏ Edit / Add Payment
    editingCustomer?.let { customer ->
        EditCustomerDialog(
            customer = customer,
            onDismiss = { editingCustomer = null },
            onSave = {
                viewModel.updateCustomer(it)
                editingCustomer = null
            },
            onDelete = {
                viewModel.deleteCustomer(customer)
                editingCustomer = null
            },
            onAddPayment = { amount, note ->
                viewModel.addPayment(customer.id, amount, note)
            }
        )
    }
}