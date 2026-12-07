package com.example

import com.example.data.PizzabiCatalog
import com.example.model.CartItem
import com.example.model.CategoriesDesignMode
import com.example.model.CategoryCollectionFilter
import com.example.model.CrustBakePreference
import com.example.model.CrustOption
import com.example.model.DeliveryAddress
import com.example.model.DropOffPreference
import com.example.model.FavoritesDesignMode
import com.example.model.MenuCategory
import com.example.model.OrdersDesignMode
import com.example.model.PaymentOptionId
import com.example.model.PizzaSize
import com.example.model.ProfileDesignMode
import com.example.model.RefundDestinationMode
import com.example.model.SearchDesignMode
import com.example.model.ThemeAppearanceMode
import com.example.viewmodel.PizzabiViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun catalog_contains_all_seven_menu_categories_represented() {
    val nonAllCategories = MenuCategory.entries.filter { it != MenuCategory.ALL }
    nonAllCategories.forEach { cat ->
      assertTrue(
        "Expected items for category ${cat.label}",
        PizzabiCatalog.menuItems.any { it.category == cat },
      )
    }
  }

  @Test
  fun default_pepperoni_customizer_pricing_matches_design() {
    val pepperoni = PizzabiCatalog.menuItems.first { it.id == "hot_honey_pepperoni" }
    val hotHoney = PizzabiCatalog.extraToppings.first { it.id == "hot_honey" }
    val mediumUnitPrice =
      pepperoni.mediumPrice + CrustOption.NEAPOLITAN.extraCost + hotHoney.price
    assertEquals(20.50, mediumUnitPrice, 0.001)
  }

  @Test
  fun default_order_totals_match_stitch_summary() {
    val order = PizzabiCatalog.defaultActiveOrder
    assertEquals(45.50, order.subtotal, 0.001)
    assertEquals(9.10, order.promoDiscount, 0.001)
    assertEquals(3.64, order.tax, 0.001)
    assertEquals(40.04, order.totalPaid, 0.001)
    assertEquals(5, PizzabiCatalog.timelineForStep(order).size)
  }

  @Test
  fun pizza_size_labels_and_slices_are_configured() {
    assertEquals(3, PizzaSize.entries.size)
    assertEquals("Medium 12\"", PizzaSize.MEDIUM_12.label)
    assertEquals("6 slices", PizzaSize.MEDIUM_12.slices)
  }

  @Test
  fun delivery_radius_enforces_eight_mile_hearth_zone() {
    val inZone =
      DeliveryAddress(
        id = "home",
        label = "HOME",
        street = "412 Maple Grove Ave",
        instructions = "Leave at door",
        distanceMiles = 3.2,
      )
    val outOfZone =
      DeliveryAddress(
        id = "far",
        label = "PARENTS",
        street = "742 Evergreen Terr",
        instructions = "Call at gate",
        distanceMiles = 11.4,
      )

    assertTrue(inZone.isWithinDeliveryRadius)
    assertFalse(outOfZone.isWithinDeliveryRadius)
  }

  @Test
  fun curbside_pickup_applies_ten_percent_discount_and_free_delivery() {
    val sampleItems =
      listOf(
        CartItem(
          id = "item_1",
          menuItemId = "margherita",
          name = "San Marzano Margherita",
          detailsSummary = "Medium 12\"",
          unitPrice = 20.00,
          quantity = 1,
          isVegetarian = true,
          imageResId = R.drawable.img_pizza_margherita_1795872894103,
          imageUrl = PizzabiCatalog.MARGHERITA_URL,
        )
      )

    val deliveryPricing =
      PizzabiViewModel.calculatePricing(
        items = sampleItems,
        promoApplied = true,
        isCurbsidePickup = false,
      )
    assertEquals(20.00, deliveryPricing.subtotal, 0.001)
    assertEquals(4.00, deliveryPricing.promoDiscount, 0.001)
    assertEquals(0.00, deliveryPricing.pickupDiscount, 0.001)
    assertEquals(2.49, deliveryPricing.deliveryFee, 0.001)
    assertEquals(4.00, deliveryPricing.totalSavings, 0.001)

    val pickupPricing =
      PizzabiViewModel.calculatePricing(
        items = sampleItems,
        promoApplied = true,
        isCurbsidePickup = true,
      )
    assertEquals(4.00, pickupPricing.promoDiscount, 0.001)
    assertEquals(2.00, pickupPricing.pickupDiscount, 0.001)
    assertEquals(0.00, pickupPricing.deliveryFee, 0.001)
    assertTrue(pickupPricing.isFreeDeliveryUnlocked)
    assertEquals(8.49, pickupPricing.totalSavings, 0.001)
    assertEquals(15.60, pickupPricing.totalPayable, 0.001)
  }

  @Test
  fun payment_options_and_dropoff_preferences_are_complete() {
    assertEquals(10, PaymentOptionId.entries.size)
    assertEquals(3, DropOffPreference.entries.size)
    assertEquals("Razorpay UPI", PaymentOptionId.UPI_SAVED.gatewayLabel)
    assertEquals("Leave at Door", DropOffPreference.LEAVE_AT_DOOR.label)
  }

  @Test
  fun curated_collections_all_have_matching_menu_items() {
    assertEquals(6, PizzabiCatalog.curatedCollections.size)
    PizzabiCatalog.curatedCollections.forEach { collection ->
      assertTrue(
        "Expected at least one menu item mapped to collection ${collection.id}",
        PizzabiCatalog.menuItems.any { collection.id in it.collectionIds },
      )
    }
  }

  @Test
  fun dietary_flags_quick_cravings_and_design_switcher_modes_are_configured() {
    assertTrue(PizzabiCatalog.menuItems.any { it.isVegan })
    assertTrue(PizzabiCatalog.menuItems.any { it.isGlutenFree })
    assertTrue(PizzabiCatalog.menuItems.any { it.isChefPick })
    assertTrue(PizzabiCatalog.menuItems.any { it.isQuickCraving })
    assertEquals(2, CategoriesDesignMode.entries.size)
    assertEquals(3, SearchDesignMode.entries.size)
    assertEquals(2, FavoritesDesignMode.entries.size)
    assertEquals(5, CategoryCollectionFilter.entries.size)
    assertEquals(2, OrdersDesignMode.entries.size)
    assertEquals(2, ProfileDesignMode.entries.size)
  }

  @Test
  fun loyalty_rewards_vault_and_portal_configs_are_complete() {
    assertEquals(3, ThemeAppearanceMode.entries.size)
    assertEquals(3, CrustBakePreference.entries.size)
    assertEquals(2, RefundDestinationMode.entries.size)
    assertEquals(4, PizzabiCatalog.bakeHouseRewards.size)
    assertEquals(2, PizzabiCatalog.defaultVaultUpis.size)
    assertEquals(2, PizzabiCatalog.defaultVaultCards.size)
    assertTrue(PizzabiCatalog.defaultVaultUpis.any { it.isDefault && it.vpa == "alex@okaxis" })

    val receiptOrder = PizzabiCatalog.defaultPastOrders.first { it.orderNumber == "#PZB-87102" }
    assertTrue(receiptOrder.isCompleted)
    assertEquals(40.04, receiptOrder.totalPaid, 0.001)

    val cancelledOrder = PizzabiCatalog.defaultPastOrders.first { it.orderNumber == "#PZB-82190" }
    assertTrue(cancelledOrder.isCancelled)
    assertEquals("rfnd_91823910", cancelledOrder.refundReference)
  }

  @Test
  fun nocturnal_dark_mode_checkout_hearth_assets_and_palette_are_configured() {
    assertTrue(com.example.ui.theme.DarkPizzabiPalette.isDark)
    assertFalse(com.example.ui.theme.LightPizzabiPalette.isDark)
    assertTrue(PizzabiCatalog.DARK_CHECKOUT_PEPPERONI_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_CHECKOUT_MARGHERITA_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_CHECKOUT_KNOTS_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_ADD_ADDRESS_MAP_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_DELIVERY_DETAILS_MAP_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_SUCCESS_HEARTH_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_EXPIRED_PEPPERONI_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_EXPIRED_MARGHERITA_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_EXPIRED_KNOTS_URL.startsWith("https://"))
  }

  @Test
  fun nocturnal_dark_mode_discovery_account_orders_assets_and_resolvers_work() {
    assertTrue(PizzabiCatalog.DARK_PROFILE_HUB_AVATAR_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_PERSONAL_INFO_AVATAR_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_REWARD_MARGHERITA_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_REWARD_KNOTS_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_REWARD_TIRAMISU_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_REWARD_EVOO_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_HEARTH_CAM_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_CATEGORIES_SPOTLIGHT_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_CAT_BANNER_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_SEARCH_SUGGESTION_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_SR_PEPPERONI_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_SR_DIAVOLA_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_SR_KNOTS_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_SR_CALZONE_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_FAV_PEPPERONI_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_FAV_MARGHERITA_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_FAV_KNOTS_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_FAV_DIAVOLA_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_FAV_TIRAMISU_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_FAV_SODA_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_ORDER_ACTIVE_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_ORDER_DIAVOLA_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_ORDER_VERACE_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_OD_COURIER_MARCO_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_OD_PEPPERONI_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_OD_MARGHERITA_URL.startsWith("https://"))
    assertTrue(PizzabiCatalog.DARK_OD_KNOTS_URL.startsWith("https://"))

    val woodFiredCollection =
      PizzabiCatalog.curatedCollections.first { it.id == "wood_fired_neapolitan" }
    assertEquals(
      woodFiredCollection.imageUrl,
      PizzabiCatalog.resolveCollectionImage(woodFiredCollection, isDark = false),
    )
    assertEquals(
      PizzabiCatalog.DARK_CAT_WOOD_FIRED_URL,
      PizzabiCatalog.resolveCollectionImage(woodFiredCollection, isDark = true),
    )

    val pepperoniItem = PizzabiCatalog.menuItems.first { it.id == "hot_honey_pepperoni" }
    assertEquals(
      pepperoniItem.imageUrl,
      PizzabiCatalog.resolveMenuItemImage(pepperoniItem, isDark = false),
    )
    assertEquals(
      PizzabiCatalog.DARK_PROD_PEPPERONI_URL,
      PizzabiCatalog.resolveMenuItemImage(pepperoniItem, isDark = true),
    )
  }
}
