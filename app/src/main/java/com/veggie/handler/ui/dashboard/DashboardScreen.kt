package com.veggie.handler.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.veggie.handler.ui.navigation.NavRoutes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigate: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Veggie Handler") },
                actions = {
                    IconButton(onClick = { /* TODO Notifications */ }) {
                        Icon(
                            Icons.Default.Notifications,
                            contentDescription = "Notifications"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            // 🔹 Summary Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SummaryCard(
                    title = "Today's Sales",
                    amount = "₹12,500",
                    icon = Icons.Default.TrendingUp,
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )

                SummaryCard(
                    title = "Cash in Hand",
                    amount = "₹28,700",
                    icon = Icons.Default.AccountBalanceWallet,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SummaryCard(
                    title = "Customer Dues",
                    amount = "₹15,300",
                    icon = Icons.Default.People,
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )

                SummaryCard(
                    title = "Supplier Pending",
                    amount = "₹8,400",
                    icon = Icons.Default.LocalShipping,
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            }

            Spacer(Modifier.height(24.dp))

            // 🔹 Modules Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {

                item {
                    ModuleButton(
                        title = "Stock",
                        icon = Icons.Default.Inventory
                    ) {
                        onNavigate(NavRoutes.STOCK)
                    }
                }

                item {
                    ModuleButton(
                        title = "Billing",
                        icon = Icons.Default.ReceiptLong
                    ) {
                        onNavigate(NavRoutes.BILLING)
                    }
                }

                item {
                    ModuleButton(
                        title = "Customers",
                        icon = Icons.Default.People
                    ) {
                        onNavigate(NavRoutes.CUSTOMERS)
                    }
                }

                item {
                    ModuleButton(
                        title = "Suppliers",
                        icon = Icons.Default.LocalShipping
                    ) {
                        onNavigate(NavRoutes.SUPPLIERS)
                    }
                }

                item {
                    ModuleButton(
                        title = "Cash",
                        icon = Icons.Default.Calculate
                    ) {
                        onNavigate(NavRoutes.CASH_CALCULATOR)
                    }
                }

                item {
                    ModuleButton(
                        title = "Reports",
                        icon = Icons.Default.Assessment
                    ) {
                        onNavigate(NavRoutes.REPORTS)
                    }
                }

                item {
                    ModuleButton(
                        title = "Settings",
                        icon = Icons.Default.Settings
                    ) {
                        onNavigate(NavRoutes.SETTINGS)
                    }
                }
            }
        }
    }
}