package com.veggie.handler.ui.stock

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.veggie.handler.data.AppDatabase
import com.veggie.handler.data.stock.toEntity
import com.veggie.handler.data.stock.toUi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class StockViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = AppDatabase.get(app).stockDao()

    // 🔍 Search text
    private val _search = MutableStateFlow("")
    val search: StateFlow<String> = _search.asStateFlow()

    // 📦 UI Stock List (filtered)
    val stocks: StateFlow<List<StockItem>> =
        combine(
            dao.getAllStock(),   // Flow<List<StockEntity>>
            search
        ) { entities, query ->

            entities
                .map { it.toUi() }
                .filter {
                    query.isBlank() ||
                            it.name.contains(query, ignoreCase = true)
                }

        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            emptyList()
        )

    // ⚖️ Total Weight = weight × quantity
    val totalWeight: StateFlow<Double> =
        stocks
            .map { list ->
                list.sumOf { it.weightKg * it.quantity }
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                0.0
            )

    // 💰 Total Value
    // (price × weight × quantity) + (₹20 × quantity)
    val totalValue: StateFlow<Double> =
        stocks
            .map { list ->
                list.sumOf { item ->
                    (item.buyPrice * item.weightKg * item.quantity) +
                            (20 * item.quantity)
                }
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                0.0
            )

    // 🔄 Search update
    fun onSearch(text: String) {
        _search.value = text
    }

    // ➕ Add
    fun addStock(item: StockItem) = viewModelScope.launch {
        dao.insert(item.toEntity())
    }

    // ✏️ Update
    fun updateStock(item: StockItem) = viewModelScope.launch {
        dao.update(item.toEntity())
    }

    // ❌ Delete
    fun deleteStock(item: StockItem) = viewModelScope.launch {
        dao.delete(item.toEntity())
    }
}