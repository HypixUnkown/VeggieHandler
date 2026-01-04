package com.veggie.handler.ui.stock

import com.veggie.handler.data.stock.StockEntity

fun StockEntity.toUi() = StockItem(
    id = id,
    name = name,
    quantity = quantity,
    unit = unit,
    weightKg = weightKg,
    buyPrice = buyPrice
)

fun StockItem.toEntity() = StockEntity(
    id = id,
    name = name,
    quantity = quantity,
    unit = unit,
    weightKg = weightKg,
    buyPrice = buyPrice
)