package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalPizza
import androidx.compose.material.icons.filled.LocationOff
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState
import kotlinx.coroutines.delay

@Composable
fun DeliveryRadiusAlertScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onEditAttemptedAddress: () -> Unit,
  onSwitchToCurbsidePickup: () -> Unit,
  onSelectAlternativeAddress: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val attempted = uiState.checkout.attemptedOutOfRangeAddress
  val attemptedStreet = attempted?.fullDisplayLine ?: "742 Evergreen Terr, Springfield Heights"
  val actualDistance = attempted?.distanceMiles?.takeIf { it > 8.0 } ?: 11.4

  var heldSeconds by remember { mutableIntStateOf(899) } // 14:59
  LaunchedEffect(Unit) {
    while (heldSeconds > 0) {
      delay(1_000)
      heldSeconds -= 1
    }
  }
  val mins = heldSeconds / 60
  val secs = heldSeconds % 60
  val heldFormatted = "%02d:%02d".format(mins, secs)

  val subtotal = if (uiState.pricing.subtotal > 0) uiState.pricing.subtotal else 45.50
  val packaging = 1.50
  val tax = if (uiState.pricing.tax > 0) uiState.pricing.tax else 4.64
  val orderTotalExclDelivery = subtotal + packaging + tax

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.fillMaxSize().widthIn(max = 640.dp)) {
      PizzabiStackTopBar(
        title = "Delivery Radius Alert",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )

      Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 132.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          // 1. 850°F Thermal Warning Card
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.brassSoft,
              border = BorderStroke(1.dp, colors.borderSubtle),
              shadowElevation = 1.dp,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(colors.brass.copy(alpha = 0.25f)),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.LocalFireDepartment,
                      contentDescription = null,
                      tint = colors.terracotta,
                      modifier = Modifier.size(22.dp),
                    )
                  }
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.surfaceContainer,
                  ) {
                    Text(
                      text = "QUALITY PROMISE",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.textSecondary,
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                  }
                }

                Text(
                  text = "850°F Thermal Integrity Limit",
                  style = MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp),
                  color = colors.textPrimary,
                )
                Text(
                  text = "Destination is outside our 8.0-mile Artisanal Delivery Radius",
                  style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp),
                  color = colors.terracotta,
                )
                Text(
                  text =
                    "To guarantee that your blistered sourdough crust arrives crisp and hot straight from our oak-fired ovens, we strictly deliver within 8 miles of our Elmwood Market hearth. Your destination is ${"%.1f".format(actualDistance)} miles away.",
                  style = MaterialTheme.typography.bodyMedium,
                  color = colors.textSecondary,
                )

                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = colors.surface,
                  border = BorderStroke(1.dp, colors.borderSubtle),
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Radar,
                        contentDescription = null,
                        tint = colors.textSecondary,
                        modifier = Modifier.size(18.dp),
                      )
                      Text(
                        text = "Hearth Perimeter",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                      )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                      Surface(shape = RoundedCornerShape(50), color = colors.sageSoft) {
                        Text(
                          text = "Max 8.0 mi",
                          style = MaterialTheme.typography.labelSmall,
                          color = colors.sage,
                          modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        )
                      }
                      Surface(shape = RoundedCornerShape(50), color = colors.terracottaSoft) {
                        Text(
                          text = "Actual ${"%.1f".format(actualDistance)} mi",
                          style = MaterialTheme.typography.labelSmall,
                          color = colors.terracotta,
                          modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          // 2. Attempted Destination Details Card
          item {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Row(
                  verticalAlignment = Alignment.Top,
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                  modifier = Modifier.weight(1f),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(colors.surfaceContainer),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.LocationOff,
                      contentDescription = null,
                      tint = colors.textSecondary,
                      modifier = Modifier.size(19.dp),
                    )
                  }
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = "ATTEMPTED DELIVERY ADDRESS",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.textSecondary,
                    )
                    Text(
                      text = attemptedStreet,
                      style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp),
                      color = colors.textPrimary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                      text = "${"%.1f".format(actualDistance)} miles from Elmwood Market Hearth",
                      style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                      color = colors.terracotta,
                    )
                  }
                }
                IconButton(onClick = onEditAttemptedAddress) {
                  Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = "Edit attempted address",
                    tint = colors.textPrimary,
                    modifier = Modifier.size(18.dp),
                  )
                }
              }
            }
          }

          // 3. Alternative Solutions Header & Cards
          item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = "Alternative Solutions",
                  style = MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp),
                  color = colors.textPrimary,
                )
                Text(
                  text = "Keep your fresh order",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                )
              }

              // Option A: Curbside Pickup
              Surface(
                onClick = onSwitchToCurbsidePickup,
                shape = RoundedCornerShape(16.dp),
                color = colors.surface,
                border = BorderStroke(1.5.dp, colors.brandOliveText),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth().testTag("curbside_pickup_option_card"),
              ) {
                Row(
                  modifier = Modifier.padding(14.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.Top,
                ) {
                  Column(
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                      Surface(shape = RoundedCornerShape(50), color = colors.brandOlive) {
                        Text(
                          text = "RECOMMENDED",
                          style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                          color = Color.White,
                          modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        )
                      }
                      Surface(shape = RoundedCornerShape(50), color = colors.brassSoft) {
                        Text(
                          text = "10% Off Pickup Order",
                          style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                          color = if (colors.isDark) colors.brass else Color(0xFF5D4202),
                          modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        )
                      }
                    }
                    Text(
                      text = "Switch to Curbside Pickup at Hearth #04",
                      style = MaterialTheme.typography.titleSmall.copy(fontSize = 16.sp),
                      color = colors.textPrimary,
                    )
                    Text(
                      text = "Elmwood Market, 3.2 mi away • Ready in 20 mins",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Verified,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(15.dp),
                      )
                      Text(
                        text = "Packed in vented thermal craft boxes",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = colors.sage,
                      )
                    }
                  }
                  Box(
                    modifier =
                      Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(colors.brandOliveSoft),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Storefront,
                      contentDescription = null,
                      tint = colors.brandOliveText,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                }
              }

              // Option B: Select Alternative Address
              Surface(
                onClick = onSelectAlternativeAddress,
                shape = RoundedCornerShape(16.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.borderSubtle),
                modifier = Modifier.fillMaxWidth().testTag("alternative_address_option_card"),
              ) {
                Row(
                  modifier = Modifier.padding(14.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.Top,
                ) {
                  Column(
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp),
                  ) {
                    Surface(shape = RoundedCornerShape(50), color = colors.surfaceContainer) {
                      Text(
                        text = "ELIGIBLE LOCATIONS",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = colors.textSecondary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                      )
                    }
                    Text(
                      text = "Select an Alternative Delivery Address",
                      style = MaterialTheme.typography.titleSmall.copy(fontSize = 16.sp),
                      color = colors.textPrimary,
                    )
                    Text(
                      text = "Choose from your saved addresses within range (e.g. Home, Work / Studio)",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                  Box(
                    modifier =
                      Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(colors.surfaceContainer),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.SwapHoriz,
                      contentDescription = null,
                      tint = colors.textPrimary,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                }
              }
            }
          }

          // 4. Retained Order Basket Card
          item {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.ShoppingBag,
                      contentDescription = null,
                      tint = colors.textSecondary,
                      modifier = Modifier.size(19.dp),
                    )
                    Text(
                      text = "Retained Order Basket",
                      style = MaterialTheme.typography.titleSmall.copy(fontSize = 16.sp),
                      color = colors.textPrimary,
                    )
                  }
                  Surface(shape = RoundedCornerShape(50), color = colors.surfaceContainer) {
                    Text(
                      text = "${uiState.pricing.itemCount.coerceAtLeast(3)} Items Reserved",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.textSecondary,
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                  }
                }

                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = colors.surfaceContainer.copy(alpha = 0.7f),
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth().padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                      modifier = Modifier.weight(1f),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.LocalPizza,
                        contentDescription = null,
                        tint = colors.terracotta,
                        modifier = Modifier.size(17.dp),
                      )
                      Text(
                        text =
                          uiState.cartItems.joinToString(", ") { "${it.name} (x${it.quantity})" }
                            .ifBlank { "Hot Honey Cupped Pepperoni, San Marzano Margherita" },
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                      )
                    }
                    Text(
                      text = "Held for $heldFormatted",
                      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                      color = colors.terracotta,
                      modifier = Modifier.padding(start = 8.dp),
                    )
                  }
                }

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text("Items Subtotal", style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
                  Text(
                    "$${"%.2f".format(subtotal)}",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = colors.textPrimary,
                  )
                }
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text("Artisanal Packaging", style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
                  Text(
                    "$${"%.2f".format(packaging)}",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = colors.textPrimary,
                  )
                }
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Text("Dedicated Courier", style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
                    Surface(shape = RoundedCornerShape(4.dp), color = colors.terracottaSoft) {
                      Text(
                        text = "OUT OF ZONE",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = colors.terracotta,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                      )
                    }
                  }
                  Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                      text = "$4.99",
                      style =
                        MaterialTheme.typography.bodySmall.copy(
                          textDecoration = TextDecoration.LineThrough
                        ),
                      color = colors.textSecondary,
                    )
                    Text(
                      text = "UNAVAILABLE",
                      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                      color = colors.terracotta,
                    )
                  }
                }
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text("Estimated Local Tax", style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
                  Text(
                    "$${"%.2f".format(tax)}",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = colors.textPrimary,
                  )
                }

                Row(
                  modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.Bottom,
                ) {
                  Column {
                    Text(
                      text = "Order Subtotal",
                      style = MaterialTheme.typography.titleSmall.copy(fontSize = 16.sp),
                      color = colors.textPrimary,
                    )
                    Text(
                      text = "Excludes unreachable transit",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                  Text(
                    text = "$${"%.2f".format(orderTotalExclDelivery)}",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = colors.textPrimary,
                  )
                }
              }
            }
          }

          // 5. Assurance Note
          item {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surfaceContainer.copy(alpha = 0.7f),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Box(
                  modifier = Modifier.size(34.dp).clip(CircleShape).background(colors.surface),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.WorkspacePremium,
                    contentDescription = null,
                    tint = colors.textSecondary,
                    modifier = Modifier.size(18.dp),
                  )
                }
                Text(
                  text =
                    "We bake small batches to order. Switching to curbside pickup holds your dough proofing slot and keeps dinner right on schedule.",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                )
              }
            }
          }
        }

        // Sticky Bottom Bar
        Surface(
          color = colors.surface.copy(alpha = 0.96f),
          shadowElevation = 10.dp,
          modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.navigationBarsPadding().padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Button(
              onClick = onSwitchToCurbsidePickup,
              shape = RoundedCornerShape(50),
              colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
              modifier =
                Modifier
                  .fillMaxWidth()
                  .height(50.dp)
                  .testTag("switch_curbside_button"),
            ) {
              Icon(
                imageVector = Icons.Filled.ShoppingBag,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(19.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "Switch to Curbside Pickup (Ready in 20 min)",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Spacer(modifier = Modifier.width(6.dp))
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(17.dp),
              )
            }

            TextButton(
              onClick = onSelectAlternativeAddress,
              modifier = Modifier.fillMaxWidth().testTag("change_delivery_address_button"),
            ) {
              Text(
                text = "Change Delivery Address",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = colors.textSecondary,
              )
            }
          }
        }
      }
    }
  }
}
