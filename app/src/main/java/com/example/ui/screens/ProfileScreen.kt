package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.model.ProfileDesignMode
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.theme.DeepOliveBrand
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun ProfileScreen(
  uiState: PizzabiUiState,
  onToggleTheme: () -> Unit,
  onOpenAddresses: () -> Unit,
  onOpenPaymentMethods: () -> Unit,
  onOpenPizzaCustomizer: (String) -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
  onOpenFavoritesScreen: () -> Unit = {},
  onOpenPersonalDietary: () -> Unit = {},
  onOpenPaymentVault: () -> Unit = onOpenPaymentMethods,
  onOpenOrdersHub: () -> Unit = {},
  onOpenHearthRewards: () -> Unit = {},
  onOpenAppSettings: () -> Unit = {},
) {
  if (uiState.discovery.profileDesignMode == ProfileDesignMode.CLASSIC_PROFILE) {
    ClassicProfileScreen(
      uiState = uiState,
      onToggleTheme = onToggleTheme,
      onOpenAddresses = onOpenAddresses,
      onOpenPaymentMethods = onOpenPaymentMethods,
      onOpenPizzaCustomizer = onOpenPizzaCustomizer,
      onOpenFavoritesScreen = onOpenFavoritesScreen,
      modifier = modifier,
    )
  } else {
    ProfileAccountHubScreen(
      uiState = uiState,
      onOpenPersonalDietary = onOpenPersonalDietary,
      onOpenPaymentVault = onOpenPaymentVault,
      onOpenAddresses = onOpenAddresses,
      onOpenOrdersHub = onOpenOrdersHub,
      onOpenHearthRewards = onOpenHearthRewards,
      onOpenFavoritesScreen = onOpenFavoritesScreen,
      onOpenAppSettings = onOpenAppSettings,
      onShowToast = onShowToast,
      modifier = modifier,
    )
  }
}

@Composable
private fun ProfileAccountHubScreen(
  uiState: PizzabiUiState,
  onOpenPersonalDietary: () -> Unit,
  onOpenPaymentVault: () -> Unit,
  onOpenAddresses: () -> Unit,
  onOpenOrdersHub: () -> Unit,
  onOpenHearthRewards: () -> Unit,
  onOpenFavoritesScreen: () -> Unit,
  onOpenAppSettings: () -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val account = uiState.account
  val loyalty = uiState.loyalty
  var showConciergeDialog by remember { mutableStateOf(false) }
  var showSignOutDialog by remember { mutableStateOf(false) }

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 640.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      // Deep Olive / Nocturnal Hero Profile Card
      item {
        Surface(
          onClick = onOpenHearthRewards,
          shape = RoundedCornerShape(24.dp),
          color = if (colors.isDark) colors.surfaceContainer else DeepOliveBrand,
          shadowElevation = 5.dp,
          border =
            BorderStroke(
              1.dp,
              colors.brass.copy(alpha = if (colors.isDark) 0.3f else 0.45f),
            ),
          modifier = Modifier.fillMaxWidth().testTag("profile_hero_card"),
        ) {
          Box(
            modifier =
              Modifier
                .fillMaxWidth()
                .then(
                  if (colors.isDark) {
                    Modifier.background(
                      Brush.linearGradient(
                        colors = listOf(colors.surfaceContainer, colors.surface, colors.surfaceLow)
                      )
                    )
                  } else Modifier
                )
          ) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
              ) {
                PizzabiNetworkImage(
                  imageUrl =
                    if (colors.isDark) PizzabiCatalog.DARK_PROFILE_HUB_AVATAR_URL
                    else PizzabiCatalog.PROFILE_AVATAR_URL,
                  fallbackResId = R.drawable.pizzabi_launcher_fg_1795872892895,
                  contentDescription = account.fullName,
                  modifier =
                    Modifier
                      .size(64.dp)
                      .clip(CircleShape)
                      .border(2.dp, colors.brass, CircleShape),
                )
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = account.fullName,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (colors.isDark) colors.textPrimary else Color.White,
                  )
                  Text(
                    text = account.email,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
                  )
                  Spacer(modifier = Modifier.height(6.dp))
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.brass.copy(alpha = if (colors.isDark) 0.16f else 0.22f),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.WorkspacePremium,
                        contentDescription = null,
                        tint = colors.brass,
                        modifier = Modifier.size(13.dp),
                      )
                      Text(
                        text = "${loyalty.tierName.uppercase()} • ${loyalty.levelLabel}",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.brass,
                      )
                    }
                  }
                }
              }

              Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (colors.isDark) colors.surfaceLowest.copy(alpha = 0.85f) else Color.Transparent,
                modifier = Modifier.fillMaxWidth(),
              ) {
                Column(
                  modifier = Modifier.padding(if (colors.isDark) 12.dp else 0.dp),
                  verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                  ) {
                    Text(
                      text = "${loyalty.points} Hearth Points",
                      style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                      color = if (colors.isDark) colors.brass else Color.White,
                    )
                    Text(
                      text = "${(loyalty.tierProgress * 100).toInt()}% to ${loyalty.nextTierName}",
                      style = MaterialTheme.typography.labelSmall,
                      color = if (colors.isDark) colors.terracottaAccent else colors.brass,
                    )
                  }
                  LinearProgressIndicator(
                    progress = { loyalty.tierProgress },
                    color = colors.brass,
                    trackColor =
                      if (colors.isDark) colors.surfaceElevated
                      else Color.White.copy(alpha = 0.16f),
                    modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(50)),
                  )
                }
              }
            }
          }
        }
      }

      // 3-Tile Quick Stats Row
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          QuickStatTile(
            value = "18 Feasts",
            label = "Wood-Fired",
            modifier = Modifier.weight(1f),
            onClick = onOpenOrdersHub,
          )
          QuickStatTile(
            value = "Hot Honey",
            label = "Top Craving",
            modifier = Modifier.weight(1f),
            onClick = onOpenFavoritesScreen,
          )
          QuickStatTile(
            value = "4.9 ★",
            label = "Avg Rating",
            modifier = Modifier.weight(1f),
            onClick = onOpenHearthRewards,
          )
        }
      }

      // Account & Hearth Preferences Group
      item {
        AccountNavGroup(title = "Account & Hearth Preferences") {
          AccountNavRow(
            icon = Icons.Filled.Person,
            iconTint = colors.brandOliveText,
            title = "Personal Info & Dietary Preferences",
            subtitle = "${account.dietaryTags.joinToString(", ").ifEmpty { "All ingredients" }} • ${account.crustBakePreference.label}",
            testTag = "hub_personal_dietary_row",
            onClick = onOpenPersonalDietary,
          )
          HorizontalDivider(color = colors.borderSubtle)
          AccountNavRow(
            icon = Icons.Filled.AccountBalanceWallet,
            iconTint = colors.sage,
            title = "Saved Payment Methods & Razorpay Vault",
            subtitle =
              uiState.paymentVault.upis.firstOrNull { it.isDefault }?.vpa
                ?: uiState.checkout.selectedPaymentOption.displayTitle,
            testTag = "profile_payment_methods_row",
            onClick = onOpenPaymentVault,
          )
          HorizontalDivider(color = colors.borderSubtle)
          AccountNavRow(
            icon = Icons.Filled.LocationOn,
            iconTint = colors.terracotta,
            title = "Delivery Addresses",
            subtitle = "${uiState.selectedAddress.label} • ${uiState.selectedAddress.street}",
            testTag = "hub_delivery_addresses_row",
            onClick = onOpenAddresses,
          )
        }
      }

      // Activity & Perks Group
      item {
        AccountNavGroup(title = "Activity & Perks") {
          AccountNavRow(
            icon = Icons.Filled.ReceiptLong,
            iconTint = colors.terracotta,
            title = "My Orders Hub",
            subtitle = "${uiState.activeOrder.orderNumber} ${uiState.activeOrder.statusBadge} • ${uiState.pastOrders.size} past",
            testTag = "hub_orders_row",
            onClick = onOpenOrdersHub,
          )
          HorizontalDivider(color = colors.borderSubtle)
          AccountNavRow(
            icon = Icons.Filled.WorkspacePremium,
            iconTint = colors.brass,
            title = "Hearth Rewards & Loyalty Club",
            subtitle = "${loyalty.points} Embers • ${loyalty.pointsToNextTier} pts to ${loyalty.nextTierName}",
            testTag = "hub_rewards_row",
            onClick = onOpenHearthRewards,
          )
          HorizontalDivider(color = colors.borderSubtle)
          AccountNavRow(
            icon = Icons.Filled.Favorite,
            iconTint = colors.terracotta,
            title = "Saved Artisanal Pies (${uiState.favorites.size})",
            subtitle = "Quick-add your favorite wood-fired bakes",
            testTag = "profile_open_favorites_btn",
            onClick = onOpenFavoritesScreen,
          )
        }
      }

      // Studio & Support Group
      item {
        AccountNavGroup(title = "Studio & Support") {
          AccountNavRow(
            icon = Icons.Filled.Tune,
            iconTint = colors.brandOliveText,
            title = "App Settings & Appearance",
            subtitle = "${uiState.appSettings.themeAppearance.label} • Biometrics & Alerts",
            testTag = "hub_app_settings_row",
            onClick = onOpenAppSettings,
          )
          HorizontalDivider(color = colors.borderSubtle)
          AccountNavRow(
            icon = Icons.Filled.SupportAgent,
            iconTint = colors.sage,
            title = "Kitchen Concierge & Support",
            subtitle = "Live dough & delivery specialists • Avg reply 45s",
            testTag = "hub_concierge_row",
            onClick = { showConciergeDialog = true },
          )
        }
      }

      // Baker's Pro Tip Card
      item {
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = if (colors.isDark) colors.surfaceContainer else colors.brassSoft,
          border = BorderStroke(1.dp, colors.brass.copy(alpha = if (colors.isDark) 0.3f else 0.45f)),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Lightbulb,
              contentDescription = null,
              tint = if (colors.isDark) colors.brass else colors.terracotta,
              modifier = Modifier.size(20.dp),
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
              Text(
                text = "Baker's Pro Tip",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = colors.textPrimary,
              )
              Text(
                text =
                  "48-hour cold-fermented sourdough crisps right back up when warmed on a dry cast-iron skillet for 3 minutes.",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
              )
            }
          }
        }
      }

      // Sign Out CTA
      item {
        OutlinedButton(
          onClick = { showSignOutDialog = true },
          shape = RoundedCornerShape(50),
          colors =
            androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
              containerColor = if (colors.isDark) colors.surfaceElevated else Color.Transparent
            ),
          border = BorderStroke(1.dp, colors.terracotta.copy(alpha = if (colors.isDark) 0.35f else 0.55f)),
          modifier = Modifier.fillMaxWidth().height(48.dp).testTag("hub_sign_out_btn"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.Logout,
            contentDescription = null,
            tint = if (colors.isDark) colors.terracottaAccent else colors.terracotta,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.size(8.dp))
          Text(
            text = "Sign Out of Pizzabi",
            color = if (colors.isDark) colors.terracottaAccent else colors.terracotta,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }

  if (showConciergeDialog) {
    AlertDialog(
      onDismissRequest = { showConciergeDialog = false },
      title = { Text("Kitchen Concierge & Support") },
      text = {
        Text(
          "Hi ${account.fullName.substringBefore(" ")}! Our Hearth Specialists are online for live oven updates, dietary questions, or instant refund reviews."
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            showConciergeDialog = false
            onShowToast("Connected to Kitchen Concierge (Priority Gold Queue)")
          }
        ) {
          Text("Start Live Chat")
        }
      },
      dismissButton = {
        TextButton(onClick = { showConciergeDialog = false }) { Text("Close") }
      },
    )
  }

  if (showSignOutDialog) {
    AlertDialog(
      onDismissRequest = { showSignOutDialog = false },
      title = { Text("Sign Out of Pizzabi?") },
      text = {
        Text(
          "Your live oven order ${uiState.activeOrder.orderNumber} is still baking. Stay signed in to receive Vespa courier arrival pings."
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            showSignOutDialog = false
            onShowToast("Session synced — signed out cleanly")
          }
        ) {
          Text("Sign Out", color = colors.terracotta, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showSignOutDialog = false }) { Text("Stay Signed In") }
      },
    )
  }
}

@Composable
private fun QuickStatTile(
  value: String,
  label: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(16.dp),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
    modifier = modifier,
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
      Text(
        text = value,
        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
        color = colors.brandOliveText,
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = colors.textSecondary,
      )
    }
  }
}

@Composable
private fun AccountNavGroup(
  title: String,
  content: @Composable () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
    Text(
      text = title,
      style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
      color = colors.textSecondary,
    )
    Surface(
      shape = RoundedCornerShape(18.dp),
      color = colors.surface,
      border = BorderStroke(1.dp, colors.borderSubtle),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column { content() }
    }
  }
}

@Composable
private fun AccountNavRow(
  icon: ImageVector,
  iconTint: Color,
  title: String,
  subtitle: String,
  testTag: String,
  onClick: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier =
      Modifier
        .fillMaxWidth()
        .clickable(onClick = onClick)
        .padding(horizontal = 16.dp, vertical = 14.dp)
        .testTag(testTag),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier.weight(1f),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = iconTint,
        modifier = Modifier.size(22.dp),
      )
      Column {
        Text(title, style = MaterialTheme.typography.titleSmall, color = colors.textPrimary)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
      }
    }
    Icon(
      imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
      contentDescription = null,
      tint = colors.textSecondary,
    )
  }
}

@Composable
private fun ClassicProfileScreen(
  uiState: PizzabiUiState,
  onToggleTheme: () -> Unit,
  onOpenAddresses: () -> Unit,
  onOpenPaymentMethods: () -> Unit,
  onOpenPizzaCustomizer: (String) -> Unit,
  onOpenFavoritesScreen: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val favoritePizzas = PizzabiCatalog.menuItems.filter { it.id in uiState.favorites }

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 640.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        Surface(
          shape = RoundedCornerShape(22.dp),
          color = colors.surface,
          border = BorderStroke(1.dp, colors.borderSubtle),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            PizzabiNetworkImage(
              imageUrl =
                if (colors.isDark) PizzabiCatalog.DARK_PROFILE_HUB_AVATAR_URL
                else PizzabiCatalog.PROFILE_AVATAR_URL,
              fallbackResId = R.drawable.pizzabi_launcher_fg_1795872892895,
              contentDescription = uiState.account.fullName,
              modifier =
                Modifier
                  .size(64.dp)
                  .clip(CircleShape)
                  .border(2.dp, colors.brandOliveText.copy(alpha = 0.4f), CircleShape),
            )
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = uiState.account.fullName,
                style = MaterialTheme.typography.headlineSmall,
                color = colors.textPrimary,
              )
              Text(
                text = uiState.account.email,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.textSecondary,
              )
              Spacer(modifier = Modifier.height(6.dp))
              Surface(
                shape = RoundedCornerShape(50),
                color = colors.brassSoft,
                border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.4f)),
              ) {
                Text(
                  text = "ARTISANAL CLUB MEMBER",
                  style = MaterialTheme.typography.labelSmall,
                  color = if (colors.isDark) colors.brass else Color(0xFF78350F),
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
            }
          }
        }
      }

      item {
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = colors.surface,
          border = BorderStroke(1.dp, colors.borderSubtle),
        ) {
          Column {
            Row(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .clickable(onClick = onToggleTheme)
                  .padding(horizontal = 16.dp, vertical = 14.dp)
                  .testTag("profile_dark_mode_row"),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Icon(Icons.Filled.DarkMode, contentDescription = null, tint = colors.brandOliveText)
                Column {
                  Text("Artisanal Dark Theme", style = MaterialTheme.typography.titleSmall)
                  Text(
                    "Deep forest slate evening palette",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                }
              }
              Switch(
                checked = uiState.isDarkTheme,
                onCheckedChange = { onToggleTheme() },
                colors =
                  SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = colors.brandOlive,
                  ),
              )
            }

            HorizontalDivider(color = colors.borderSubtle)

            Row(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .clickable(onClick = onOpenAddresses)
                  .padding(horizontal = 16.dp, vertical = 14.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f),
              ) {
                Icon(Icons.Filled.LocationOn, contentDescription = null, tint = colors.terracotta)
                Column {
                  Text("Delivery Address", style = MaterialTheme.typography.titleSmall)
                  Text(
                    "${uiState.selectedAddress.label} • ${uiState.selectedAddress.street}",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                }
              }
              Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = colors.textSecondary,
              )
            }

            HorizontalDivider(color = colors.borderSubtle)

            Row(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .clickable(onClick = onOpenPaymentMethods)
                  .padding(horizontal = 16.dp, vertical = 14.dp)
                  .testTag("profile_payment_methods_row"),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Icon(Icons.Filled.CreditCard, contentDescription = null, tint = colors.sage)
                Column {
                  Text("Payment Methods", style = MaterialTheme.typography.titleSmall)
                  Text(
                    text = "Razorpay • ${uiState.checkout.selectedPaymentOption.displayTitle}",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                }
              }
              Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = colors.textSecondary,
              )
            }
          }
        }
      }

      item {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Saved Artisanal Pies (${favoritePizzas.size})",
              style = MaterialTheme.typography.titleMedium,
              color = colors.textPrimary,
            )
            Surface(
              onClick = onOpenFavoritesScreen,
              shape = RoundedCornerShape(50),
              color = colors.brandOliveSoft,
              modifier = Modifier.testTag("profile_open_favorites_btn"),
            ) {
              Text(
                text = "Open Gallery",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = colors.brandOliveText,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
              )
            }
          }
          if (favoritePizzas.isEmpty()) {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Text(
                text = "Tap the heart icon on any pizza to bookmark your favorites.",
                style = MaterialTheme.typography.bodyMedium,
                color = colors.textSecondary,
                modifier = Modifier.padding(16.dp),
              )
            }
          } else {
            favoritePizzas.forEach { pizza ->
              Surface(
                onClick = { onOpenPizzaCustomizer(pizza.id) },
                shape = RoundedCornerShape(16.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.borderSubtle),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier = Modifier.padding(12.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  PizzabiNetworkImage(
                    imageUrl = PizzabiCatalog.resolveMenuItemImage(pizza, colors.isDark),
                    fallbackResId = pizza.imageResId,
                    contentDescription = pizza.name,
                    modifier = Modifier.size(56.dp).clip(RoundedCornerShape(12.dp)),
                  )
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = pizza.name,
                      style = MaterialTheme.typography.titleSmall,
                      color = colors.textPrimary,
                    )
                    Text(
                      text = "$${"%.2f".format(pizza.basePrice)} • ${pizza.metaTag}",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                  Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = null,
                    tint = colors.terracotta,
                    modifier = Modifier.size(20.dp),
                  )
                }
              }
            }
          }
        }
      }

      item {
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = colors.sageSoft,
          border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.35f)),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.VerifiedUser,
              contentDescription = null,
              tint = colors.sage,
            )
            Text(
              text = "All deliveries protected by the Pizzabi 850°F Crust Guarantee.",
              style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
              color = colors.brandOliveText,
            )
          }
        }
      }
    }
  }
}
