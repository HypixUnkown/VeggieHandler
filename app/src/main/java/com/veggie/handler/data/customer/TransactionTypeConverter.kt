package com.veggie.handler.data.customer

import androidx.room.TypeConverter

class TransactionTypeConverter {

    private val values = TransactionType.values()

    @TypeConverter
    fun toInt(type: TransactionType): Int = type.ordinal

    @TypeConverter
    fun fromInt(value: Int): TransactionType =
        values.getOrElse(value) { TransactionType.DEBIT }
}