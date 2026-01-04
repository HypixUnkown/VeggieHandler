package com.veggie.handler.ui.customer

import com.veggie.handler.data.customer.CustomerEntity

fun CustomerEntity.toUi(): Customer {
    return Customer(
        id = id,
        name = name,
        phone = phone,
        address = address,
        dueAmount = dueAmount
    )
}

fun Customer.toEntity(): CustomerEntity {
    return CustomerEntity(
        id = id,
        name = name,
        phone = phone,
        address = address,
        dueAmount = dueAmount
    )
}