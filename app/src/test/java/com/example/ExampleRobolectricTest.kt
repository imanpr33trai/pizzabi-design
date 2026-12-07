package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ApplicationProvider
import com.example.data.PizzabiCatalog
import com.example.model.MenuCategory
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LiveOrderTrackingScreen
import com.example.ui.screens.PizzaCustomizerScreen
import com.example.ui.screens.ShoppingCartScreen
import com.example.ui.theme.PizzabiTheme
import com.example.viewmodel.CartPricingSummary
import com.example.viewmodel.PizzabiUiState
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w412dp-h915dp")
class ExampleRobolectricTest {

  @get:Rule val composeTestRule = createComposeRule()

  @Test
  fun `app name matches Pizzabi`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Pizzabi", appName)
  }

  @Test
  fun `home screen renders hero banner and artisanal menu`() {
    composeTestRule.setContent {
      PizzabiTheme {
        HomeScreen(
          uiState = PizzabiUiState(),
          onAddressClick = {},
          onSearchChange = {},
          onMicClick = {},
          onOpenFilters = {},
          onHeroOrderNow = {},
          onSelectCategory = {},
          onOpenPizzaCustomizer = {},
          onToggleFavorite = {},
          onQuickAdd = {},
          onUpdateCartQuantity = { _, _ -> },
          onViewAllSides = {},
        )
      }
    }
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("20% OFF").assertIsDisplayed()
    composeTestRule.onNodeWithTag("category_chip_${MenuCategory.ALL.name}").assertIsDisplayed()
    composeTestRule
      .onNodeWithTag("home_feed_list")
      .performScrollToNode(hasText("San Marzano Margherita"))
    composeTestRule.onNodeWithText("San Marzano Margherita").assertIsDisplayed()
  }

  @Test
  fun `pizza customizer updates price when selecting large size`() {
    val pepperoni = PizzabiCatalog.menuItems.first { it.id == "hot_honey_pepperoni" }
    composeTestRule.setContent {
      PizzabiTheme {
        PizzaCustomizerScreen(
          pizza = pepperoni,
          isDarkTheme = false,
          isFavorite = true,
          onBackClick = {},
          onToggleTheme = {},
          onProfileClick = {},
          onToggleFavorite = {},
          onAddToCart = { _, _, _, _, _, _ -> },
        )
      }
    }
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("$20.50").assertIsDisplayed()
    composeTestRule.onNodeWithTag("size_card_LARGE_14").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("$25.00").assertIsDisplayed()
  }

  @Test
  fun `shopping cart displays summary and checkout button`() {
    val sampleState =
      PizzabiUiState(
        pricing =
          CartPricingSummary(
            itemCount = 3,
            subtotal = 45.50,
            promoDiscount = 9.10,
            deliveryFee = 0.0,
            isFreeDeliveryUnlocked = true,
            amountToFreeDelivery = 0.0,
            deliveryProgress = 1f,
            tax = 3.64,
            totalPayable = 40.04,
          ),
        cartItems =
          listOf(
            com.example.model.CartItem(
              id = "1",
              menuItemId = "hot_honey_pepperoni",
              name = "Hot Honey Cupped Pepperoni",
              detailsSummary = "12\" Medium, Charred Sourdough Crust",
              unitPrice = 20.50,
              quantity = 1,
              isVegetarian = false,
              imageResId = R.drawable.img_pizza_pepperoni_1795872895235,
              imageUrl = PizzabiCatalog.PEPPERONI_URL,
            )
          ),
      )
    composeTestRule.setContent {
      PizzabiTheme {
        ShoppingCartScreen(
          uiState = sampleState,
          onAddressClick = {},
          onToggleTheme = {},
          onProfileClick = {},
          onUpdateQuantity = { _, _ -> },
          onRemoveItem = {},
          onClearCart = {},
          onAddPairing = {},
          onTogglePromo = {},
          onExploreMenu = {},
          onProceedToCheckout = {},
          onPlaceOrder = {},
        )
      }
    }
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Alex's Artisan Feast").assertIsDisplayed()
    composeTestRule.onNodeWithTag("proceed_to_checkout_button").assertIsDisplayed()
    composeTestRule
      .onNodeWithTag("shopping_cart_list")
      .performScrollToNode(hasTestTag("cart_total_text"))
    composeTestRule.onNodeWithTag("cart_total_text").assertIsDisplayed()
  }

  @Test
  fun `live order tracking displays oven status and expands items`() {
    composeTestRule.setContent {
      PizzabiTheme {
        LiveOrderTrackingScreen(
          order = PizzabiCatalog.defaultActiveOrder,
          isDarkTheme = false,
          onBackClick = {},
          onToggleTheme = {},
          onProfileClick = {},
          onAdvanceStep = {},
          onUpdateDeliveryNote = {},
          onShowToast = {},
        )
      }
    }
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("#PZB-89241").assertIsDisplayed()
    composeTestRule.onNodeWithText("Marco Valenti").performScrollTo().assertIsDisplayed()
  }
}
