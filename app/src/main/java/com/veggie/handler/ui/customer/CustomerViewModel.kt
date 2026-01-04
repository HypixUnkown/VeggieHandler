package com.veggie.handler.ui.customer

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.veggie.handler.data.AppDatabase
import com.veggie.handler.data.customer.CustomerRepository
import com.veggie.handler.data.customer.Customer
import com.veggie.handler.data.customer.CustomerTransactionEntity
import com.veggie.handler.data.customer.TransactionType
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class CustomerViewModel(app: Application) : AndroidViewModel(app) {

    private val repository: CustomerRepository

    init {
        val db = AppDatabase.get(app)
        repository = CustomerRepository(db.customerDao(), db.customerTransactionDao())
    }

    // 🔍 Search text
    private val _search = MutableStateFlow("")
    val search = _search.asStateFlow()

    // 👥 Customers filtered by search
    val customers: StateFlow<List<Customer>> =
        repository.getAllCustomers()
            .combine(_search) { list, query ->
                if (query.isBlank()) list
                else list.filter { it.name.contains(query, ignoreCase = true) }
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    // 💰 Total due of all customers
    val totalDue: StateFlow<Double> =
        repository.getAllCustomersTotalDue()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0.0)

    // ➕ Add a new customer
    fun addCustomer(customer: Customer) = viewModelScope.launch {
        repository.addCustomer(customer)
    }

    // ✏ Update customer
    fun updateCustomer(customer: Customer) = viewModelScope.launch {
        repository.updateCustomer(customer)
    }

    // ❌ Delete customer
    fun deleteCustomer(customer: Customer) = viewModelScope.launch {
        repository.deleteCustomer(customer)
    }

    // 💸 Add PAYMENT (CREDIT) transaction
    fun addPayment(customerId: Int, amount: Double, note: String? = null) = viewModelScope.launch {
        repository.addTransaction(
            CustomerTransactionEntity(
                customerId = customerId,
                amount = amount,
                type = TransactionType.CREDIT,
                note = note ?: ""
            )
        )
    }

    // 📜 Get transactions for a customer
    fun getTransactions(customerId: Int) = repository.getTransactions(customerId)

    // 💰 Get single customer due
    fun getCustomerDue(customerId: Int) = repository.getCustomerDue(customerId)

    // 🔍 Update search text
    fun onSearch(text: String) {
        _search.value = text
    }
}