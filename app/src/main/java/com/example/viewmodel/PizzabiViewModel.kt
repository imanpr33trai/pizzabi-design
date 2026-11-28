package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.data.local.CartItemEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.PizzabiDatabase
import com.example.data.local.PizzabiPreferences
import com.example.model.AddressTag
import com.example.model.AppSettingsState
import com.example.model.CartItem
import com.example.model.CategoriesDesignMode
import com.example.model.CompletedOrderFeedbackState
import com.example.model.CrustBakePreference
import com.example.model.CrustOption
import com.example.model.DeliveryAddress
import com.example.model.DropOffPreference
import com.example.model.ExtraTopping
import com.example.model.FavoritesDesignMode
import com.example.model.LoyaltyActivityItem
import com.example.model.LoyaltyRewardsState
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.model.OrderSummaryItem
import com.example.model.OrdersDesignMode
import com.example.model.PairingItem
import com.example.model.PaymentOptionId
import com.example.model.PaymentSimulationOutcome
import com.example.model.PizzaSize
import com.example.model.ProfileDesignMode
import com.example.model.RefundDestinationMode
import com.example.model.SavedPaymentVaultState
import com.example.model.SearchDesignMode
import com.example.model.SortOption
import com.example.model.ThemeAppearanceMode
import com.example.model.TrackedOrder
import com.example.model.UserProfileAccountState
import com.example.model.VaultCardItem
import com.example.model.VaultUpiItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

data class CartPricingSummary(
  val itemCount: Int = 0,
  val subtotal: Double = 0.0,
  val promoDiscount: Double = 0.0,
  val pickupDiscount: Double = 0.0,
  val deliveryFee: Double = 0.0,
  val isFreeDeliveryUnlocked: Boolean = false,
  val amountToFreeDelivery: Double = 25.0,
  val deliveryProgress: Float = 0f,
  val tax: Double = 0.0,
  val totalPayable: Double = 0.0,
  val totalSavings: Double = 0.0,
)

data class CheckoutFlowState(
  val dropOffPreference: DropOffPreference = DropOffPreference.LEAVE_AT_DOOR,
  val chefInstructions: String = "Well done crust on pepperoni, eco cutlery requested",
  val isCurbsidePickup: Boolean = false,
  val selectedPaymentOption: PaymentOptionId = PaymentOptionId.UPI_SAVED,
  val paymentSimulationOutcome: PaymentSimulationOutcome = PaymentSimulationOutcome.SUCCESS,
  val lastPaymentReference: String = "pay_Nz82K194Lp",
  val lastPaymentErrorCode: String = "RZP_INSUFFICIENT_LIMIT",
  val attemptedOutOfRangeAddress: DeliveryAddress? = null,
  val editingAddress: DeliveryAddress? = null,
  val lastCompletedOrder: TrackedOrder = PizzabiCatalog.defaultActiveOrder,
)

data class DiscoveryAndSwitcherState(
  val categoriesDesignMode: CategoriesDesignMode = CategoriesDesignMode.GRID_2COL,
  val searchDesignMode: SearchDesignMode = SearchDesignMode.DEDICATED_SEARCH,
  val favoritesDesignMode: FavoritesDesignMode = FavoritesDesignMode.DEDICATED_FAVORITES,
  val ordersDesignMode: OrdersDesignMode = OrdersDesignMode.HUB_REDESIGN,
  val profileDesignMode: ProfileDesignMode = ProfileDesignMode.ACCOUNT_HUB,
  val isDesignSwitcherHidden: Boolean = false,
  val selectedCollectionId: String = "wood_fired_neapolitan",
  val recentSearches: List<String> = listOf("Truffle", "Hot Honey", "Garlic Knots", "Vegan"),
  val filterVeganOnly: Boolean = false,
  val filterGlutenFreeOnly: Boolean = false,
  val maxPriceFilter: Float = 30f,
  val minRatingFilter: Double? = null,
  val inStockSlotOnly: Boolean = true,
)

data class PizzabiUiState(
  val isDarkTheme: Boolean = false,
  val selectedCategory: MenuCategory = MenuCategory.ALL,
  val searchQuery: String = "",
  val sortOption: SortOption = SortOption.POPULAR,
  val filterVegetarianOnly: Boolean = false,
  val filterSpicyOnly: Boolean = false,
  val menuItems: List<MenuItem> = PizzabiCatalog.menuItems,
  val favorites: Set<String> =
    setOf("hot_honey_pepperoni", "margherita", "garlic_herb_knots", "tiramisu_al_forno"),
  val cartItems: List<CartItem> = emptyList(),
  val promoApplied: Boolean = true,
  val promoCode: String = "PIZZABI20",
  val pricing: CartPricingSummary = CartPricingSummary(),
  val selectedAddress: DeliveryAddress = PizzabiCatalog.savedAddresses.first(),
  val savedAddresses: List<DeliveryAddress> = PizzabiCatalog.savedAddresses,
  val activeOrder: TrackedOrder = PizzabiCatalog.defaultActiveOrder,
  val pastOrders: List<TrackedOrder> = PizzabiCatalog.defaultPastOrders,
  val checkout: CheckoutFlowState = CheckoutFlowState(),
  val discovery: DiscoveryAndSwitcherState = DiscoveryAndSwitcherState(),
  val account: UserProfileAccountState = UserProfileAccountState(),
  val appSettings: AppSettingsState = AppSettingsState(),
  val paymentVault: SavedPaymentVaultState =
    SavedPaymentVaultState(
      upis = PizzabiCatalog.defaultVaultUpis,
      cards = PizzabiCatalog.defaultVaultCards,
    ),
  val loyalty: LoyaltyRewardsState =
    LoyaltyRewardsState(
      perks = PizzabiCatalog.defaultHearthPerks,
      activity = PizzabiCatalog.defaultLoyaltyActivity,
    ),
  val receiptFeedback: CompletedOrderFeedbackState = CompletedOrderFeedbackState(),
  val selectedReceiptOrderNumber: String = "#PZB-87102",
  val selectedCancelledOrderNumber: String = "#PZB-82190",
  val toastMessage: String? = null,
)

class PizzabiViewModel(application: Application) : AndroidViewModel(application) {
  private val dao = PizzabiDatabase.getInstance(application).pizzabiDao()
  private val prefs = PizzabiPreferences(application)

  private val selectedCategory = MutableStateFlow(MenuCategory.ALL)
  private val searchQuery = MutableStateFlow("")
  private val sortOption = MutableStateFlow(SortOption.POPULAR)
  private val filterVeg = MutableStateFlow(false)
  private val filterSpicy = MutableStateFlow(false)
  private val activeOrder = MutableStateFlow(PizzabiCatalog.defaultActiveOrder)
  private val pastOrders = MutableStateFlow(PizzabiCatalog.defaultPastOrders)
  private val toastMessage = MutableStateFlow<String?>(null)
  private val savedAddresses = MutableStateFlow(PizzabiCatalog.savedAddresses)
  private val checkoutState = MutableStateFlow(CheckoutFlowState())
  private val discoveryState = MutableStateFlow(DiscoveryAndSwitcherState())
  private val accountState = MutableStateFlow(UserProfileAccountState())
  private val appSettingsState = MutableStateFlow(AppSettingsState())
  private val paymentVaultState =
    MutableStateFlow(
      SavedPaymentVaultState(
        upis = PizzabiCatalog.defaultVaultUpis,
        cards = PizzabiCatalog.defaultVaultCards,
      )
    )
  private val loyaltyState =
    MutableStateFlow(
      LoyaltyRewardsState(
        perks = PizzabiCatalog.defaultHearthPerks,
        activity = PizzabiCatalog.defaultLoyaltyActivity,
      )
    )
  private val receiptFeedbackState = MutableStateFlow(CompletedOrderFeedbackState())
  private val selectedReceiptOrderNumber = MutableStateFlow("#PZB-87102")
  private val selectedCancelledOrderNumber = MutableStateFlow("#PZB-82190")

  init {
    viewModelScope.launch {
      val seeded = prefs.isInitialSeeded.first()
      if (!seeded) {
        dao.insertCartItems(
          listOf(
            CartItemEntity(
              id = "seed_pepperoni",
              menuItemId = "hot_honey_pepperoni",
              name = "Hot Honey Cupped Pepperoni",
              detailsSummary = "12\" Medium, Charred Sourdough Crust, Extra Hot Honey Drizzle",
              unitPrice = 20.50,
              quantity = 1,
              isVegetarian = false,
              imageResId = R.drawable.img_pizza_pepperoni_1795872895235,
              imageUrl = PizzabiCatalog.PEPPERONI_URL,
            ),
            CartItemEntity(
              id = "seed_margherita",
              menuItemId = "margherita",
              name = "San Marzano Classic Margherita",
              detailsSummary = "12\" Medium, Fresh Basil, Buffalo Mozzarella",
              unitPrice = 16.50,
              quantity = 1,
              isVegetarian = true,
              imageResId = R.drawable.img_pizza_margherita_1795872894103,
              imageUrl = PizzabiCatalog.MARGHERITA_URL,
            ),
            CartItemEntity(
              id = "seed_knots",
              menuItemId = "garlic_herb_knots",
              name = "Garlic Herb Dough Knots",
              detailsSummary = "6 pcs, Warm Marinara Dip",
              unitPrice = 8.50,
              quantity = 1,
              isVegetarian = true,
              imageResId = R.drawable.img_garlic_knots_1795872894878,
              imageUrl = PizzabiCatalog.GARLIC_KNOTS_URL,
            ),
          )
        )
        listOf("hot_honey_pepperoni", "margherita", "garlic_herb_knots", "tiramisu_al_forno")
          .forEach { favId -> dao.addFavorite(FavoriteEntity(favId)) }
        prefs.markInitialSeeded()
      }

      val savedNote = prefs.customDeliveryNote.first()
      if (!savedNote.isNullOrBlank()) {
        activeOrder.value = activeOrder.value.copy(deliveryNote = savedNote)
      }
    }
  }

  private val filterStateFlow =
    combine(selectedCategory, searchQuery, sortOption, filterVeg, filterSpicy) {
      cat,
      query,
      sort,
      veg,
      spicy ->
      FilterSnapshot(cat, query, sort, veg, spicy)
    }

  private val persistentFlow =
    combine(
      dao.observeCartItems(),
      dao.observeFavorites(),
      prefs.isDarkTheme,
      prefs.isPromoApplied,
      prefs.selectedAddressId,
    ) { cartEntities, favIds, dark, promo, addrId ->
      PersistentSnapshot(cartEntities, favIds.toSet(), dark, promo, addrId)
    }

  private val orderAndAddressFlow =
    combine(activeOrder, pastOrders, savedAddresses, checkoutState, toastMessage) {
      liveOrder,
      history,
      addresses,
      checkout,
      toast ->
      OrderAndAddressSnapshot(liveOrder, history, addresses, checkout, toast)
    }

  private val accountAndPortalFlow =
    combine(
      accountState,
      appSettingsState,
      paymentVaultState,
      loyaltyState,
      combine(receiptFeedbackState, selectedReceiptOrderNumber, selectedCancelledOrderNumber) {
        feedback,
        receiptId,
        cancelledId ->
        Triple(feedback, receiptId, cancelledId)
      },
    ) { account, settings, vault, loyalty, receiptTriple ->
      AccountAndPortalSnapshot(
        account = account,
        appSettings = settings,
        paymentVault = vault,
        loyalty = loyalty,
        feedback = receiptTriple.first,
        selectedReceiptId = receiptTriple.second,
        selectedCancelledId = receiptTriple.third,
      )
    }

  val uiState: StateFlow<PizzabiUiState> =
    combine(
      filterStateFlow,
      persistentFlow,
      orderAndAddressFlow,
      discoveryState,
      accountAndPortalFlow,
    ) {
      filters,
      persistent,
      orderSnapshot,
      discovery,
      portal ->
      val cart =
        persistent.cartEntities.map {
          CartItem(
            id = it.id,
            menuItemId = it.menuItemId,
            name = it.name,
            detailsSummary = it.detailsSummary,
            unitPrice = it.unitPrice,
            quantity = it.quantity,
            isVegetarian = it.isVegetarian,
            imageResId = it.imageResId,
            imageUrl = it.imageUrl,
            specialInstructions = it.specialInstructions,
          )
        }
      val pricing =
        calculatePricing(
          items = cart,
          promoApplied = persistent.promoApplied,
          isCurbsidePickup = orderSnapshot.checkout.isCurbsidePickup,
        )
      val addresses = orderSnapshot.addresses
      val address =
        addresses.firstOrNull { it.id == persistent.selectedAddressId } ?: addresses.first()

      val filteredMenu =
        PizzabiCatalog.menuItems
          .filter { item ->
            val matchesCategory =
              filters.category == MenuCategory.ALL || item.category == filters.category
            val q = filters.query.trim()
            val matchesQuery =
              q.isEmpty() ||
                item.name.contains(q, ignoreCase = true) ||
                item.description.contains(q, ignoreCase = true) ||
                item.metaTag.contains(q, ignoreCase = true)
            val matchesVeg = !filters.vegOnly || item.isVegetarian
            val matchesSpicy = !filters.spicyOnly || item.isSpicy
            val matchesVegan = !discovery.filterVeganOnly || item.isVegan
            val matchesGf = !discovery.filterGlutenFreeOnly || item.isGlutenFree
            val matchesPrice = item.basePrice <= discovery.maxPriceFilter + 0.01f
            val matchesRating =
              discovery.minRatingFilter == null || item.rating >= discovery.minRatingFilter
            val matchesStock = !discovery.inStockSlotOnly || item.inStockNextSlot
            matchesCategory &&
              matchesQuery &&
              matchesVeg &&
              matchesSpicy &&
              matchesVegan &&
              matchesGf &&
              matchesPrice &&
              matchesRating &&
              matchesStock
          }
          .let { list ->
            when (filters.sortOption) {
              SortOption.POPULAR -> list
              SortOption.TOP_RATED -> list.sortedByDescending { it.rating }
              SortOption.PRICE_LOW -> list.sortedBy { it.basePrice }
              SortOption.PRICE_HIGH -> list.sortedByDescending { it.basePrice }
              SortOption.FASTEST -> list.sortedBy { it.prepMinutes }
            }
          }

      val resolvedAppearance =
        if (portal.appSettings.themeAppearance == ThemeAppearanceMode.OS_MATCH) {
          portal.appSettings
        } else {
          portal.appSettings.copy(
            themeAppearance =
              if (persistent.darkTheme) ThemeAppearanceMode.NOCTURNAL
              else ThemeAppearanceMode.WARM_IVORY
          )
        }

      PizzabiUiState(
        isDarkTheme = persistent.darkTheme,
        selectedCategory = filters.category,
        searchQuery = filters.query,
        sortOption = filters.sortOption,
        filterVegetarianOnly = filters.vegOnly,
        filterSpicyOnly = filters.spicyOnly,
        menuItems = filteredMenu,
        favorites = persistent.favorites,
        cartItems = cart,
        promoApplied = persistent.promoApplied,
        pricing = pricing,
        selectedAddress = address,
        savedAddresses = addresses,
        activeOrder = orderSnapshot.liveOrder,
        pastOrders = orderSnapshot.history,
        checkout = orderSnapshot.checkout,
        discovery = discovery,
        account = portal.account,
        appSettings = resolvedAppearance,
        paymentVault = portal.paymentVault,
        loyalty = portal.loyalty,
        receiptFeedback = portal.feedback,
        selectedReceiptOrderNumber = portal.selectedReceiptId,
        selectedCancelledOrderNumber = portal.selectedCancelledId,
        toastMessage = orderSnapshot.toast,
      )
    }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PizzabiUiState(),
      )

  fun toggleTheme() {
    val nextDark = !uiState.value.isDarkTheme
    appSettingsState.value =
      appSettingsState.value.copy(
        themeAppearance =
          if (nextDark) ThemeAppearanceMode.NOCTURNAL else ThemeAppearanceMode.WARM_IVORY
      )
    viewModelScope.launch { prefs.setDarkTheme(nextDark) }
  }

  fun selectCategory(category: MenuCategory) {
    selectedCategory.value = category
  }

  fun updateSearchQuery(query: String) {
    searchQuery.value = query
  }

  fun updateSortOption(option: SortOption) {
    sortOption.value = option
  }

  fun toggleVegetarianFilter() {
    filterVeg.value = !filterVeg.value
  }

  fun toggleSpicyFilter() {
    filterSpicy.value = !filterSpicy.value
  }

  fun resetFilters() {
    filterVeg.value = false
    filterSpicy.value = false
    sortOption.value = SortOption.POPULAR
    selectedCategory.value = MenuCategory.ALL
    searchQuery.value = ""
    discoveryState.value =
      discoveryState.value.copy(
        filterVeganOnly = false,
        filterGlutenFreeOnly = false,
        maxPriceFilter = 30f,
        minRatingFilter = null,
        inStockSlotOnly = true,
      )
  }

  fun resetMenuFiltersOnly() {
    filterVeg.value = false
    filterSpicy.value = false
    sortOption.value = SortOption.POPULAR
    discoveryState.value =
      discoveryState.value.copy(
        filterVeganOnly = false,
        filterGlutenFreeOnly = false,
        maxPriceFilter = 30f,
        minRatingFilter = null,
        inStockSlotOnly = true,
      )
  }

  fun toggleVeganFilter() {
    discoveryState.value =
      discoveryState.value.copy(filterVeganOnly = !discoveryState.value.filterVeganOnly)
  }

  fun toggleGlutenFreeFilter() {
    discoveryState.value =
      discoveryState.value.copy(filterGlutenFreeOnly = !discoveryState.value.filterGlutenFreeOnly)
  }

  fun setMaxPriceFilter(maxPrice: Float) {
    discoveryState.value = discoveryState.value.copy(maxPriceFilter = maxPrice.coerceIn(10f, 30f))
  }

  fun setMinRatingFilter(minRating: Double?) {
    discoveryState.value = discoveryState.value.copy(minRatingFilter = minRating)
  }

  fun toggleInStockSlotOnly() {
    discoveryState.value =
      discoveryState.value.copy(inStockSlotOnly = !discoveryState.value.inStockSlotOnly)
  }

  fun setCategoriesDesignMode(mode: CategoriesDesignMode) {
    discoveryState.value = discoveryState.value.copy(categoriesDesignMode = mode)
    showToast("Categories view: ${mode.label}")
  }

  fun setSearchDesignMode(mode: SearchDesignMode) {
    discoveryState.value = discoveryState.value.copy(searchDesignMode = mode)
    showToast("Search style: ${mode.label}")
  }

  fun setFavoritesDesignMode(mode: FavoritesDesignMode) {
    discoveryState.value = discoveryState.value.copy(favoritesDesignMode = mode)
    showToast("Favorites style: ${mode.label}")
  }

  fun setOrdersDesignMode(mode: OrdersDesignMode) {
    discoveryState.value = discoveryState.value.copy(ordersDesignMode = mode)
    showToast("Orders style: ${mode.label}")
  }

  fun setProfileDesignMode(mode: ProfileDesignMode) {
    discoveryState.value = discoveryState.value.copy(profileDesignMode = mode)
    showToast("Profile style: ${mode.label}")
  }

  fun setDesignSwitcherHidden(hidden: Boolean) {
    discoveryState.value = discoveryState.value.copy(isDesignSwitcherHidden = hidden)
  }

  fun selectCollection(collectionId: String) {
    discoveryState.value = discoveryState.value.copy(selectedCollectionId = collectionId)
  }

  fun addRecentSearch(query: String) {
    val clean = query.trim()
    if (clean.isEmpty()) return
    val updated = (listOf(clean) + discoveryState.value.recentSearches.filterNot {
      it.equals(clean, ignoreCase = true)
    }).take(6)
    discoveryState.value = discoveryState.value.copy(recentSearches = updated)
  }

  fun removeRecentSearch(query: String) {
    discoveryState.value =
      discoveryState.value.copy(
        recentSearches = discoveryState.value.recentSearches.filterNot {
          it.equals(query, ignoreCase = true)
        }
      )
  }

  fun clearRecentSearches() {
    discoveryState.value = discoveryState.value.copy(recentSearches = emptyList())
  }

  fun selectAddress(address: DeliveryAddress) {
    viewModelScope.launch {
      prefs.setSelectedAddressId(address.id)
      checkoutState.value = checkoutState.value.copy(isCurbsidePickup = false)
      activeOrder.value =
        activeOrder.value.copy(address = address.street, deliveryNote = address.instructions)
      showToast("Delivering to ${address.label}")
    }
  }

  fun setDropOffPreference(preference: DropOffPreference) {
    checkoutState.value = checkoutState.value.copy(dropOffPreference = preference)
    showToast("Drop-off set: ${preference.label}")
  }

  fun updateChefInstructions(instructions: String) {
    checkoutState.value = checkoutState.value.copy(chefInstructions = instructions.trim())
    showToast("Chef's instructions updated")
  }

  fun startAddingNewAddress() {
    checkoutState.value = checkoutState.value.copy(editingAddress = null)
  }

  fun startEditingAddress(address: DeliveryAddress) {
    checkoutState.value = checkoutState.value.copy(editingAddress = address)
  }

  fun saveDeliveryAddress(
    existingId: String?,
    recipientName: String,
    phone: String,
    apartment: String,
    street: String,
    locality: String,
    cityState: String,
    postalCode: String,
    instructions: String,
    tag: AddressTag,
    setAsDefault: Boolean,
    distanceMiles: Double,
  ): DeliveryAddress {
    val label =
      when (tag) {
        AddressTag.HOME -> "HOME"
        AddressTag.WORK -> "WORK / STUDIO"
        AddressTag.OTHER -> "OTHER"
      }
    val combinedStreet =
      if (apartment.isNotBlank() && !street.contains(apartment, ignoreCase = true)) {
        "$street, $apartment"
      } else {
        street
      }
    val newId = existingId ?: "addr_${System.currentTimeMillis()}"
    val saved =
      DeliveryAddress(
        id = newId,
        label = label,
        street = combinedStreet.trim(),
        instructions = instructions.trim().ifEmpty { "Leave at front door." },
        recipientName = recipientName.trim().ifEmpty { "Alex Rivera" },
        phone = phone.trim().ifEmpty { "+1 (555) 019-2834" },
        apartment = apartment.trim(),
        locality = locality.trim().ifEmpty { "Springfield Heights" },
        cityState = cityState.trim().ifEmpty { "Springfield, OR" },
        postalCode = postalCode.trim().ifEmpty { "97477" },
        tag = tag,
        isDefault = setAsDefault,
        distanceMiles = distanceMiles,
      )

    val currentList = savedAddresses.value
    val updatedList =
      if (existingId != null && currentList.any { it.id == existingId }) {
        currentList.map { addr ->
          when {
            addr.id == existingId -> saved
            setAsDefault -> addr.copy(isDefault = false)
            else -> addr
          }
        }
      } else {
        val cleared =
          if (setAsDefault) currentList.map { it.copy(isDefault = false) } else currentList
        listOf(saved) + cleared
      }
    savedAddresses.value = updatedList

    if (saved.isWithinDeliveryRadius) {
      viewModelScope.launch { prefs.setSelectedAddressId(saved.id) }
      checkoutState.value =
        checkoutState.value.copy(
          editingAddress = null,
          isCurbsidePickup = false,
          attemptedOutOfRangeAddress = null,
        )
      showToast("Saved ${saved.label} address")
    } else {
      checkoutState.value =
        checkoutState.value.copy(
          editingAddress = null,
          attemptedOutOfRangeAddress = saved,
        )
    }
    return saved
  }

  fun deleteDeliveryAddress(addressId: String) {
    val current = savedAddresses.value
    if (current.size <= 1) {
      showToast("At least one saved location is required")
      return
    }
    val updated = current.filterNot { it.id == addressId }
    savedAddresses.value = updated
    if (uiState.value.selectedAddress.id == addressId) {
      selectAddress(updated.first())
    } else {
      showToast("Address removed")
    }
  }

  fun setAttemptedOutOfRangeAddress(address: DeliveryAddress) {
    checkoutState.value = checkoutState.value.copy(attemptedOutOfRangeAddress = address)
  }

  fun switchToCurbsidePickup() {
    checkoutState.value = checkoutState.value.copy(isCurbsidePickup = true)
    showToast("Switched to Curbside Pickup (10% off applied!)")
  }

  fun setDeliveryMode() {
    checkoutState.value = checkoutState.value.copy(isCurbsidePickup = false)
  }

  fun selectPaymentOption(option: PaymentOptionId) {
    checkoutState.value = checkoutState.value.copy(selectedPaymentOption = option)
  }

  fun setPaymentSimulationOutcome(outcome: PaymentSimulationOutcome) {
    checkoutState.value = checkoutState.value.copy(paymentSimulationOutcome = outcome)
  }

  fun toggleFavorite(menuItemId: String) {
    viewModelScope.launch {
      val current = uiState.value.favorites
      if (menuItemId in current) {
        dao.removeFavorite(menuItemId)
        showToast("Removed from favorites")
      } else {
        dao.addFavorite(FavoriteEntity(menuItemId))
        showToast("Saved to your favorites")
      }
    }
  }

  fun setFavorite(menuItemId: String, favorite: Boolean) {
    viewModelScope.launch {
      if (favorite) {
        dao.addFavorite(FavoriteEntity(menuItemId))
      } else {
        dao.removeFavorite(menuItemId)
      }
    }
  }

  fun restoreDefaultFavorites() {
    viewModelScope.launch {
      listOf("hot_honey_pepperoni", "margherita", "garlic_herb_knots", "tiramisu_al_forno")
        .forEach { dao.addFavorite(FavoriteEntity(it)) }
      showToast("Restored 4 saved favorites")
    }
  }

  fun addAllFavoritesToCart() {
    val favoriteItems = PizzabiCatalog.menuItems.filter { it.id in uiState.value.favorites }
    if (favoriteItems.isEmpty()) return
    favoriteItems.forEach { quickAddMenuItem(it) }
    showToast("Added ${favoriteItems.size} favorites to your cart")
  }

  fun quickAddMenuItem(item: MenuItem) {
    viewModelScope.launch {
      val existing =
        uiState.value.cartItems.firstOrNull {
          it.menuItemId == item.id && it.specialInstructions.isEmpty()
        }
      if (existing != null) {
        val nextQty = (existing.quantity + 1).coerceAtMost(20)
        dao.upsertCartItem(
          CartItemEntity(
            id = existing.id,
            menuItemId = existing.menuItemId,
            name = existing.name,
            detailsSummary = existing.detailsSummary,
            unitPrice = existing.unitPrice,
            quantity = nextQty,
            isVegetarian = existing.isVegetarian,
            imageResId = existing.imageResId,
            imageUrl = existing.imageUrl,
            specialInstructions = existing.specialInstructions,
          )
        )
        showToast("Updated ${item.name} count: $nextQty")
      } else {
        val defaultSummary =
          if (item.isPizza) {
            "12\" Medium, Classic Neapolitan Leopard"
          } else {
            item.metaTag
          }
        dao.upsertCartItem(
          CartItemEntity(
            id = "quick_${item.id}",
            menuItemId = item.id,
            name = item.name,
            detailsSummary = defaultSummary,
            unitPrice = item.basePrice,
            quantity = 1,
            isVegetarian = item.isVegetarian,
            imageResId = item.imageResId,
            imageUrl = item.imageUrl,
          )
        )
        showToast("Freshly added to your bag!")
      }
    }
  }

  fun addCustomizedPizza(
    item: MenuItem,
    size: PizzaSize,
    crust: CrustOption,
    toppings: List<ExtraTopping>,
    quantity: Int,
    unitPrice: Double,
    specialInstructions: String,
  ) {
    viewModelScope.launch {
      val summaryParts = buildList {
        add(size.label)
        add(crust.title)
        if (toppings.isNotEmpty()) {
          add(toppings.joinToString(", ") { it.name })
        }
      }
      val details = summaryParts.joinToString(", ")
      val uniqueKey =
        "custom_${item.id}_${size.name}_${crust.id}_${toppings.joinToString("_") { it.id }}_${specialInstructions.hashCode()}"
      val existing = dao.getCartItemById(uniqueKey)
      val finalQty = ((existing?.quantity ?: 0) + quantity).coerceAtMost(20)
      dao.upsertCartItem(
        CartItemEntity(
          id = uniqueKey,
          menuItemId = item.id,
          name = item.name,
          detailsSummary = details,
          unitPrice = unitPrice,
          quantity = finalQty,
          isVegetarian = item.isVegetarian,
          imageResId = item.imageResId,
          imageUrl = item.imageUrl,
          specialInstructions = specialInstructions.trim(),
        )
      )
      showToast("Added deliciousness to cart!")
    }
  }

  fun addPairing(pairing: PairingItem) {
    viewModelScope.launch {
      val cartId = "pairing_${pairing.id}"
      val existing = dao.getCartItemById(cartId)
      val nextQty = ((existing?.quantity ?: 0) + 1).coerceAtMost(10)
      dao.upsertCartItem(
        CartItemEntity(
          id = cartId,
          menuItemId = pairing.id,
          name = pairing.name,
          detailsSummary = if (pairing.isBeverage) "Chilled 330ml Glass" else "Chef Pairing Dip",
          unitPrice = pairing.price,
          quantity = nextQty,
          isVegetarian = pairing.isVegetarian,
          imageResId = pairing.fallbackImageResId,
          imageUrl = PizzabiCatalog.GARLIC_KNOTS_URL,
        )
      )
      showToast("${pairing.name} added to bag!")
    }
  }

  fun updateCartItemQuantity(cartItemId: String, delta: Int) {
    viewModelScope.launch {
      val existing = dao.getCartItemById(cartItemId) ?: return@launch
      val nextQty = existing.quantity + delta
      if (nextQty <= 0) {
        dao.deleteCartItem(cartItemId)
        showToast("Removed from bag")
      } else {
        dao.upsertCartItem(existing.copy(quantity = nextQty.coerceAtMost(20)))
      }
    }
  }

  fun removeCartItem(cartItemId: String) {
    viewModelScope.launch {
      dao.deleteCartItem(cartItemId)
      showToast("Item removed from bag")
    }
  }

  fun clearCart() {
    viewModelScope.launch {
      dao.clearCart()
      showToast("Cart cleared")
    }
  }

  fun setPromoApplied(applied: Boolean) {
    viewModelScope.launch {
      prefs.setPromoApplied(applied)
      showToast(if (applied) "PIZZABI20 applied (20% off)!" else "Promo code removed")
    }
  }

  fun updateDeliveryNote(note: String) {
    val trimmed = note.trim()
    activeOrder.value = activeOrder.value.copy(deliveryNote = trimmed)
    viewModelScope.launch {
      prefs.setCustomDeliveryNote(trimmed)
      showToast("Delivery note updated for Marco")
    }
  }

  fun advanceOrderStep() {
    val current = activeOrder.value
    val nextIndex = (current.currentStepIndex + 1) % 5
    val nextBadge =
      when (nextIndex) {
        0 -> "Order Confirmed"
        1 -> "Stretching Dough"
        2 -> "Live In Oven"
        3 -> "Out For Delivery"
        else -> "Delivered"
      }
    val nextHeadline =
      when (nextIndex) {
        0 -> "Your order was received by our wood-fired kitchen team."
        1 -> "Pizzaiolo Luca is hand-stretching your 48h fermented sourdough."
        2 -> "Your artisan crust is puffing up at blistering 850°F in our oak-wood oven!"
        3 -> "Marco Valenti has your insulated heat-vault and is heading your way!"
        else -> "Handed off at your door. Enjoy every crispy blistered slice!"
      }
    val nextHint =
      when (nextIndex) {
        0, 1 -> "Marco Valenti is assigned and prepping thermal heat-vault."
        2 -> "Marco is staged 0.4 miles away awaiting oven discharge."
        3 -> "Marco is 4 mins away on Vespa E-Scooter."
        else -> "Delivered hot • 100% Pizzabi Crust Guarantee intact."
      }
    activeOrder.value =
      current.copy(
        currentStepIndex = nextIndex,
        statusBadge = nextBadge,
        heroHeadline = nextHeadline,
        courierHint = nextHint,
        isCompleted = nextIndex == 4,
      )
  }

  fun completeCheckoutOrder(): TrackedOrder {
    val state = uiState.value
    val pricing = state.pricing
    val paymentOption = state.checkout.selectedPaymentOption
    val randomNum = (80000..99999).random()
    val paymentRef = "pay_Nz${(10..99).random()}K${(100..999).random()}Lp"
    val previousActive = activeOrder.value

    val addressLine =
      if (state.checkout.isCurbsidePickup) {
        "Curbside Pickup • Elmwood Market Hearth #04"
      } else {
        state.selectedAddress.street
      }
    val noteLine =
      if (state.checkout.isCurbsidePickup) {
        "Curbside thermal box pickup in 20 mins"
      } else {
        "${state.checkout.dropOffPreference.shortNote} ${state.selectedAddress.instructions}"
      }

    val orderItems =
      if (state.cartItems.isNotEmpty()) {
        state.cartItems.map {
          OrderSummaryItem(
            name = it.name,
            details = it.detailsSummary,
            quantity = it.quantity,
            lineTotal = roundCents(it.unitPrice * it.quantity),
          )
        }
      } else {
        previousActive.items
      }

    val newOrder =
      TrackedOrder(
        orderNumber = "#PZB-$randomNum",
        etaWindow = if (state.checkout.isCurbsidePickup) "Ready in 20 mins" else "7:45 PM – 7:55 PM",
        etaDetail =
          if (state.checkout.isCurbsidePickup) {
            "12 min hearth bake + curbside handoff at Hearth #04"
          } else {
            "12 min hearth bake + 15 min thermal transit"
          },
        statusBadge = "Live In Oven",
        heroHeadline = "Your artisan crust is puffing up at blistering 850°F in our oak-wood oven!",
        currentStepIndex = 2,
        placedAtLabel = "Just now",
        deliveryWindowLabel = if (state.checkout.isCurbsidePickup) "20 mins" else "25–35 mins",
        subtotal = if (pricing.subtotal > 0) pricing.subtotal else previousActive.subtotal,
        promoDiscount =
          if (pricing.subtotal > 0) roundCents(pricing.promoDiscount + pricing.pickupDiscount)
          else previousActive.promoDiscount,
        deliveryFee = if (pricing.subtotal > 0) pricing.deliveryFee else previousActive.deliveryFee,
        tax = if (pricing.subtotal > 0) pricing.tax else previousActive.tax,
        totalPaid = if (pricing.totalPayable > 0) pricing.totalPayable else previousActive.totalPaid,
        paymentMethod = paymentOption.gatewayLabel,
        address = addressLine,
        deliveryNote = noteLine,
        courierName = "Marco Valenti",
        courierRating = 4.96,
        courierVehicle = "Vespa E-Scooter • Insulated Heat-Vault",
        courierHint =
          if (state.checkout.isCurbsidePickup) {
            "Hearth #04 curbside team will bring your vented box directly to your car."
          } else {
            "Marco is staged 0.4 miles away awaiting oven discharge."
          },
        items = orderItems,
      )

    if (previousActive.orderNumber != newOrder.orderNumber) {
      pastOrders.value =
        listOf(previousActive.copy(statusBadge = "Delivered", isCompleted = true)) +
          pastOrders.value
    }
    activeOrder.value = newOrder
    checkoutState.value =
      checkoutState.value.copy(
        lastPaymentReference = paymentRef,
        lastCompletedOrder = newOrder,
      )

    viewModelScope.launch { dao.clearCart() }
    return newOrder
  }

  fun placeOrder(paymentMethod: String) {
    val option =
      PaymentOptionId.entries.firstOrNull {
        it.displayTitle.equals(paymentMethod, ignoreCase = true) ||
          it.gatewayLabel.equals(paymentMethod, ignoreCase = true)
      } ?: PaymentOptionId.UPI_SAVED
    selectPaymentOption(option)
    val order = completeCheckoutOrder()
    showToast("Order ${order.orderNumber} fired into the oven!")
  }

  fun reorderPastOrder(order: TrackedOrder) {
    viewModelScope.launch {
      order.items.forEachIndexed { idx, summaryItem ->
        val matchedMenu =
          PizzabiCatalog.menuItems.firstOrNull {
            it.name.equals(summaryItem.name, ignoreCase = true)
          } ?: PizzabiCatalog.menuItems.first()
        dao.upsertCartItem(
          CartItemEntity(
            id = "reorder_${order.orderNumber}_$idx",
            menuItemId = matchedMenu.id,
            name = summaryItem.name,
            detailsSummary = summaryItem.details,
            unitPrice = (summaryItem.lineTotal / summaryItem.quantity.coerceAtLeast(1)),
            quantity = summaryItem.quantity,
            isVegetarian = matchedMenu.isVegetarian,
            imageResId = matchedMenu.imageResId,
            imageUrl = matchedMenu.imageUrl,
          )
        )
      }
      showToast("Added ${order.items.size} items from ${order.orderNumber} to cart!")
    }
  }

  // --- Order Details, Receipt & Cancellation Actions ---

  fun selectReceiptOrder(orderNumber: String) {
    selectedReceiptOrderNumber.value = orderNumber
  }

  fun selectCancelledOrder(orderNumber: String) {
    selectedCancelledOrderNumber.value = orderNumber
  }

  fun cancelActiveOrder(reason: String = "Requested cancellation prior to delivery dispatch") {
    val current = activeOrder.value
    val rfndRef = "rfnd_${(10000000..99999999).random()}"
    val cancelledOrder =
      current.copy(
        statusBadge = "Cancelled & Refunded",
        etaWindow = "Cancelled • Full Refund",
        etaDetail = "100% Reimbursed via ${current.paymentMethod}",
        heroHeadline = "Cancelled — full refund ($${"%.2f".format(current.totalPaid)}) initiated.",
        currentStepIndex = 0,
        isCompleted = false,
        isCancelled = true,
        refundReference = rfndRef,
        cancellationReason = reason,
      )
    pastOrders.value =
      listOf(cancelledOrder) + pastOrders.value.filterNot { it.orderNumber == current.orderNumber }
    selectedCancelledOrderNumber.value = cancelledOrder.orderNumber
    showToast("Order ${cancelledOrder.orderNumber} cancelled • Refund $rfndRef initiated")
  }

  fun setFeedbackRating(stars: Int) {
    receiptFeedbackState.value = receiptFeedbackState.value.copy(rating = stars.coerceIn(1, 5))
  }

  fun toggleFeedbackTag(tag: String) {
    val current = receiptFeedbackState.value.selectedTags
    val next = if (tag in current) current - tag else current + tag
    receiptFeedbackState.value = receiptFeedbackState.value.copy(selectedTags = next)
  }

  fun updateOvenMasterCompliment(note: String) {
    receiptFeedbackState.value = receiptFeedbackState.value.copy(complimentText = note)
  }

  fun submitOrderFeedback() {
    val wasSubmitted = receiptFeedbackState.value.isSubmitted
    receiptFeedbackState.value = receiptFeedbackState.value.copy(isSubmitted = true)
    if (!wasSubmitted) {
      loyaltyState.value =
        loyaltyState.value.copy(
          points = loyaltyState.value.points + 25,
          activity =
            listOf(
              LoyaltyActivityItem(
                id = "act_fb_${System.currentTimeMillis()}",
                title = "Wood-Fired Feedback Bonus",
                dateLabel = "Just now",
                pointsDelta = 25,
              )
            ) + loyaltyState.value.activity,
        )
      showToast("Grazie! +25 Hearth Embers awarded for your feedback")
    } else {
      showToast("Feedback updated for our Pizzaiolos!")
    }
  }

  // --- App Settings & Appearance Actions ---

  fun setThemeAppearance(mode: ThemeAppearanceMode) {
    appSettingsState.value = appSettingsState.value.copy(themeAppearance = mode)
    viewModelScope.launch {
      when (mode) {
        ThemeAppearanceMode.WARM_IVORY -> prefs.setDarkTheme(false)
        ThemeAppearanceMode.NOCTURNAL -> prefs.setDarkTheme(true)
        ThemeAppearanceMode.OS_MATCH -> Unit
      }
    }
    showToast("Appearance set to ${mode.label}")
  }

  fun updateAppSettings(transform: (AppSettingsState) -> AppSettingsState) {
    appSettingsState.value = transform(appSettingsState.value)
  }

  fun purgeImageCache() {
    appSettingsState.value = appSettingsState.value.copy(cacheSizeLabel = "0.0 MB")
    showToast("Cleared 42.8 MB of cached hearth photography")
  }

  // --- Personal Info & Dietary Preferences Actions ---

  fun savePersonalProfile(
    fullName: String,
    mobileNumber: String,
    email: String,
    dietaryTags: Set<String>,
    crustBakePreference: CrustBakePreference,
    ecoCutleryOnly: Boolean,
  ) {
    accountState.value =
      accountState.value.copy(
        fullName = fullName.trim().ifEmpty { "Alex Rivera" },
        mobileNumber = mobileNumber.trim().ifEmpty { "+1 (555) 019-2834" },
        email = email.trim().ifEmpty { "alex.rivera@pizzabi.club" },
        dietaryTags = dietaryTags,
        crustBakePreference = crustBakePreference,
        ecoCutleryOnly = ecoCutleryOnly,
      )
    showToast("Saved profile & hearth bake preferences!")
  }

  // --- Razorpay Vault & Payment Methods Actions ---

  fun setDefaultVaultUpi(upiId: String) {
    val current = paymentVaultState.value
    paymentVaultState.value =
      current.copy(
        upis = current.upis.map { it.copy(isDefault = it.id == upiId) },
        cards = current.cards.map { it.copy(isDefault = false) },
      )
    showToast("Default UPI updated in Razorpay Vault")
  }

  fun editVaultUpi(upiId: String, newVpa: String) {
    val clean = newVpa.trim()
    if (clean.isEmpty()) return
    val current = paymentVaultState.value
    paymentVaultState.value =
      current.copy(upis = current.upis.map { if (it.id == upiId) it.copy(vpa = clean) else it })
    showToast("Updated UPI ID to $clean")
  }

  fun deleteVaultUpi(upiId: String) {
    val current = paymentVaultState.value
    val next = current.upis.filterNot { it.id == upiId }
    paymentVaultState.value = current.copy(upis = next)
    showToast("Removed UPI handle from vault")
  }

  fun addVaultUpi(vpa: String, bankLabel: String) {
    val cleanVpa = vpa.trim()
    if (cleanVpa.isEmpty()) return
    val newItem =
      VaultUpiItem(
        id = "upi_${System.currentTimeMillis()}",
        vpa = cleanVpa,
        bankLabel = bankLabel.trim().ifEmpty { "Verified UPI Handle" },
        isVerified = true,
        isDefault = paymentVaultState.value.upis.isEmpty(),
      )
    paymentVaultState.value =
      paymentVaultState.value.copy(upis = paymentVaultState.value.upis + newItem)
    showToast("Verified & linked $cleanVpa")
  }

  fun setDefaultVaultCard(cardId: String) {
    val current = paymentVaultState.value
    paymentVaultState.value =
      current.copy(
        cards = current.cards.map { it.copy(isDefault = it.id == cardId) },
        upis = current.upis.map { it.copy(isDefault = false) },
      )
    showToast("Default tokenized card updated")
  }

  fun updateVaultCardNickname(cardId: String, nickname: String) {
    val clean = nickname.trim()
    if (clean.isEmpty()) return
    paymentVaultState.value =
      paymentVaultState.value.copy(
        cards =
          paymentVaultState.value.cards.map {
            if (it.id == cardId) it.copy(nickname = clean) else it
          }
      )
    showToast("Card nickname updated to $clean")
  }

  fun deleteVaultCard(cardId: String) {
    paymentVaultState.value =
      paymentVaultState.value.copy(
        cards = paymentVaultState.value.cards.filterNot { it.id == cardId }
      )
    showToast("Tokenized card removed")
  }

  fun addVaultCard(brand: String, lastFour: String, expiry: String, nickname: String) {
    val cleanDigits = lastFour.filter { it.isDigit() }.takeLast(4).padStart(4, '4')
    val newCard =
      VaultCardItem(
        id = "card_${System.currentTimeMillis()}",
        brand = brand.trim().ifEmpty { "Visa" },
        lastFour = cleanDigits,
        expiry = expiry.trim().ifEmpty { "09/29" },
        nickname = nickname.trim().ifEmpty { "Hearth Card" },
        isDefault = false,
      )
    paymentVaultState.value =
      paymentVaultState.value.copy(cards = paymentVaultState.value.cards + newCard)
    showToast("Tokenized ${newCard.brand} •••• ${newCard.lastFour}")
  }

  fun setDoorstepUpiQr(enabled: Boolean) {
    paymentVaultState.value = paymentVaultState.value.copy(doorstepUpiQrEnabled = enabled)
  }

  fun setDoorstepCod(enabled: Boolean) {
    paymentVaultState.value = paymentVaultState.value.copy(doorstepCodEnabled = enabled)
  }

  fun setRefundDestination(mode: RefundDestinationMode) {
    paymentVaultState.value = paymentVaultState.value.copy(refundDestination = mode)
  }

  // --- Hearth Rewards & Loyalty Actions ---

  fun claimHearthPerk(perkId: String) {
    val current = loyaltyState.value
    val perk = current.perks.firstOrNull { it.id == perkId } ?: return
    if (perk.isClaimed) {
      showToast("${perk.title} is already active in your bag")
      return
    }
    if (current.points < perk.pointsRequired) {
      showToast("Need ${perk.pointsRequired - current.points} more Embers to unlock")
      return
    }
    val nextPoints = current.points - perk.pointsRequired
    loyaltyState.value =
      current.copy(
        points = nextPoints,
        perks = current.perks.map { if (it.id == perkId) it.copy(isClaimed = true) else it },
        activity =
          if (perk.pointsRequired > 0) {
            listOf(
              LoyaltyActivityItem(
                id = "act_perk_${System.currentTimeMillis()}",
                title = "Claimed ${perk.title}",
                dateLabel = "Just now",
                pointsDelta = -perk.pointsRequired,
              )
            ) + current.activity
          } else {
            current.activity
          },
      )
    showToast("Activated perk: ${perk.title}")
  }

  fun redeemBakeHouseReward(rewardId: String) {
    val reward = PizzabiCatalog.bakeHouseRewards.firstOrNull { it.id == rewardId } ?: return
    val current = loyaltyState.value
    if (reward.id in current.redeemedRewardIds) {
      showToast("${reward.title} voucher already redeemed!")
      return
    }
    if (current.points < reward.pointsCost) {
      showToast("Need ${reward.pointsCost - current.points} more Hearth Embers")
      return
    }
    loyaltyState.value =
      current.copy(
        points = current.points - reward.pointsCost,
        redeemedRewardIds = current.redeemedRewardIds + reward.id,
        activity =
          listOf(
            LoyaltyActivityItem(
              id = "act_rew_${System.currentTimeMillis()}",
              title = "Redeemed ${reward.title}",
              dateLabel = "Just now",
              pointsDelta = -reward.pointsCost,
            )
          ) + current.activity,
      )
    reward.menuItemId?.let { id ->
      PizzabiCatalog.menuItems.firstOrNull { it.id == id }?.let { item ->
        quickAddMenuItem(item)
      }
    }
    showToast("Redeemed ${reward.title} for ${reward.pointsCost} Embers!")
  }

  fun showToast(message: String) {
    viewModelScope.launch {
      toastMessage.value = message
      delay(2300)
      if (toastMessage.value == message) {
        toastMessage.value = null
      }
    }
  }

  companion object {
    fun calculatePricing(
      items: List<CartItem>,
      promoApplied: Boolean,
      isCurbsidePickup: Boolean = false,
    ): CartPricingSummary {
      if (items.isEmpty()) return CartPricingSummary()
      val count = items.sumOf { it.quantity }
      val subtotal = roundCentsValue(items.sumOf { it.unitPrice * it.quantity })
      val promoDiscount = if (promoApplied) roundCentsValue(subtotal * 0.20) else 0.0
      val pickupDiscount = if (isCurbsidePickup) roundCentsValue(subtotal * 0.10) else 0.0
      val freeThreshold = 25.0
      val unlocked = isCurbsidePickup || subtotal >= freeThreshold
      val deliveryFee = if (unlocked) 0.0 else 2.49
      val amountRemaining = (freeThreshold - subtotal).coerceAtLeast(0.0)
      val progress = (subtotal / freeThreshold).toFloat().coerceIn(0f, 1f)
      val tax = roundCentsValue(subtotal * 0.08)
      val total =
        roundCentsValue((subtotal - promoDiscount - pickupDiscount).coerceAtLeast(0.0) + deliveryFee + tax)
      val totalSavings =
        roundCentsValue(promoDiscount + pickupDiscount + if (unlocked) 2.49 else 0.0)
      return CartPricingSummary(
        itemCount = count,
        subtotal = subtotal,
        promoDiscount = promoDiscount,
        pickupDiscount = pickupDiscount,
        deliveryFee = deliveryFee,
        isFreeDeliveryUnlocked = unlocked,
        amountToFreeDelivery = roundCentsValue(amountRemaining),
        deliveryProgress = progress,
        tax = tax,
        totalPayable = total,
        totalSavings = totalSavings,
      )
    }

    private fun roundCentsValue(value: Double): Double = (value * 100.0).roundToInt() / 100.0
  }

  private fun roundCents(value: Double): Double = (value * 100.0).roundToInt() / 100.0

  private data class FilterSnapshot(
    val category: MenuCategory,
    val query: String,
    val sortOption: SortOption,
    val vegOnly: Boolean,
    val spicyOnly: Boolean,
  )

  private data class PersistentSnapshot(
    val cartEntities: List<CartItemEntity>,
    val favorites: Set<String>,
    val darkTheme: Boolean,
    val promoApplied: Boolean,
    val selectedAddressId: String,
  )

  private data class OrderAndAddressSnapshot(
    val liveOrder: TrackedOrder,
    val history: List<TrackedOrder>,
    val addresses: List<DeliveryAddress>,
    val checkout: CheckoutFlowState,
    val toast: String?,
  )

  private data class AccountAndPortalSnapshot(
    val account: UserProfileAccountState,
    val appSettings: AppSettingsState,
    val paymentVault: SavedPaymentVaultState,
    val loyalty: LoyaltyRewardsState,
    val feedback: CompletedOrderFeedbackState,
    val selectedReceiptId: String,
    val selectedCancelledId: String,
  )
}
