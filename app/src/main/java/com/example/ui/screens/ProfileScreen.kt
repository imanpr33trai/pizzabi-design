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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.ui.components.PizzabiNetworkImage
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
              imageUrl = PizzabiCatalog.PROFILE_AVATAR_URL,
              fallbackResId = R.drawable.pizzabi_launcher_fg_1795872892895,
              contentDescription = "Alex Rivera",
              modifier =
                Modifier
                  .size(64.dp)
                  .clip(CircleShape)
                  .border(2.dp, colors.brandOliveText.copy(alpha = 0.4f), CircleShape),
            )
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "Alex Rivera",
                style = MaterialTheme.typography.headlineSmall,
                color = colors.textPrimary,
              )
              Text(
                text = "alex.rivera@pizzabi.club",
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

      // Preferences & Delivery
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

      // Saved Favorites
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
                    imageUrl = pizza.imageUrl,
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

      // Crust Guarantee Footer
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
