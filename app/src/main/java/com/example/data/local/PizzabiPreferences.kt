package com.example.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.pizzabiDataStore by preferencesDataStore(name = "pizzabi_prefs")

class PizzabiPreferences(private val context: Context) {
  private object Keys {
    val DARK_THEME = booleanPreferencesKey("dark_theme")
    val PROMO_APPLIED = booleanPreferencesKey("promo_applied")
    val SELECTED_ADDRESS_ID = stringPreferencesKey("selected_address_id")
    val INITIAL_SEEDED = booleanPreferencesKey("initial_seeded")
    val DELIVERY_NOTE = stringPreferencesKey("delivery_note")
  }

  val isDarkTheme: Flow<Boolean> = context.pizzabiDataStore.data.map { it[Keys.DARK_THEME] ?: false }

  val isPromoApplied: Flow<Boolean> =
    context.pizzabiDataStore.data.map { it[Keys.PROMO_APPLIED] ?: true }

  val selectedAddressId: Flow<String> =
    context.pizzabiDataStore.data.map { it[Keys.SELECTED_ADDRESS_ID] ?: "addr_home" }

  val isInitialSeeded: Flow<Boolean> =
    context.pizzabiDataStore.data.map { it[Keys.INITIAL_SEEDED] ?: false }

  val customDeliveryNote: Flow<String?> =
    context.pizzabiDataStore.data.map { it[Keys.DELIVERY_NOTE] }

  suspend fun setDarkTheme(enabled: Boolean) {
    context.pizzabiDataStore.edit { it[Keys.DARK_THEME] = enabled }
  }

  suspend fun setPromoApplied(applied: Boolean) {
    context.pizzabiDataStore.edit { it[Keys.PROMO_APPLIED] = applied }
  }

  suspend fun setSelectedAddressId(addressId: String) {
    context.pizzabiDataStore.edit { it[Keys.SELECTED_ADDRESS_ID] = addressId }
  }

  suspend fun markInitialSeeded() {
    context.pizzabiDataStore.edit { it[Keys.INITIAL_SEEDED] = true }
  }

  suspend fun setCustomDeliveryNote(note: String) {
    context.pizzabiDataStore.edit { it[Keys.DELIVERY_NOTE] = note }
  }
}
