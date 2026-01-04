package com.veggie.handler.data.stock

    import androidx.room.*
            import kotlinx.coroutines.flow.Flow

            @Dao
            interface StockDao {

                @Query("SELECT * FROM stock ORDER BY name ASC")
                fun getAllStock(): Flow<List<StockEntity>>

                @Insert(onConflict = OnConflictStrategy.REPLACE)
                suspend fun insert(stock: StockEntity)

                @Update
                suspend fun update(stock: StockEntity)

                @Delete
                suspend fun delete(stock: StockEntity)

                // 🔻 Reduce stock when billing
                @Query("""
        UPDATE stock
        SET quantity = quantity - :qty
        WHERE id = :stockId
    """)
                suspend fun reduceStock(stockId: Int, qty: Double)
            }