package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DashboardCustomize
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CategoriesDesignMode
import com.example.model.FavoritesDesignMode
import com.example.model.OrdersDesignMode
import com.example.model.ProfileDesignMode
import com.example.model.SearchDesignMode
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.DiscoveryAndSwitcherState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DesignSwitcherOverlay(
  discovery: DiscoveryAndSwitcherState,
  onSetHidden: (Boolean) -> Unit,
  onSelectCategoriesMode: (CategoriesDesignMode) -> Unit,
  onSelectSearchMode: (SearchDesignMode) -> Unit,
  onSelectFavoritesMode: (FavoritesDesignMode) -> Unit,
  onNavigateRoute: (String) -> Unit,
  modifier: Modifier = Modifier,
  onSelectOrdersMode: (OrdersDesignMode) -> Unit = {},
  onSelectProfileMode: (ProfileDesignMode) -> Unit = {},
  isDarkTheme: Boolean = false,
  onToggleTheme: () -> Unit = {},
) {
  val colors = MaterialTheme.pizzabiColors
  var showSheet by remember { mutableStateOf(false) }

  Box(
    modifier =
      modifier
        .statusBarsPadding()
        .navigationBarsPadding(),
    contentAlignment = Alignment.CenterEnd,
  ) {
    AnimatedContent(
      targetState = discovery.isDesignSwitcherHidden,
      transitionSpec = { fadeIn() togetherWith fadeOut() },
      label = "design_switcher_dock",
    ) { hidden ->
      if (hidden) {
        // Minimal edge restore tab when hidden
        Surface(
          onClick = { onSetHidden(false) },
          shape = RoundedCornerShape(topStart = 14.dp, bottomStart = 14.dp),
          color = colors.brandOlive.copy(alpha = 0.72f),
          border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.45f)),
          shadowElevation = 4.dp,
          modifier =
            Modifier
              .height(52.dp)
              .width(24.dp)
              .testTag("design_switcher_restore_tab"),
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
              contentDescription = "Show Design Switcher",
              tint = Color.White,
              modifier = Modifier.size(16.dp),
            )
          }
        }
      } else {
        // Side floating pill with open + quick hide action
        Surface(
          shape = RoundedCornerShape(topStart = 24.dp, bottomStart = 24.dp),
          color = colors.brandOlive,
          border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.55f)),
          shadowElevation = 8.dp,
          modifier = Modifier.testTag("design_switcher_pill"),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(start = 10.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
          ) {
            Row(
              modifier =
                Modifier
                  .minimumInteractiveComponentSize()
                  .clip(RoundedCornerShape(18.dp))
                  .clickable { showSheet = true }
                  .padding(horizontal = 4.dp, vertical = 4.dp)
                  .testTag("design_switcher_open_button"),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.Layers,
                contentDescription = "Open Design Switcher",
                tint = colors.brass,
                modifier = Modifier.size(17.dp),
              )
              Text(
                text = "Designs",
                style =
                  MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.5.sp,
                  ),
                color = Color.White,
              )
            }
            Box(
              modifier =
                Modifier
                  .size(32.dp)
                  .clip(CircleShape)
                  .clickable { onSetHidden(true) }
                  .testTag("design_switcher_hide_button"),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Hide Design Switcher",
                tint = Color.White.copy(alpha = 0.85f),
                modifier = Modifier.size(18.dp),
              )
            }
          }
        }
      }
    }
  }

  if (showSheet) {
    ModalBottomSheet(
      onDismissRequest = { showSheet = false },
      containerColor = colors.surface,
      contentColor = colors.textPrimary,
    ) {
      Column(
        modifier =
          Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f),
          ) {
            Surface(
              shape = CircleShape,
              color = colors.brandOliveSoft,
              modifier = Modifier.size(38.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Filled.DashboardCustomize,
                  contentDescription = null,
                  tint = colors.brandOliveText,
                  modifier = Modifier.size(20.dp),
                )
              }
            }
            Column {
              Text(
                text = "Design Switcher",
                style = MaterialTheme.typography.titleLarge,
                color = colors.textPrimary,
              )
              Text(
                text = "Toggle alternate screen designs or jump directly",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
              )
            }
          }
          Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(
              onClick = {
                onSetHidden(true)
                showSheet = false
              },
              modifier = Modifier.testTag("switcher_sheet_hide_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.VisibilityOff,
                contentDescription = null,
                tint = colors.textSecondary,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text("Hide Tab", color = colors.textSecondary, fontWeight = FontWeight.SemiBold)
            }
            IconButton(onClick = { showSheet = false }) {
              Icon(
                imageVector = Icons.Filled.Close,
                contentDescription = "Close Design Switcher",
                tint = colors.textSecondary,
              )
            }
          }
        }

        HorizontalDivider(color = colors.borderSubtle)

        // 0. Theme Appearance Switcher (Warm Ivory vs Nocturnal Dark Mode)
        VariantSelectorCard(
          icon = Icons.Filled.DarkMode,
          title = "Theme Appearance",
          subtitle = "Preview Warm Ivory Light or Nocturnal Dark Mode across screens",
        ) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            SwitcherChoiceChip(
              label = "Warm Ivory (Light)",
              selected = !isDarkTheme,
              onClick = {
                if (isDarkTheme) onToggleTheme()
                showSheet = false
              },
              testTag = "switcher_theme_light",
            )
            SwitcherChoiceChip(
              label = "Nocturnal (Dark)",
              selected = isDarkTheme,
              onClick = {
                if (!isDarkTheme) onToggleTheme()
                showSheet = false
              },
              testTag = "switcher_theme_dark",
            )
          }
        }

        // 1. Categories Duplicate Design Switcher
        VariantSelectorCard(
          icon = Icons.Filled.GridView,
          title = "Categories Design",
          subtitle = "Switch between new 2-Col Editorial Grid and Classic List",
        ) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            CategoriesDesignMode.entries.forEach { mode ->
              val selected = discovery.categoriesDesignMode == mode
              SwitcherChoiceChip(
                label = mode.label,
                selected = selected,
                onClick = {
                  onSelectCategoriesMode(mode)
                  onNavigateRoute("categories")
                  showSheet = false
                },
                testTag = "switcher_cat_${mode.name}",
              )
            }
          }
        }

        // 2. Search Duplicate Design Switcher
        VariantSelectorCard(
          icon = Icons.Filled.Search,
          title = "Search & Filter Design",
          subtitle = "Switch Home search tap behavior or preview filter sheet",
        ) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            SearchDesignMode.entries.forEach { mode ->
              val selected = discovery.searchDesignMode == mode
              SwitcherChoiceChip(
                label = mode.label,
                selected = selected,
                onClick = {
                  onSelectSearchMode(mode)
                  when (mode) {
                    SearchDesignMode.DEDICATED_SEARCH -> onNavigateRoute("search")
                    SearchDesignMode.RESULTS_FILTERS -> onNavigateRoute("search_results/true")
                    SearchDesignMode.HOME_INLINE -> onNavigateRoute("home")
                  }
                  showSheet = false
                },
                testTag = "switcher_search_${mode.name}",
              )
            }
          }
        }

        // 3. Favorites Duplicate Design Switcher
        VariantSelectorCard(
          icon = Icons.Filled.Favorite,
          title = "Favorites Design",
          subtitle = "Switch between dedicated Favorites gallery and Profile list",
        ) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            FavoritesDesignMode.entries.forEach { mode ->
              val selected = discovery.favoritesDesignMode == mode
              SwitcherChoiceChip(
                label = mode.label,
                selected = selected,
                onClick = {
                  onSelectFavoritesMode(mode)
                  when (mode) {
                    FavoritesDesignMode.DEDICATED_FAVORITES -> onNavigateRoute("favorites")
                    FavoritesDesignMode.PROFILE_SAVED -> onNavigateRoute("profile")
                  }
                  showSheet = false
                },
                testTag = "switcher_fav_${mode.name}",
              )
            }
          }
        }

        // 4. Orders Duplicate Design Switcher
        VariantSelectorCard(
          icon = Icons.Filled.ReceiptLong,
          title = "Orders Design",
          subtitle = "Switch between My Orders Hub and Classic Orders List",
        ) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            OrdersDesignMode.entries.forEach { mode ->
              val selected = discovery.ordersDesignMode == mode
              SwitcherChoiceChip(
                label = mode.label,
                selected = selected,
                onClick = {
                  onSelectOrdersMode(mode)
                  onNavigateRoute("orders")
                  showSheet = false
                },
                testTag = "switcher_orders_${mode.name}",
              )
            }
          }
        }

        // 5. Profile Duplicate Design Switcher
        VariantSelectorCard(
          icon = Icons.Filled.Person,
          title = "Profile & Account Design",
          subtitle = "Switch between Profile Account Hub and Classic Profile",
        ) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            ProfileDesignMode.entries.forEach { mode ->
              val selected = discovery.profileDesignMode == mode
              SwitcherChoiceChip(
                label = mode.label,
                selected = selected,
                onClick = {
                  onSelectProfileMode(mode)
                  onNavigateRoute("profile")
                  showSheet = false
                },
                testTag = "switcher_profile_${mode.name}",
              )
            }
          }
        }

        // Quick Jump to All Stitch Screens
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Tune,
              contentDescription = null,
              tint = colors.terracotta,
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = "Quick Preview Screens",
              style = MaterialTheme.typography.titleSmall,
              color = colors.textPrimary,
            )
          }
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            QuickJumpPill("Order Details") {
              onNavigateRoute("order_details")
              showSheet = false
            }
            QuickJumpPill("Orders Hub") {
              onSelectOrdersMode(OrdersDesignMode.HUB_REDESIGN)
              onNavigateRoute("orders")
              showSheet = false
            }
            QuickJumpPill("Completed Receipt") {
              onNavigateRoute("completed_order_receipt")
              showSheet = false
            }
            QuickJumpPill("Cancel & Refund") {
              onNavigateRoute("order_cancellation_refund")
              showSheet = false
            }
            QuickJumpPill("Profile Hub") {
              onSelectProfileMode(ProfileDesignMode.ACCOUNT_HUB)
              onNavigateRoute("profile")
              showSheet = false
            }
            QuickJumpPill("Hearth Rewards") {
              onNavigateRoute("hearth_rewards")
              showSheet = false
            }
            QuickJumpPill("Payment Vault") {
              onNavigateRoute("saved_payment_methods")
              showSheet = false
            }
            QuickJumpPill("Personal & Dietary") {
              onNavigateRoute("personal_info_dietary")
              showSheet = false
            }
            QuickJumpPill("App Settings") {
              onNavigateRoute("app_settings")
              showSheet = false
            }
            QuickJumpPill("Favorites") {
              onNavigateRoute("favorites")
              showSheet = false
            }
            QuickJumpPill("Search") {
              onNavigateRoute("search")
              showSheet = false
            }
            QuickJumpPill("Search & Filter Sheet") {
              onNavigateRoute("search_results/true")
              showSheet = false
            }
            QuickJumpPill("Category Products") {
              onNavigateRoute("category_products/wood_fired_neapolitan")
              showSheet = false
            }
            QuickJumpPill("Categories Grid") {
              onSelectCategoriesMode(CategoriesDesignMode.GRID_2COL)
              onNavigateRoute("categories")
              showSheet = false
            }
            QuickJumpPill("Cart Review") {
              onNavigateRoute("cart_review")
              showSheet = false
            }
            QuickJumpPill("Delivery Details") {
              onNavigateRoute("delivery_details")
              showSheet = false
            }
            QuickJumpPill("Add Address") {
              onNavigateRoute("add_address")
              showSheet = false
            }
            QuickJumpPill("Radius Alert") {
              onNavigateRoute("delivery_radius_alert")
              showSheet = false
            }
            QuickJumpPill("Payment Method") {
              onNavigateRoute("payment_method")
              showSheet = false
            }
            QuickJumpPill("Payment Status") {
              onNavigateRoute("payment_status/FAILED")
              showSheet = false
            }
            QuickJumpPill("Payment Success") {
              onNavigateRoute("payment_success")
              showSheet = false
            }
            QuickJumpPill("Slot Expired") {
              onNavigateRoute("oven_slot_expired")
              showSheet = false
            }
          }
        }
      }
    }
  }
}

@Composable
private fun VariantSelectorCard(
  icon: ImageVector,
  title: String,
  subtitle: String,
  content: @Composable () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = colors.surfaceContainer,
    border = BorderStroke(1.dp, colors.borderSubtle),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = colors.brandOliveText,
          modifier = Modifier.size(18.dp),
        )
        Column {
          Text(title, style = MaterialTheme.typography.titleSmall, color = colors.textPrimary)
          Text(subtitle, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
        }
      }
      content()
    }
  }
}

@Composable
private fun SwitcherChoiceChip(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  testTag: String,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(50),
    color = if (selected) colors.brandOlive else colors.surface,
    border = BorderStroke(1.dp, if (selected) colors.brandOlive else colors.borderSubtle),
    modifier = Modifier.testTag(testTag),
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
      color = if (selected) Color.White else colors.textPrimary,
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
    )
  }
}

@Composable
private fun QuickJumpPill(label: String, onClick: () -> Unit) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(12.dp),
    color = colors.brassSoft,
    border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.45f)),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Icon(
        imageVector = Icons.Filled.Visibility,
        contentDescription = null,
        tint = colors.terracotta,
        modifier = Modifier.size(14.dp),
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
        color = colors.textPrimary,
      )
    }
  }
}
