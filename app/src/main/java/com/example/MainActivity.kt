package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.PizzabiCatalog
import com.example.model.MenuCategory
import com.example.model.PaymentSimulationOutcome
import com.example.model.PaymentStatusMode
import com.example.ui.components.AddressSelectorBottomSheet
import com.example.ui.components.CulinaryFiltersBottomSheet
import com.example.ui.components.PizzabiBottomNavigationBar
import com.example.ui.components.PizzabiDelightToast
import com.example.ui.components.PizzabiHomeTopBar
import com.example.ui.components.PizzabiNavigationRail
import com.example.ui.components.TopLevelDestination
import com.example.ui.screens.AddDeliveryAddressScreen
import com.example.ui.screens.CartReviewScreen
import com.example.ui.screens.CategoriesScreen
import com.example.ui.screens.DeliveryDetailsScreen
import com.example.ui.screens.DeliveryRadiusAlertScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LiveOrderTrackingScreen
import com.example.ui.screens.OrdersScreen
import com.example.ui.screens.OvenSlotExpiredScreen
import com.example.ui.screens.PaymentMethodScreen
import com.example.ui.screens.PaymentProcessingScreen
import com.example.ui.screens.PaymentStatusScreen
import com.example.ui.screens.PaymentSuccessScreen
import com.example.ui.screens.PizzaCustomizerScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ShoppingCartScreen
import com.example.ui.theme.PizzabiTheme
import com.example.viewmodel.PizzabiViewModel

object PizzabiRoutes {
  const val HOME = "home"
  const val CATEGORIES = "categories"
  const val CART = "cart"
  const val ORDERS = "orders"
  const val PROFILE = "profile"
  const val CUSTOMIZER = "customizer/{pizzaId}"
  const val ORDER_TRACKING = "order_tracking"
  const val DELIVERY_DETAILS = "delivery_details"
  const val ADD_ADDRESS = "add_address"
  const val CART_REVIEW = "cart_review"
  const val RADIUS_ALERT = "delivery_radius_alert"
  const val PAYMENT_METHOD = "payment_method"
  const val PAYMENT_PROCESSING = "payment_processing"
  const val PAYMENT_STATUS = "payment_status/{mode}"
  const val PAYMENT_SUCCESS = "payment_success"
  const val OVEN_SLOT_EXPIRED = "oven_slot_expired"

  fun customizer(pizzaId: String) = "customizer/$pizzaId"

  fun paymentStatus(mode: PaymentStatusMode) = "payment_status/${mode.name}"
}

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val viewModel: PizzabiViewModel = viewModel()
      val uiState by viewModel.uiState.collectAsStateWithLifecycle()

      PizzabiTheme(darkTheme = uiState.isDarkTheme) {
        PizzabiAppShell(viewModel = viewModel, uiState = uiState)
      }
    }
  }
}

@Composable
fun PizzabiAppShell(
  viewModel: PizzabiViewModel,
  uiState: com.example.viewmodel.PizzabiUiState,
) {
  val navController = rememberNavController()
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = navBackStackEntry?.destination?.route ?: PizzabiRoutes.HOME

  var showAddressSheet by remember { mutableStateOf(false) }
  var showFilterSheet by remember { mutableStateOf(false) }

  val isTopLevelRoute =
    currentRoute in
      setOf(
        PizzabiRoutes.HOME,
        PizzabiRoutes.CATEGORIES,
        PizzabiRoutes.CART,
        PizzabiRoutes.ORDERS,
        PizzabiRoutes.PROFILE,
      )
  val showHomeStyleHeader =
    currentRoute in
      setOf(
        PizzabiRoutes.HOME,
        PizzabiRoutes.CATEGORIES,
        PizzabiRoutes.ORDERS,
        PizzabiRoutes.PROFILE,
      )

  fun navigateTopLevel(destination: TopLevelDestination) {
    navController.navigate(destination.route) {
      popUpTo(PizzabiRoutes.HOME) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavigationRail = maxWidth >= 700.dp

    Row(modifier = Modifier.fillMaxSize()) {
      if (useNavigationRail && isTopLevelRoute) {
        PizzabiNavigationRail(
          currentRoute = currentRoute,
          cartCount = uiState.pricing.itemCount,
          onNavigate = ::navigateTopLevel,
        )
      }

      Box(modifier = Modifier.weight(1f).fillMaxSize()) {
        Scaffold(
          contentWindowInsets = WindowInsets(0, 0, 0, 0),
          topBar = {
            if (showHomeStyleHeader) {
              PizzabiHomeTopBar(
                isDarkTheme = uiState.isDarkTheme,
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = { navigateTopLevel(TopLevelDestination.PROFILE) },
              )
            }
          },
          bottomBar = {
            if (!useNavigationRail && isTopLevelRoute) {
              PizzabiBottomNavigationBar(
                currentRoute = currentRoute,
                cartCount = uiState.pricing.itemCount,
                onNavigate = ::navigateTopLevel,
              )
            }
          },
        ) { innerPadding ->
          NavHost(
            navController = navController,
            startDestination = PizzabiRoutes.HOME,
            modifier = Modifier.fillMaxSize().padding(innerPadding),
          ) {
            composable(PizzabiRoutes.HOME) {
              HomeScreen(
                uiState = uiState,
                onAddressClick = { showAddressSheet = true },
                onSearchChange = viewModel::updateSearchQuery,
                onMicClick = {
                  viewModel.updateSearchQuery("Truffle")
                  viewModel.showToast("Voice search: \"Truffle\"")
                },
                onOpenFilters = { showFilterSheet = true },
                onHeroOrderNow = {
                  viewModel.setPromoApplied(true)
                  navController.navigate(PizzabiRoutes.customizer("hot_honey_pepperoni"))
                },
                onSelectCategory = viewModel::selectCategory,
                onOpenPizzaCustomizer = { pizzaId ->
                  navController.navigate(PizzabiRoutes.customizer(pizzaId))
                },
                onToggleFavorite = viewModel::toggleFavorite,
                onQuickAdd = viewModel::quickAddMenuItem,
                onUpdateCartQuantity = viewModel::updateCartItemQuantity,
                onViewAllSides = {
                  viewModel.selectCategory(MenuCategory.SIGNATURE_SIDES)
                  navigateTopLevel(TopLevelDestination.CATEGORIES)
                },
              )
            }

            composable(PizzabiRoutes.CATEGORIES) {
              CategoriesScreen(
                uiState = uiState,
                onSelectCategory = viewModel::selectCategory,
                onOpenPizzaCustomizer = { pizzaId ->
                  navController.navigate(PizzabiRoutes.customizer(pizzaId))
                },
                onToggleFavorite = viewModel::toggleFavorite,
                onQuickAdd = viewModel::quickAddMenuItem,
                onUpdateCartQuantity = viewModel::updateCartItemQuantity,
              )
            }

            composable(PizzabiRoutes.CART) {
              ShoppingCartScreen(
                uiState = uiState,
                onAddressClick = { showAddressSheet = true },
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = { navigateTopLevel(TopLevelDestination.PROFILE) },
                onUpdateQuantity = viewModel::updateCartItemQuantity,
                onRemoveItem = viewModel::removeCartItem,
                onClearCart = viewModel::clearCart,
                onAddPairing = viewModel::addPairing,
                onTogglePromo = viewModel::setPromoApplied,
                onExploreMenu = { navigateTopLevel(TopLevelDestination.HOME) },
                onProceedToCheckout = { navController.navigate(PizzabiRoutes.CART_REVIEW) },
                onPlaceOrder = { paymentMethod ->
                  viewModel.placeOrder(paymentMethod)
                  navController.navigate(PizzabiRoutes.ORDER_TRACKING)
                },
              )
            }

            composable(PizzabiRoutes.ORDERS) {
              OrdersScreen(
                uiState = uiState,
                onOpenLiveTracking = { navController.navigate(PizzabiRoutes.ORDER_TRACKING) },
                onReorder = { order ->
                  viewModel.reorderPastOrder(order)
                  navigateTopLevel(TopLevelDestination.CART)
                },
              )
            }

            composable(PizzabiRoutes.PROFILE) {
              ProfileScreen(
                uiState = uiState,
                onToggleTheme = viewModel::toggleTheme,
                onOpenAddresses = { navController.navigate(PizzabiRoutes.DELIVERY_DETAILS) },
                onOpenPaymentMethods = { navController.navigate(PizzabiRoutes.PAYMENT_METHOD) },
                onOpenPizzaCustomizer = { pizzaId ->
                  navController.navigate(PizzabiRoutes.customizer(pizzaId))
                },
                onShowToast = viewModel::showToast,
              )
            }

            composable(
              route = PizzabiRoutes.CUSTOMIZER,
              arguments = listOf(navArgument("pizzaId") { type = NavType.StringType }),
            ) { backStackEntry ->
              val pizzaId = backStackEntry.arguments?.getString("pizzaId") ?: "hot_honey_pepperoni"
              val pizza =
                PizzabiCatalog.menuItems.firstOrNull { it.id == pizzaId }
                  ?: PizzabiCatalog.menuItems.first { it.id == "hot_honey_pepperoni" }

              PizzaCustomizerScreen(
                pizza = pizza,
                isDarkTheme = uiState.isDarkTheme,
                isFavorite = pizza.id in uiState.favorites,
                onBackClick = { navController.popBackStack() },
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = {
                  navController.popBackStack()
                  navigateTopLevel(TopLevelDestination.PROFILE)
                },
                onToggleFavorite = { viewModel.toggleFavorite(pizza.id) },
                onAddToCart = { size, crust, toppings, qty, unitPrice, notes ->
                  viewModel.addCustomizedPizza(
                    item = pizza,
                    size = size,
                    crust = crust,
                    toppings = toppings,
                    quantity = qty,
                    unitPrice = unitPrice,
                    specialInstructions = notes,
                  )
                },
              )
            }

            composable(PizzabiRoutes.ORDER_TRACKING) {
              LiveOrderTrackingScreen(
                order = uiState.activeOrder,
                isDarkTheme = uiState.isDarkTheme,
                onBackClick = { navController.popBackStack() },
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = {
                  navController.popBackStack()
                  navigateTopLevel(TopLevelDestination.PROFILE)
                },
                onAdvanceStep = viewModel::advanceOrderStep,
                onUpdateDeliveryNote = viewModel::updateDeliveryNote,
                onShowToast = viewModel::showToast,
              )
            }

            composable(PizzabiRoutes.CART_REVIEW) {
              CartReviewScreen(
                uiState = uiState,
                onBackClick = { navController.popBackStack() },
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = { navigateTopLevel(TopLevelDestination.PROFILE) },
                onChangeAddress = { navController.navigate(PizzabiRoutes.DELIVERY_DETAILS) },
                onAddMoreItems = { navigateTopLevel(TopLevelDestination.HOME) },
                onUpdateQuantity = viewModel::updateCartItemQuantity,
                onCustomizeItem = { pizzaId ->
                  navController.navigate(PizzabiRoutes.customizer(pizzaId))
                },
                onUpdateChefInstructions = viewModel::updateChefInstructions,
                onTogglePromo = viewModel::setPromoApplied,
                onContinueToPayment = { navController.navigate(PizzabiRoutes.PAYMENT_METHOD) },
              )
            }

            composable(PizzabiRoutes.DELIVERY_DETAILS) {
              DeliveryDetailsScreen(
                uiState = uiState,
                onBackClick = { navController.popBackStack() },
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = { navigateTopLevel(TopLevelDestination.PROFILE) },
                onAddNewAddress = {
                  viewModel.startAddingNewAddress()
                  navController.navigate(PizzabiRoutes.ADD_ADDRESS)
                },
                onEditAddress = { address ->
                  viewModel.startEditingAddress(address)
                  navController.navigate(PizzabiRoutes.ADD_ADDRESS)
                },
                onDeleteAddress = viewModel::deleteDeliveryAddress,
                onSelectAddress = { address ->
                  if (address.isWithinDeliveryRadius) {
                    viewModel.selectAddress(address)
                  } else {
                    viewModel.setAttemptedOutOfRangeAddress(address)
                    navController.navigate(PizzabiRoutes.RADIUS_ALERT)
                  }
                },
                onSelectDropOffPreference = viewModel::setDropOffPreference,
                onConfirmDeliverToAddress = {
                  if (uiState.selectedAddress.isWithinDeliveryRadius) {
                    viewModel.setDeliveryMode()
                    navController.popBackStack()
                  } else {
                    viewModel.setAttemptedOutOfRangeAddress(uiState.selectedAddress)
                    navController.navigate(PizzabiRoutes.RADIUS_ALERT)
                  }
                },
                onOpenRadiusCheckPreview = {
                  val outOfRange =
                    uiState.savedAddresses.firstOrNull { !it.isWithinDeliveryRadius }
                      ?: uiState.selectedAddress.copy(
                        id = "preview_far",
                        label = "OUT OF ZONE",
                        street = "742 Evergreen Terr, Springfield Heights",
                        distanceMiles = 11.4,
                      )
                  viewModel.setAttemptedOutOfRangeAddress(outOfRange)
                  navController.navigate(PizzabiRoutes.RADIUS_ALERT)
                },
              )
            }

            composable(PizzabiRoutes.ADD_ADDRESS) {
              AddDeliveryAddressScreen(
                uiState = uiState,
                onBackClick = { navController.popBackStack() },
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = { navigateTopLevel(TopLevelDestination.PROFILE) },
                onSaveAddress = {
                  existingId,
                  recipientName,
                  phone,
                  apartment,
                  street,
                  locality,
                  cityState,
                  postalCode,
                  instructions,
                  tag,
                  setAsDefault,
                  distanceMiles ->
                  val saved =
                    viewModel.saveDeliveryAddress(
                      existingId = existingId,
                      recipientName = recipientName,
                      phone = phone,
                      apartment = apartment,
                      street = street,
                      locality = locality,
                      cityState = cityState,
                      postalCode = postalCode,
                      instructions = instructions,
                      tag = tag,
                      setAsDefault = setAsDefault,
                      distanceMiles = distanceMiles,
                    )
                  if (saved.isWithinDeliveryRadius) {
                    navController.popBackStack()
                  } else {
                    navController.navigate(PizzabiRoutes.RADIUS_ALERT) {
                      popUpTo(PizzabiRoutes.ADD_ADDRESS) { inclusive = true }
                    }
                  }
                },
                onShowToast = viewModel::showToast,
              )
            }

            composable(PizzabiRoutes.RADIUS_ALERT) {
              DeliveryRadiusAlertScreen(
                uiState = uiState,
                onBackClick = { navController.popBackStack() },
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = { navigateTopLevel(TopLevelDestination.PROFILE) },
                onEditAttemptedAddress = {
                  uiState.checkout.attemptedOutOfRangeAddress?.let {
                    viewModel.startEditingAddress(it)
                  } ?: viewModel.startAddingNewAddress()
                  navController.navigate(PizzabiRoutes.ADD_ADDRESS)
                },
                onSwitchToCurbsidePickup = {
                  viewModel.switchToCurbsidePickup()
                  navController.navigate(PizzabiRoutes.CART_REVIEW) {
                    popUpTo(PizzabiRoutes.CART_REVIEW) { inclusive = true }
                  }
                },
                onSelectAlternativeAddress = {
                  navController.navigate(PizzabiRoutes.DELIVERY_DETAILS) {
                    popUpTo(PizzabiRoutes.DELIVERY_DETAILS) { inclusive = true }
                  }
                },
              )
            }

            composable(PizzabiRoutes.PAYMENT_METHOD) {
              PaymentMethodScreen(
                uiState = uiState,
                onBackClick = { navController.popBackStack() },
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = { navigateTopLevel(TopLevelDestination.PROFILE) },
                onSelectPaymentOption = viewModel::selectPaymentOption,
                onSelectSimulationOutcome = viewModel::setPaymentSimulationOutcome,
                onProceedToPay = { navController.navigate(PizzabiRoutes.PAYMENT_PROCESSING) },
                onShowToast = viewModel::showToast,
              )
            }

            composable(PizzabiRoutes.PAYMENT_PROCESSING) {
              PaymentProcessingScreen(
                uiState = uiState,
                onProcessingComplete = {
                  when (uiState.checkout.paymentSimulationOutcome) {
                    PaymentSimulationOutcome.SUCCESS -> {
                      viewModel.completeCheckoutOrder()
                      navController.navigate(PizzabiRoutes.PAYMENT_SUCCESS) {
                        popUpTo(PizzabiRoutes.PAYMENT_PROCESSING) { inclusive = true }
                      }
                    }
                    PaymentSimulationOutcome.FAILED -> {
                      navController.navigate(PizzabiRoutes.paymentStatus(PaymentStatusMode.FAILED)) {
                        popUpTo(PizzabiRoutes.PAYMENT_PROCESSING) { inclusive = true }
                      }
                    }
                    PaymentSimulationOutcome.PENDING_BANK -> {
                      navController.navigate(PizzabiRoutes.paymentStatus(PaymentStatusMode.PENDING)) {
                        popUpTo(PizzabiRoutes.PAYMENT_PROCESSING) { inclusive = true }
                      }
                    }
                    PaymentSimulationOutcome.SLOT_EXPIRED -> {
                      navController.navigate(PizzabiRoutes.OVEN_SLOT_EXPIRED) {
                        popUpTo(PizzabiRoutes.PAYMENT_PROCESSING) { inclusive = true }
                      }
                    }
                  }
                },
                onShowToast = viewModel::showToast,
              )
            }

            composable(
              route = PizzabiRoutes.PAYMENT_STATUS,
              arguments = listOf(navArgument("mode") { type = NavType.StringType }),
            ) { backStackEntry ->
              val modeArg = backStackEntry.arguments?.getString("mode") ?: PaymentStatusMode.FAILED.name
              val initialMode =
                PaymentStatusMode.entries.firstOrNull { it.name == modeArg }
                  ?: PaymentStatusMode.FAILED

              PaymentStatusScreen(
                uiState = uiState,
                initialMode = initialMode,
                onBackClick = { navController.popBackStack() },
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = { navigateTopLevel(TopLevelDestination.PROFILE) },
                onRetryPayment = { retryOption ->
                  viewModel.selectPaymentOption(retryOption)
                  viewModel.setPaymentSimulationOutcome(PaymentSimulationOutcome.SUCCESS)
                  navController.navigate(PizzabiRoutes.PAYMENT_PROCESSING) {
                    popUpTo(PizzabiRoutes.PAYMENT_STATUS) { inclusive = true }
                  }
                },
                onReturnToCartReview = {
                  navController.navigate(PizzabiRoutes.CART_REVIEW) {
                    popUpTo(PizzabiRoutes.CART_REVIEW) { inclusive = true }
                  }
                },
                onConfirmWebhookVerified = {
                  viewModel.setPaymentSimulationOutcome(PaymentSimulationOutcome.SUCCESS)
                  viewModel.completeCheckoutOrder()
                  navController.navigate(PizzabiRoutes.PAYMENT_SUCCESS) {
                    popUpTo(PizzabiRoutes.PAYMENT_STATUS) { inclusive = true }
                  }
                },
                onViewOrders = { navigateTopLevel(TopLevelDestination.ORDERS) },
                onShowToast = viewModel::showToast,
              )
            }

            composable(PizzabiRoutes.PAYMENT_SUCCESS) {
              PaymentSuccessScreen(
                uiState = uiState,
                onTrackLiveOrder = {
                  navController.navigate(PizzabiRoutes.ORDER_TRACKING) {
                    popUpTo(PizzabiRoutes.HOME)
                  }
                },
                onReturnHome = { navigateTopLevel(TopLevelDestination.HOME) },
                onShowToast = viewModel::showToast,
              )
            }

            composable(PizzabiRoutes.OVEN_SLOT_EXPIRED) {
              OvenSlotExpiredScreen(
                uiState = uiState,
                onBackClick = { navController.popBackStack() },
                onToggleTheme = viewModel::toggleTheme,
                onProfileClick = { navigateTopLevel(TopLevelDestination.PROFILE) },
                onExploreMenu = { navigateTopLevel(TopLevelDestination.HOME) },
                onQuickAddItem = viewModel::quickAddMenuItem,
                onShowToast = viewModel::showToast,
              )
            }
          }
        }

        // Delight micro-experience toast floating cleanly above bottom bar
        PizzabiDelightToast(
          message = uiState.toastMessage,
          modifier =
            Modifier
              .align(Alignment.BottomCenter)
              .padding(bottom = if (isTopLevelRoute) 86.dp else 92.dp),
        )
      }
    }
  }

  if (showAddressSheet) {
    AddressSelectorBottomSheet(
      addresses = uiState.savedAddresses,
      selectedAddress = uiState.selectedAddress,
      onSelectAddress = { address ->
        if (address.isWithinDeliveryRadius) {
          viewModel.selectAddress(address)
        } else {
          viewModel.setAttemptedOutOfRangeAddress(address)
          navController.navigate(PizzabiRoutes.RADIUS_ALERT)
        }
      },
      onManageAddresses = { navController.navigate(PizzabiRoutes.DELIVERY_DETAILS) },
      onDismiss = { showAddressSheet = false },
    )
  }

  if (showFilterSheet) {
    CulinaryFiltersBottomSheet(
      vegetarianOnly = uiState.filterVegetarianOnly,
      spicyOnly = uiState.filterSpicyOnly,
      sortOption = uiState.sortOption,
      onToggleVegetarian = viewModel::toggleVegetarianFilter,
      onToggleSpicy = viewModel::toggleSpicyFilter,
      onSelectSort = viewModel::updateSortOption,
      onReset = viewModel::resetFilters,
      onDismiss = { showFilterSheet = false },
    )
  }
}
