package com.veggie.handler.ui.customer

    import androidx.compose.foundation.layout.*
            import androidx.compose.material3.*
            import androidx.compose.runtime.Composable
            import androidx.compose.ui.Modifier
            import androidx.compose.ui.unit.dp

            @Composable
            fun CustomerCard(
                customer: Customer,
                onClick: () -> Unit
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onClick
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = customer.name,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text("📞 ${customer.phone}")
                        Text(customer.address)

                        if (customer.dueAmount > 0) {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Due: ₹${customer.dueAmount}",
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }