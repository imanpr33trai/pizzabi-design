package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "cart_items")
data class CartItemEntity(
  @PrimaryKey val id: String,
  val menuItemId: String,
  val name: String,
  val detailsSummary: String,
  val unitPrice: Double,
  val quantity: Int,
  val isVegetarian: Boolean,
  val imageResId: Int,
  val imageUrl: String,
  val specialInstructions: String = "",
)

@Entity(tableName = "favorites")
data class FavoriteEntity(
  @PrimaryKey val menuItemId: String,
)

@Dao
interface PizzabiDao {
  @Query("SELECT * FROM cart_items")
  fun observeCartItems(): Flow<List<CartItemEntity>>

  @Query("SELECT * FROM cart_items WHERE id = :id LIMIT 1")
  suspend fun getCartItemById(id: String): CartItemEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertCartItem(item: CartItemEntity)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertCartItems(items: List<CartItemEntity>)

  @Query("DELETE FROM cart_items WHERE id = :id")
  suspend fun deleteCartItem(id: String)

  @Query("DELETE FROM cart_items")
  suspend fun clearCart()

  @Query("SELECT menuItemId FROM favorites")
  fun observeFavorites(): Flow<List<String>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun addFavorite(fav: FavoriteEntity)

  @Query("DELETE FROM favorites WHERE menuItemId = :menuItemId")
  suspend fun removeFavorite(menuItemId: String)
}

@Database(
  entities = [CartItemEntity::class, FavoriteEntity::class],
  version = 1,
  exportSchema = false,
)
abstract class PizzabiDatabase : RoomDatabase() {
  abstract fun pizzabiDao(): PizzabiDao

  companion object {
    @Volatile private var INSTANCE: PizzabiDatabase? = null

    fun getInstance(context: Context): PizzabiDatabase {
      return INSTANCE
        ?: synchronized(this) {
          val instance =
            Room.databaseBuilder(
                context.applicationContext,
                PizzabiDatabase::class.java,
                "pizzabi_local.db",
              )
              .build()
          INSTANCE = instance
          instance
        }
    }
  }
}
