package com.veggie.handler.data.customer

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class CustomerRepository(
    private val customerDao: CustomerDao,
    private val transactionDao: CustomerTransactionDao
) {

    // 📜 Get all customers as Flow
    fun getAllCustomers(): Flow<List<Customer>> {
        return customerDao.getAllCustomers()
            .map { list -> list.map { it.toUi() } }
    }

    // 💰 Get total due of a single customer
    fun getCustomerDue(customerId: Int): Flow<Double> {
        return transactionDao.getCustomerDue(customerId)
    }

    // 💰 Get total due of all customers
    fun getAllCustomersTotalDue(): Flow<Double> {
        return transactionDao.getAllCustomersTotalDue()
    }

    // 🔍 Search customers by name
    fun searchCustomers(query: String): Flow<List<Customer>> {
        return combine(getAllCustomers(), kotlinx.coroutines.flow.flowOf(query)) { customers, q ->
            if (q.isBlank()) customers
            else customers.filter { it.name.contains(q, ignoreCase = true) }
        }
    }

    // ➕ Add a new customer
    suspend fun addCustomer(customer: Customer) {
        customerDao.insert(customer.toEntity())
    }

    // ✏️ Update an existing customer
    suspend fun updateCustomer(customer: Customer) {
        customerDao.update(customer.toEntity())
    }

    // ❌ Delete a customer
    suspend fun deleteCustomer(customer: Customer) {
        customerDao.delete(customer.toEntity())
    }

    // ➕ Add a transaction for a customer
    suspend fun addTransaction(transaction: CustomerTransactionEntity) {
        transactionDao.insert(transaction)
    }

    // ❌ Delete a transaction
    suspend fun deleteTransaction(transactionId: Long) {
        transactionDao.delete(transactionId.toInt())
    }
}