package com.example.model

import androidx.annotation.DrawableRes

enum class CategoriesDesignMode(val label: String) {
  GRID_2COL("2-Col Grid"),
  CURATED_LIST("Classic List"),
}

enum class SearchDesignMode(val label: String) {
  DEDICATED_SEARCH("Search Studio"),
  RESULTS_FILTERS("Results & Filter Sheet"),
  HOME_INLINE("Home Inline"),
}

enum class FavoritesDesignMode(val label: String) {
  DEDICATED_FAVORITES("Favorites Screen"),
  PROFILE_SAVED("Profile Section"),
}

enum class CategoryCollectionFilter(val label: String, val key: String) {
  ALL("All", "all"),
  WOOD_FIRED("Wood-Fired", "wood-fired"),
  CRISPY("Crispy & Folded", "crispy"),
  SIDES("Sides & Salads", "sides"),
  DOLCI("Dolci", "dolci"),
}

data class CuratedCollection(
  val id: String,
  val title: String,
  val subtitle: String,
  val badgeLabel: String,
  val filterGroup: String,
  val itemCountLabel: String,
  val isPopular: Boolean = false,
  val imageUrl: String,
  @DrawableRes val fallbackResId: Int,
)

enum class MenuCategory(val label: String) {
  ALL("All"),
  WOOD_FIRED("Wood-Fired Classic"),
  SPICY_BOLD("Spicy & Bold"),
  WHITE_TRUFFLE("White & Truffle"),
  VEGAN_GF("Vegan / GF"),
  SIGNATURE_SIDES("Signature Sides"),
  CRAFT_SODAS("Craft Sodas"),
}

enum class DietaryBadge(val label: String) {
  VEGETARIAN("Vegetarian"),
  BESTSELLER("Bestseller"),
  CHEF_SPECIAL("Chef Special"),
  VEGAN_GF("Vegan / GF"),
  ARTISAN_SIDE("Signature Side"),
  CRAFT_DRINK("Craft Soda"),
}

enum class SortOption(val label: String) {
  POPULAR("Most Popular"),
  TOP_RATED("Highest Rated"),
  PRICE_LOW("Price: Low to High"),
  PRICE_HIGH("Price: High to Low"),
  FASTEST("Fastest Oven Prep"),
}

data class MenuItem(
  val id: String,
  val name: String,
  val description: String,
  val basePrice: Double,
  val rating: Double,
  val reviewCount: Int,
  val prepTime: String,
  val prepMinutes: Int,
  val metaTag: String,
  val category: MenuCategory,
  val badge: DietaryBadge,
  val calories: Int,
  val isVegetarian: Boolean,
  val isSpicy: Boolean,
  val isPizza: Boolean,
  @DrawableRes val imageResId: Int,
  val imageUrl: String,
  val defaultHotHoneyChecked: Boolean = false,
  val priceFromLabel: Double = basePrice,
  val personalPrice: Double = (basePrice - 3.0).coerceAtLeast(12.0),
  val mediumPrice: Double = basePrice,
  val largePrice: Double = basePrice + 4.5,
  val isVegan: Boolean = false,
  val isGlutenFree: Boolean = false,
  val isChefPick: Boolean = false,
  val inStockNextSlot: Boolean = true,
  val isQuickCraving: Boolean = false,
  val collectionIds: List<String> = emptyList(),
)

enum class PizzaSize(val label: String, val slices: String) {
  PERSONAL_10("Personal 10\"", "4 slices"),
  MEDIUM_12("Medium 12\"", "6 slices"),
  LARGE_14("Large 14\"", "8 slices"),
}

enum class CrustOption(
  val id: String,
  val title: String,
  val subtitle: String,
  val extraCost: Double,
) {
  NEAPOLITAN(
    id = "neapolitan",
    title = "Classic Neapolitan Leopard",
    subtitle = "Aged 48h sourdough with airy blistered rims",
    extraCost = 0.00,
  ),
  THIN_ROMAN(
    id = "thin_roman",
    title = "Thin & Crispy Roman",
    subtitle = "Extra olive oil rolled for an audible crunch",
    extraCost = 1.00,
  ),
  GARLIC_STUFFED(
    id = "garlic_stuffed",
    title = "Garlic Herb Stuffed Crust",
    subtitle = "Pockets of molten fior di latte & roasted garlic",
    extraCost = 2.50,
  ),
}

data class ExtraTopping(
  val id: String,
  val name: String,
  val price: Double,
)

data class CartItem(
  val id: String,
  val menuItemId: String,
  val name: String,
  val detailsSummary: String,
  val unitPrice: Double,
  val quantity: Int,
  val isVegetarian: Boolean,
  @DrawableRes val imageResId: Int,
  val imageUrl: String,
  val specialInstructions: String = "",
)

data class PairingItem(
  val id: String,
  val name: String,
  val price: Double,
  val isBeverage: Boolean,
  val isVegetarian: Boolean = true,
  @DrawableRes val fallbackImageResId: Int,
)

enum class AddressTag(val label: String) {
  HOME("Home"),
  WORK("Work"),
  OTHER("Other"),
}

enum class DropOffPreference(val label: String, val shortNote: String) {
  LEAVE_AT_DOOR("Leave at Door", "Leave at front door."),
  HAND_IT_TO_ME("Hand It to Me", "Hand directly at entrance."),
  CALL_ON_ARRIVAL("Call on Arrival", "Call phone upon arrival."),
}

data class DeliveryAddress(
  val id: String,
  val label: String,
  val street: String,
  val instructions: String,
  val recipientName: String = "Alex Rivera",
  val phone: String = "+1 (555) 019-2834",
  val apartment: String = "",
  val locality: String = "Springfield Heights",
  val cityState: String = "Springfield, OR",
  val postalCode: String = "97477",
  val tag: AddressTag = AddressTag.HOME,
  val isDefault: Boolean = false,
  val distanceMiles: Double = 3.2,
) {
  val fullDisplayLine: String
    get() =
      listOf(street, apartment.takeIf { it.isNotBlank() }, cityState, postalCode)
        .filterNotNull()
        .joinToString(", ")

  val isWithinDeliveryRadius: Boolean
    get() = distanceMiles <= 8.0
}

enum class PaymentOptionId(val displayTitle: String, val gatewayLabel: String) {
  UPI_SAVED("alex@okaxis", "Razorpay UPI"),
  UPI_GPAY("Google Pay", "Razorpay UPI (GPay)"),
  UPI_PHONEPE("PhonePe", "Razorpay UPI (PhonePe)"),
  UPI_PAYTM("Paytm UPI", "Razorpay UPI (Paytm)"),
  SAVED_CARD_VISA("HDFC Bank Visa •• 4829", "Razorpay Card Vault"),
  NET_HDFC("HDFC NetBanking", "Razorpay NetBanking"),
  NET_ICICI("ICICI NetBanking", "Razorpay NetBanking"),
  NET_SBI("SBI NetBanking", "Razorpay NetBanking"),
  NET_AXIS("Axis NetBanking", "Razorpay NetBanking"),
  COD_CONTACTLESS("Pay on Delivery (Contactless)", "Doorstep QR / Cash"),
}

enum class PaymentSimulationOutcome(val label: String) {
  SUCCESS("Instant Approval"),
  FAILED("Bank Declined"),
  PENDING_BANK("Awaiting Webhook"),
  SLOT_EXPIRED("Oven Slot Timeout"),
}

enum class PaymentStatusMode {
  FAILED,
  PENDING,
}

enum class OrderStepStatus {
  COMPLETED,
  ACTIVE,
  PENDING,
}

data class OrderTimelineStep(
  val stepNumber: Int,
  val title: String,
  val timeLabel: String,
  val subtitle: String,
  val badgeLabel: String? = null,
)

data class OrderSummaryItem(
  val name: String,
  val details: String,
  val quantity: Int,
  val lineTotal: Double,
)

data class TrackedOrder(
  val orderNumber: String,
  val etaWindow: String,
  val etaDetail: String,
  val statusBadge: String,
  val heroHeadline: String,
  val currentStepIndex: Int, // 0..4 (2 = Baking in Wood-Fired Oven)
  val placedAtLabel: String,
  val deliveryWindowLabel: String,
  val subtotal: Double,
  val promoDiscount: Double,
  val deliveryFee: Double,
  val tax: Double,
  val totalPaid: Double,
  val paymentMethod: String,
  val address: String,
  val deliveryNote: String,
  val courierName: String,
  val courierRating: Double,
  val courierVehicle: String,
  val courierHint: String,
  val items: List<OrderSummaryItem>,
  val isCompleted: Boolean = false,
  val isCancelled: Boolean = false,
  val refundReference: String = "",
  val cancellationReason: String = "",
)

enum class OrdersDesignMode(val label: String) {
  HUB_REDESIGN("Orders Hub"),
  CLASSIC_LIST("Classic List"),
}

enum class ProfileDesignMode(val label: String) {
  ACCOUNT_HUB("Account Hub"),
  CLASSIC_PROFILE("Classic Profile"),
}

enum class ThemeAppearanceMode(val label: String, val subtitle: String) {
  WARM_IVORY("Warm Ivory", "Artisanal Daylight"),
  NOCTURNAL("Nocturnal", "Hearth Charcoal"),
  OS_MATCH("OS Match", "System Sync"),
}

enum class CrustBakePreference(val label: String, val subtitle: String) {
  LEOPARD_WELL_DONE(
    "Leopard Charred / Well Done",
    "Extra blistered 850°F crisp rims & charred spots",
  ),
  CLASSIC_SOFT(
    "Classic Neapolitan Soft",
    "48h pillowy fermented cornicione with tender chew",
  ),
  THIN_ROMAN(
    "Thin Roman Crisp",
    "Rolled thin for an audible cracker-crisp slice",
  ),
}

enum class RefundDestinationMode(val label: String, val subtitle: String) {
  ORIGINAL_METHOD("Original Payment Method", "UPI / Card • Instant or 3–5 business days"),
  HEARTH_WALLET("Pizzabi Hearth Wallet (+5% Bonus)", "Instant credit • Extra $2.00 bonus ember"),
}

data class VaultUpiItem(
  val id: String,
  val vpa: String,
  val bankLabel: String,
  val isVerified: Boolean = true,
  val isDefault: Boolean = false,
)

data class VaultCardItem(
  val id: String,
  val brand: String,
  val lastFour: String,
  val expiry: String,
  val nickname: String,
  val isDefault: Boolean = false,
)

data class HearthPerkItem(
  val id: String,
  val title: String,
  val subtitle: String,
  val badgeLabel: String,
  val pointsRequired: Int,
  val isClaimed: Boolean = false,
)

data class HearthRewardItem(
  val id: String,
  val title: String,
  val subtitle: String,
  val pointsCost: Int,
  val imageUrl: String,
  @DrawableRes val fallbackResId: Int,
  val menuItemId: String? = null,
)

data class LoyaltyActivityItem(
  val id: String,
  val title: String,
  val dateLabel: String,
  val pointsDelta: Int,
)

data class UserProfileAccountState(
  val fullName: String = "Alex Rivera",
  val mobileNumber: String = "+1 (555) 019-2834",
  val email: String = "alex.rivera@pizzabi.club",
  val tierSubtitle: String = "Culinary Explorer • Tier: Woodfire Patron",
  val birthdayDate: String = "October 14",
  val dietaryTags: Set<String> = setOf("Vegetarian", "No Mushrooms"),
  val crustBakePreference: CrustBakePreference = CrustBakePreference.LEOPARD_WELL_DONE,
  val ecoCutleryOnly: Boolean = true,
)

data class AppSettingsState(
  val themeAppearance: ThemeAppearanceMode = ThemeAppearanceMode.WARM_IVORY,
  val orderOvenTrackerAlerts: Boolean = true,
  val courierProximityPing: Boolean = true,
  val hearthDropsPromos: Boolean = true,
  val secretMenuWhatsapp: Boolean = false,
  val liveHearthCamEnabled: Boolean = true,
  val hapticsEnabled: Boolean = true,
  val highResPhotos: Boolean = true,
  val defaultOrderTab: String = "Active Orders",
  val biometricCheckout: Boolean = true,
  val cacheSizeLabel: String = "42.8 MB",
)

data class SavedPaymentVaultState(
  val upis: List<VaultUpiItem> = emptyList(),
  val cards: List<VaultCardItem> = emptyList(),
  val doorstepUpiQrEnabled: Boolean = true,
  val doorstepCodEnabled: Boolean = false,
  val refundDestination: RefundDestinationMode = RefundDestinationMode.ORIGINAL_METHOD,
)

data class LoyaltyRewardsState(
  val points: Int = 1420,
  val tierName: String = "Gold Hearth Master",
  val levelLabel: String = "Level 3",
  val nextTierName: String = "Woodfire Maestro",
  val pointsToNextTier: Int = 80,
  val tierProgress: Float = 0.94f,
  val memberQrId: String = "ID: PZB-ALX-9824",
  val perks: List<HearthPerkItem> = emptyList(),
  val redeemedRewardIds: Set<String> = emptySet(),
  val activity: List<LoyaltyActivityItem> = emptyList(),
)

data class CompletedOrderFeedbackState(
  val rating: Int = 5,
  val selectedTags: Set<String> = setOf("Piping Hot", "Crispy Leopard Crust"),
  val complimentText: String = "",
  val isSubmitted: Boolean = false,
)

