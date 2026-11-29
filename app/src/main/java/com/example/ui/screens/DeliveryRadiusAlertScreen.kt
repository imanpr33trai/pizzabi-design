package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AddLocationAlt
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.LocationOff
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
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
  val attemptedStreet = attempted?.fullDisplayLine ?: "742 Evergreen Terr, Springfield"
  val actualDistance = attempted?.distanceMiles?.takeIf { it > 8.0 } ?: 11.4
  val excessMiles = (actualDistance - 8.0).coerceAtLeast(0.1)
  val inZoneRatio = (8.0 / actualDistance).toFloat().coerceIn(0.25f, 0.85f)

  var heldSeconds by remember { mutableIntStateOf(720) } // 12m left
  LaunchedEffect(Unit) {
    while (heldSeconds > 0) {
      delay(1_000)
      heldSeconds -= 1
    }
  }
  val mins = (heldSeconds / 60).coerceAtLeast(1)

  val subtotal = if (uiState.pricing.subtotal > 0) uiState.pricing.subtotal else 45.50
  val pickupSavings = subtotal * 0.10
  val packaging = 1.50
  val tax = if (uiState.pricing.tax > 0) uiState.pricing.tax else 4.64
  val orderTotalExclDelivery = subtotal + packaging + tax

  val eligibleAddresses =
    remember(uiState.savedAddresses) {
      uiState.savedAddresses.filter { it.isWithinDeliveryRadius }.take(2)
    }

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.fillMaxSize().widthIn(max = 640.dp)) {
      PizzabiStackTopBar(
        title = if (colors.isDark) "Checkout Hearth" else "Delivery Radius Alert",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )

      Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 148.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          // 1. 850°F Thermal Integrity Status Aura Card
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = if (colors.isDark) colors.surfaceLow else colors.brassSoft,
              border =
                BorderStroke(
                  1.dp,
                  if (colors.isDark) colors.borderSubtle.copy(alpha = 0.55f) else colors.borderSubtle,
                ),
              shadowElevation = if (colors.isDark) 4.dp else 1.dp,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Box(modifier = Modifier.fillMaxWidth()) {
                if (colors.isDark) {
                  Box(
                    modifier =
                      Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 24.dp, y = (-24).dp)
                        .size(160.dp)
                        .background(
                          Brush.radialGradient(
                            colors = listOf(colors.brass.copy(alpha = 0.14f), Color.Transparent)
                          )
                        )
                  )
                  Box(
                    modifier =
                      Modifier
                        .align(Alignment.BottomStart)
                        .offset(x = (-32).dp, y = 32.dp)
                        .size(140.dp)
                        .background(
                          Brush.radialGradient(
                            colors =
                              listOf(colors.terracottaAccent.copy(alpha = 0.12f), Color.Transparent)
                          )
                        )
                  )
                }

                Column(
                  modifier = Modifier.padding(16.dp),
                  verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                  ) {
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = colors.surfaceContainer,
                    ) {
                      Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                      ) {
                        Icon(
                          imageVector = Icons.Filled.LocalFireDepartment,
                          contentDescription = null,
                          tint = if (colors.isDark) colors.brass else colors.terracotta,
                          modifier = Modifier.size(16.dp),
                        )
                        Text(
                          text = if (colors.isDark) "QUALITY INTEGRITY PROTOCOL" else "QUALITY PROMISE",
                          style = MaterialTheme.typography.labelSmall,
                          color = if (colors.isDark) colors.brass else colors.textSecondary,
                        )
                      }
                    }

                    Box(
                      modifier =
                        Modifier
                          .size(32.dp)
                          .clip(CircleShape)
                          .background(colors.surfaceContainer),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Thermostat,
                        contentDescription = null,
                        tint = if (colors.isDark) colors.brass else colors.terracotta,
                        modifier = Modifier.size(18.dp),
                      )
                    }
                  }

                  Text(
                    text = "850°F Thermal Integrity Limit",
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
                    color = colors.textPrimary,
                  )
                  Text(
                    text = "Destination is outside our 8.0-mile Artisanal Delivery Radius",
                    style = MaterialTheme.typography.titleSmall.copy(fontSize = 14.sp, fontWeight = FontWeight.SemiBold),
                    color = if (colors.isDark) colors.brass else colors.terracotta,
                  )
                  Text(
                    text =
                      "To guarantee that your blistered sourdough crust arrives crisp, fragrant, and hot straight from our oak-fired hearth, we strictly deliver within 8 miles of our Elmwood Market oven. Your selected destination is ${"%.1f".format(actualDistance)} miles away.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textSecondary,
                  )

                  // Radius Variance & Distance Bar
                  Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth(),
                  ) {
                    Column(
                      modifier = Modifier.fillMaxWidth().padding(12.dp),
                      verticalArrangement = Arrangement.spacedBy(8.dp),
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
                            imageVector = Icons.Filled.Radar,
                            contentDescription = null,
                            tint = colors.sage,
                            modifier = Modifier.size(16.dp),
                          )
                          Text(
                            text = "Hearth Perimeter: Max 8.0 mi",
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.sage,
                          )
                        }
                        Text(
                          text = "Actual: ${"%.1f".format(actualDistance)} mi (+${"%.1f".format(excessMiles)} mi)",
                          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                          color = if (colors.isDark) colors.brass else colors.terracotta,
                        )
                      }

                      // Visual Distance Bar
                      Row(
                        modifier =
                          Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                            .background(colors.surfaceElevated),
                      ) {
                        Box(
                          modifier =
                            Modifier
                              .weight(inZoneRatio)
                              .fillMaxHeight()
                              .background(colors.sage)
                        )
                        Box(
                          modifier =
                            Modifier
                              .weight((1f - inZoneRatio).coerceAtLeast(0.15f))
                              .fillMaxHeight()
                              .background(if (colors.isDark) colors.brass else colors.terracotta)
                        )
                      }

                      Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                      ) {
                        Text(
                          text = "Oven Hearth (0 mi)",
                          style = MaterialTheme.typography.labelSmall,
                          color = colors.textSecondary,
                        )
                        Text(
                          text = "8.0 mi Boundary",
                          style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                          color = colors.sage,
                        )
                        Text(
                          text = "${"%.1f".format(actualDistance)} mi",
                          style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                          color = if (colors.isDark) colors.brass else colors.terracotta,
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          // 2. Attempted Delivery Destination Card
          item {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = if (colors.isDark) colors.surfaceLow else colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.7f)),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                  modifier = Modifier.weight(1f),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(colors.surface),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.LocationOff,
                      contentDescription = null,
                      tint = colors.textSecondary,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = "ATTEMPTED DELIVERY DESTINATION",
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
                      text = "${"%.1f".format(excessMiles)} miles beyond thermal cutoff",
                      style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                      color = if (colors.isDark) colors.brass else colors.terracotta,
                    )
                  }
                }
                IconButton(onClick = onEditAttemptedAddress) {
                  Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = "Edit attempted address",
                    tint = if (colors.isDark) colors.sage else colors.textPrimary,
                    modifier = Modifier.size(19.dp),
                  )
                }
              }
            }
          }

          // 3. Available Solutions Section
          item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Explore,
                    contentDescription = null,
                    tint = colors.brass,
                    modifier = Modifier.size(18.dp),
                  )
                  Text(
                    text = "Available Solutions",
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp),
                    color = colors.textPrimary,
                  )
                }
                Text(
                  text = "Keep your fresh order",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                )
              }

              // Option 1: Curbside Pickup at Hearth #04 (Recommended)
              Surface(
                onClick = onSwitchToCurbsidePickup,
                shape = RoundedCornerShape(18.dp),
                color = if (colors.isDark) colors.surfaceContainer else colors.surface,
                border =
                  BorderStroke(
                    width = 1.5.dp,
                    color = if (colors.isDark) colors.brass.copy(alpha = 0.35f) else colors.brandOliveText,
                  ),
                shadowElevation = 3.dp,
                modifier = Modifier.fillMaxWidth().testTag("curbside_pickup_option_card"),
              ) {
                Column(
                  modifier = Modifier.padding(16.dp),
                  verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = colors.brassContainer,
                    ) {
                      Text(
                        text = "RECOMMENDED • 10% OFF APPLIED",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold),
                        color = colors.onBrassContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                      )
                    }
                    Text(
                      text = "-$${"%.2f".format(pickupSavings)}",
                      style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                      color = if (colors.isDark) colors.brass else colors.sage,
                    )
                  }

                  Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(40.dp)
                          .clip(CircleShape)
                          .background(colors.terracotta),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.ShoppingBag,
                        contentDescription = null,
                        tint = colors.onTerracotta,
                        modifier = Modifier.size(20.dp),
                      )
                    }
                    Column(
                      modifier = Modifier.weight(1f),
                      verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Text(
                        text = "Curbside Pickup at Hearth #04",
                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp, fontWeight = FontWeight.Bold),
                        color = colors.textPrimary,
                      )
                      Text(
                        text = "Elmwood Market • 3.2 mi away",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                      )
                      Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(top = 2.dp),
                      ) {
                        Row(
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                          Icon(
                            imageVector = Icons.Filled.Schedule,
                            contentDescription = null,
                            tint = colors.sage,
                            modifier = Modifier.size(14.dp),
                          )
                          Text(
                            text = "Ready in 20 mins",
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.sage,
                          )
                        }
                        Text("•", color = colors.textSecondary)
                        Row(
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                          Icon(
                            imageVector = Icons.Filled.Inventory2,
                            contentDescription = null,
                            tint = colors.sage,
                            modifier = Modifier.size(14.dp),
                          )
                          Text(
                            text = "Vented craft box",
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.sage,
                          )
                        }
                      }
                    }
                  }

                  Button(
                    onClick = onSwitchToCurbsidePickup,
                    shape = RoundedCornerShape(50),
                    colors =
                      ButtonDefaults.buttonColors(
                        containerColor = colors.terracotta,
                        contentColor = colors.onTerracotta,
                      ),
                    modifier = Modifier.fillMaxWidth().height(46.dp),
                  ) {
                    Text(
                      text = "Switch to Curbside Pickup",
                      style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                      imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                      contentDescription = null,
                      modifier = Modifier.size(17.dp),
                    )
                  }
                }
              }

              // Option 2: Eligible Delivery Locations
              Surface(
                onClick = onSelectAlternativeAddress,
                shape = RoundedCornerShape(18.dp),
                color = if (colors.isDark) colors.surfaceLow else colors.surface,
                border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.7f)),
                modifier = Modifier.fillMaxWidth().testTag("alternative_address_option_card"),
              ) {
                Column(
                  modifier = Modifier.padding(16.dp),
                  verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Text(
                      text = "ELIGIBLE DELIVERY LOCATIONS",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.sage,
                    )
                    Text(
                      text = "${eligibleAddresses.size} saved within 8.0 mi",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.textSecondary,
                    )
                  }

                  eligibleAddresses.forEachIndexed { idx, addr ->
                    Surface(
                      onClick = onSelectAlternativeAddress,
                      shape = RoundedCornerShape(12.dp),
                      color = if (colors.isDark) colors.surface else colors.surfaceContainer.copy(alpha = 0.6f),
                      modifier = Modifier.fillMaxWidth(),
                    ) {
                      Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                      ) {
                        Row(
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(10.dp),
                          modifier = Modifier.weight(1f),
                        ) {
                          Box(
                            modifier =
                              Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(colors.surfaceElevated),
                            contentAlignment = Alignment.Center,
                          ) {
                            Icon(
                              imageVector =
                                if (idx == 0) Icons.Filled.Apartment else Icons.Filled.HomeWork,
                              contentDescription = null,
                              tint = colors.textSecondary,
                              modifier = Modifier.size(17.dp),
                            )
                          }
                          Column(modifier = Modifier.weight(1f)) {
                            Text(
                              text = addr.label,
                              style = MaterialTheme.typography.labelLarge,
                              color = colors.textPrimary,
                            )
                            Text(
                              text = "${addr.street} • ${"%.1f".format(addr.distanceMiles)} mi from oven",
                              style = MaterialTheme.typography.bodySmall,
                              color = colors.textSecondary,
                              maxLines = 1,
                              overflow = TextOverflow.Ellipsis,
                            )
                          }
                        }
                        Text(
                          text = "Deliver Here",
                          style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                          color = colors.sage,
                          modifier = Modifier.padding(start = 8.dp),
                        )
                      }
                    }
                  }

                  Surface(
                    onClick = onEditAttemptedAddress,
                    shape = RoundedCornerShape(50),
                    color = if (colors.isDark) colors.surface else colors.surfaceContainer,
                    modifier = Modifier.fillMaxWidth().height(42.dp),
                  ) {
                    Row(
                      modifier = Modifier.fillMaxSize(),
                      horizontalArrangement = Arrangement.Center,
                      verticalAlignment = Alignment.CenterVertically,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.AddLocationAlt,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(17.dp),
                      )
                      Spacer(modifier = Modifier.width(6.dp))
                      Text(
                        text = "Add a New Eligible Address",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = colors.sage,
                      )
                    }
                  }
                }
              }
            }
          }

          // 4. Retained Basket Snapshot ("Your Oven Queue")
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = if (colors.isDark) colors.surfaceLow else colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.7f)),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(16.dp),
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
                      imageVector = Icons.Filled.LocalMall,
                      contentDescription = null,
                      tint = colors.brass,
                      modifier = Modifier.size(18.dp),
                    )
                    Text(
                      text = if (colors.isDark) "Your Oven Queue" else "Retained Order Basket",
                      style = MaterialTheme.typography.titleSmall.copy(fontSize = 16.sp),
                      color = colors.textPrimary,
                    )
                  }
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.surfaceElevated,
                  ) {
                    Text(
                      text = "${uiState.pricing.itemCount.coerceAtLeast(3)} Items Held (${mins}m left)",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.sage,
                      modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                    )
                  }
                }

                val queueItems =
                  uiState.cartItems.ifEmpty {
                    emptyList()
                  }
                if (queueItems.isNotEmpty()) {
                  Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    queueItems.forEach { item ->
                      Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                      ) {
                        Text(
                          text = "${item.quantity}× ${item.name}",
                          style = MaterialTheme.typography.bodySmall,
                          color = colors.textSecondary,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis,
                          modifier = Modifier.weight(1f).padding(end = 8.dp),
                        )
                        Text(
                          text = "$${"%.2f".format(item.unitPrice * item.quantity)}",
                          style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                          color = colors.textPrimary,
                        )
                      }
                    }
                  }
                } else {
                  Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    RadiusQueueLineRow("1× Diavola Nduja & Smoked Fior di Latte", "$22.00")
                    RadiusQueueLineRow("1× Wild Chanterelle & Thyme White Pie", "$20.50")
                    RadiusQueueLineRow("1× Blistered Rosemary Focaccia Strips", "$3.00")
                  }
                }

                HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.7f))

                RadiusSummaryRow("Cart Items Subtotal", "$${"%.2f".format(subtotal)}")
                RadiusSummaryRow("Artisanal Thermal Packaging", "$${"%.2f".format(packaging)}")
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Text(
                    text = "Dedicated Hearth Courier",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                  Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = if (colors.isDark) colors.surfaceElevated else colors.terracottaSoft,
                  ) {
                    Text(
                      text = "OUT OF ZONE",
                      style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold),
                      color = if (colors.isDark) colors.brass else colors.terracotta,
                      modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                    )
                  }
                }
                RadiusSummaryRow("Estimated State & Local Tax", "$${"%.2f".format(tax)}")

                Row(
                  modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.Bottom,
                ) {
                  Text(
                    text = "Order Total",
                    style = MaterialTheme.typography.titleSmall.copy(fontSize = 17.sp),
                    color = colors.textPrimary,
                  )
                  Text(
                    text = "$${"%.2f".format(orderTotalExclDelivery)}",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = if (colors.isDark) colors.brass else colors.textPrimary,
                  )
                }
              }
            }
          }
        }

        // Sticky Bottom Actions
        Surface(
          color = colors.background.copy(alpha = 0.96f),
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
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = colors.terracotta,
                  contentColor = colors.onTerracotta,
                ),
              modifier =
                Modifier
                  .fillMaxWidth()
                  .height(50.dp)
                  .testTag("switch_curbside_button"),
            ) {
              Text(
                text = "Switch to Curbside Pickup (Ready in 20 min)",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = colors.onTerracotta,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Spacer(modifier = Modifier.width(6.dp))
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = colors.onTerracotta,
                modifier = Modifier.size(18.dp),
              )
            }

            TextButton(
              onClick = onSelectAlternativeAddress,
              modifier = Modifier.fillMaxWidth().testTag("change_delivery_address_button"),
            ) {
              Icon(
                imageVector = Icons.Filled.SwapHoriz,
                contentDescription = null,
                tint = if (colors.isDark) colors.sage else colors.textSecondary,
                modifier = Modifier.size(17.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Change Delivery Address",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = if (colors.isDark) colors.sage else colors.textSecondary,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun RadiusQueueLineRow(name: String, price: String) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(
      text = name,
      style = MaterialTheme.typography.bodySmall,
      color = colors.textSecondary,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(1f).padding(end = 8.dp),
    )
    Text(
      text = price,
      style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
      color = colors.textPrimary,
    )
  }
}

@Composable
private fun RadiusSummaryRow(label: String, value: String) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(label, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
    Text(
      text = value,
      style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
      color = colors.textPrimary,
    )
  }
}
