package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AddLocationAlt
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DoorFront
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FrontHand
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.OutdoorGrill
import androidx.compose.material.icons.filled.RingVolume
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WorkspacePremium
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.model.AddressTag
import com.example.model.DeliveryAddress
import com.example.model.DropOffPreference
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun DeliveryDetailsScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onAddNewAddress: () -> Unit,
  onEditAddress: (DeliveryAddress) -> Unit,
  onDeleteAddress: (String) -> Unit,
  onSelectAddress: (DeliveryAddress) -> Unit,
  onSelectDropOffPreference: (DropOffPreference) -> Unit,
  onConfirmDeliverToAddress: () -> Unit,
  onOpenRadiusCheckPreview: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val selectedAddress = uiState.selectedAddress
  val selectedDropOff = uiState.checkout.dropOffPreference

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.fillMaxSize().widthIn(max = 640.dp)) {
      PizzabiStackTopBar(
        title = if (colors.isDark) "Checkout Hearth" else "Delivery Details",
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
          // 1. Status & Hearth Origin Tracker Card
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = if (colors.isDark) colors.surfaceContainer else colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.7f)),
              shadowElevation = if (colors.isDark) 6.dp else 2.dp,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column {
                Box(modifier = Modifier.fillMaxWidth().height(172.dp)) {
                  PizzabiNetworkImage(
                    imageUrl =
                      if (colors.isDark) PizzabiCatalog.DARK_DELIVERY_DETAILS_MAP_URL
                      else PizzabiCatalog.DELIVERY_MAP_URL,
                    fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
                    contentDescription = "Elmwood Market Hearth Map",
                    modifier = Modifier.fillMaxSize(),
                  )
                  Box(
                    modifier =
                      Modifier
                        .fillMaxSize()
                        .background(
                          Brush.verticalGradient(
                            colors =
                              listOf(
                                Color.Transparent,
                                (if (colors.isDark) colors.surfaceContainer else colors.surface).copy(alpha = 0.55f),
                                if (colors.isDark) colors.surfaceContainer else colors.surface,
                              )
                          )
                        )
                  )

                  // Glowing Artisanal Hearth Pin
                  Column(
                    modifier = Modifier.align(Alignment.Center).offset(y = (-8).dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(56.dp)
                          .clip(CircleShape)
                          .background(colors.terracotta.copy(alpha = 0.25f)),
                      contentAlignment = Alignment.Center,
                    ) {
                      Surface(
                        shape = CircleShape,
                        color = if (colors.isDark) colors.surfaceElevated else colors.surface,
                        border = BorderStroke(1.dp, colors.terracottaAccent.copy(alpha = 0.45f)),
                        shadowElevation = 4.dp,
                        modifier = Modifier.size(40.dp),
                      ) {
                        Box(contentAlignment = Alignment.Center) {
                          Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = null,
                            tint = colors.terracottaAccent,
                            modifier = Modifier.size(20.dp),
                          )
                        }
                      }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                      shape = RoundedCornerShape(50),
                      color =
                        if (colors.isDark) colors.surfaceLowest.copy(alpha = 0.90f)
                        else colors.surface.copy(alpha = 0.94f),
                      shadowElevation = 2.dp,
                    ) {
                      Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                      ) {
                        Box(
                          modifier =
                            Modifier
                              .size(6.dp)
                              .clip(CircleShape)
                              .background(colors.sage)
                        )
                        Text(
                          text = "HEARTH EN ROUTE",
                          style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                          color = colors.sage,
                        )
                      }
                    }
                  }
                }

                // Dispatch & Hearth Telemetry
                Column(
                  modifier = Modifier.offset(y = (-6).dp).padding(horizontal = 16.dp).padding(bottom = 12.dp),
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
                      modifier = Modifier.weight(1f),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.OutdoorGrill,
                        contentDescription = null,
                        tint = colors.brass,
                        modifier = Modifier.size(18.dp),
                      )
                      Text(
                        text = "Oven #04: Elmwood Market",
                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, fontWeight = FontWeight.Bold),
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                      )
                    }
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = colors.sageSoft.copy(alpha = 0.6f),
                    ) {
                      Text(
                        text = "${"%.1f".format(selectedAddress.distanceMiles)} mi away",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = colors.sage,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                      )
                    }
                  }

                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.sageSoft.copy(alpha = 0.55f),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                      Box(
                        modifier = Modifier.size(6.dp).clip(CircleShape).background(colors.sage)
                      )
                      Text(
                        text = "EXPRESS DISPATCH READY",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.sage,
                      )
                    }
                  }

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    HearthStatBox(
                      icon = Icons.Filled.Timer,
                      iconBg = if (colors.isDark) colors.surfaceLow else colors.brandOlive,
                      iconTint = if (colors.isDark) colors.brass else Color.White,
                      label = "EST. ARRIVAL",
                      value = "22–30 mins",
                      valueColor = colors.textPrimary,
                      modifier = Modifier.weight(1f),
                    )
                    HearthStatBox(
                      icon = Icons.Filled.Thermostat,
                      iconBg = if (colors.isDark) colors.surfaceLow else colors.terracotta,
                      iconTint = if (colors.isDark) colors.terracottaAccent else Color.White,
                      label = "THERMAL CHAMBER",
                      value = "850°F Deck",
                      valueColor = if (colors.isDark) colors.terracottaAccent else colors.textPrimary,
                      modifier = Modifier.weight(1f),
                    )
                  }
                }
              }
            }
          }

          // 2. Add New Address Card Button
          item {
            Surface(
              onClick = onAddNewAddress,
              shape = RoundedCornerShape(16.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.7f)),
              shadowElevation = 1.dp,
              modifier = Modifier.fillMaxWidth().testTag("add_new_address_button"),
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                  modifier = Modifier.weight(1f),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(if (colors.isDark) colors.surfaceContainer else colors.brandOlive),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.AddLocationAlt,
                      contentDescription = null,
                      tint = if (colors.isDark) colors.sage else Color.White,
                      modifier = Modifier.size(22.dp),
                    )
                  }
                  Column {
                    Text(
                      text = "Add New Delivery Address",
                      style = MaterialTheme.typography.titleSmall.copy(fontSize = 16.sp),
                      color = colors.textPrimary,
                    )
                    Text(
                      text = "Pin exact drop coordinates or floor details",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                }
                Box(
                  modifier =
                    Modifier
                      .size(32.dp)
                      .clip(CircleShape)
                      .background(colors.surfaceLow),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = colors.textSecondary,
                    modifier = Modifier.size(18.dp),
                  )
                }
              }
            }
          }

          // 3. Destination Vault / Saved Locations Header
          item {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = if (colors.isDark) "DESTINATION VAULT" else "Saved Locations",
                style =
                  if (colors.isDark) MaterialTheme.typography.labelLarge.copy(letterSpacing = 0.8.sp)
                  else MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp),
                color = colors.textPrimary,
              )
              Text(
                text = "${uiState.savedAddresses.size} Saved Points",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
              )
            }
          }

          // Saved Locations List
          items(uiState.savedAddresses, key = { it.id }) { addr ->
            val isSelected = addr.id == selectedAddress.id
            SavedLocationCard(
              address = addr,
              isSelected = isSelected,
              onSelect = { onSelectAddress(addr) },
              onEdit = { onEditAddress(addr) },
              onDelete = { onDeleteAddress(addr.id) },
            )
          }

          // 4. Handoff Ritual / Drop-off Preferences Selector
          item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = if (colors.isDark) "HANDOFF RITUAL" else "Drop-off Preference",
                  style =
                    if (colors.isDark) MaterialTheme.typography.labelLarge.copy(letterSpacing = 0.8.sp)
                    else MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp),
                  color = colors.textPrimary,
                )
                Text(
                  text = "Contactless Safe",
                  style = MaterialTheme.typography.labelSmall,
                  color = colors.sage,
                )
              }
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                DropOffPreferenceCard(
                  preference = DropOffPreference.LEAVE_AT_DOOR,
                  icon = Icons.Filled.DoorFront,
                  subtitle = "Standard",
                  selected = selectedDropOff == DropOffPreference.LEAVE_AT_DOOR,
                  onClick = { onSelectDropOffPreference(DropOffPreference.LEAVE_AT_DOOR) },
                  modifier = Modifier.weight(1f),
                )
                DropOffPreferenceCard(
                  preference = DropOffPreference.HAND_IT_TO_ME,
                  icon = Icons.Filled.FrontHand,
                  subtitle = "Warm Handoff",
                  selected = selectedDropOff == DropOffPreference.HAND_IT_TO_ME,
                  onClick = { onSelectDropOffPreference(DropOffPreference.HAND_IT_TO_ME) },
                  modifier = Modifier.weight(1f),
                )
                DropOffPreferenceCard(
                  preference = DropOffPreference.CALL_ON_ARRIVAL,
                  icon = Icons.Filled.RingVolume,
                  subtitle = "Direct Buzz",
                  selected = selectedDropOff == DropOffPreference.CALL_ON_ARRIVAL,
                  onClick = { onSelectDropOffPreference(DropOffPreference.CALL_ON_ARRIVAL) },
                  modifier = Modifier.weight(1f),
                )
              }
            }
          }

          // 5. Pizzabi Stone-Deck Vault Seal + Radius Policy Trigger
          item {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surfaceLow,
              border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.6f)),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (colors.isDark) colors.surfaceElevated else colors.brandOlive),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.WorkspacePremium,
                      contentDescription = null,
                      tint = if (colors.isDark) colors.brass else Color.White,
                      modifier = Modifier.size(25.dp),
                    )
                  }
                  Column(modifier = Modifier.weight(1f)) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                      Text(
                        text = if (colors.isDark) "Pizzabi Stone-Deck Vault" else "Pizzabi Thermal Vault",
                        style = MaterialTheme.typography.titleSmall.copy(fontSize = 16.sp),
                        color = if (colors.isDark) colors.brass else colors.textPrimary,
                      )
                      Icon(
                        imageVector = Icons.Filled.Verified,
                        contentDescription = null,
                        tint = if (colors.isDark) colors.brass else colors.terracotta,
                        modifier = Modifier.size(16.dp),
                      )
                    }
                    Text(
                      text =
                        "Dispatched in our patent vulcanized ceramic vessel. Micro-vented crust preservation guaranteed above 145°F upon arrival.",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                }
                HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.6f))
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Text(
                    text = "Strict 8.0-mile artisanal delivery perimeter",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.textSecondary,
                  )
                  TextButton(
                    onClick = onOpenRadiusCheckPreview,
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                    modifier = Modifier.testTag("preview_radius_alert_button"),
                  ) {
                    Text(
                      text = "Check 11.4 mi Alert",
                      style = MaterialTheme.typography.labelLarge,
                      color = colors.terracottaAccent,
                    )
                  }
                }
              }
            }
          }
        }

        // 6. Sticky Bottom Destination Checkout Bar
        Surface(
          color =
            if (colors.isDark) colors.surfaceContainer.copy(alpha = 0.96f)
            else colors.surface.copy(alpha = 0.96f),
          shadowElevation = 12.dp,
          modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.navigationBarsPadding().padding(horizontal = 16.dp, vertical = 12.dp),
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
                modifier = Modifier.weight(1f),
              ) {
                Icon(
                  imageVector = Icons.Filled.Navigation,
                  contentDescription = null,
                  tint =
                    if (selectedAddress.isWithinDeliveryRadius) colors.terracottaAccent
                    else colors.errorText,
                  modifier = Modifier.size(17.dp),
                )
                Text(
                  text = selectedAddress.street,
                  style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                  color = colors.textPrimary,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
              }
              Text(
                text = "~25 mins",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = colors.sage,
                modifier = Modifier.padding(start = 8.dp),
              )
            }

            Button(
              onClick = onConfirmDeliverToAddress,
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
                  .testTag("deliver_to_this_address_button"),
            ) {
              Text(
                text = "Deliver to This Address",
                style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp, fontWeight = FontWeight.Bold),
                color = colors.onTerracotta,
              )
              Spacer(modifier = Modifier.width(8.dp))
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = colors.onTerracotta,
                modifier = Modifier.size(18.dp),
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun HearthStatBox(
  icon: ImageVector,
  iconBg: Color,
  iconTint: Color,
  label: String,
  value: String,
  valueColor: Color,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = if (colors.isDark) colors.surface else colors.surfaceContainer.copy(alpha = 0.75f),
    modifier = modifier,
  ) {
    Row(
      modifier = Modifier.padding(10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Box(
        modifier = Modifier.size(36.dp).clip(CircleShape).background(iconBg),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = iconTint,
          modifier = Modifier.size(18.dp),
        )
      }
      Column {
        Text(
          text = label,
          style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
          color = colors.textSecondary,
        )
        Text(
          text = value,
          style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
          color = valueColor,
          maxLines = 1,
        )
      }
    }
  }
}

@Composable
private fun SavedLocationCard(
  address: DeliveryAddress,
  isSelected: Boolean,
  onSelect: () -> Unit,
  onEdit: () -> Unit,
  onDelete: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val cardBg =
    if (isSelected) {
      if (colors.isDark) colors.surfaceContainer else colors.surface
    } else {
      colors.surface
    }

  Surface(
    shape = RoundedCornerShape(16.dp),
    color = cardBg,
    border =
      BorderStroke(
        width = if (isSelected) 1.5.dp else 1.dp,
        color =
          if (isSelected) {
            if (colors.isDark) colors.terracottaAccent.copy(alpha = 0.45f) else colors.brandOliveText
          } else {
            colors.borderSubtle.copy(alpha = 0.7f)
          },
      ),
    shadowElevation = if (isSelected) 3.dp else 1.dp,
    modifier =
      Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(16.dp))
        .clickable(onClick = onSelect)
        .testTag("saved_address_${address.id}"),
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector =
              when (address.tag) {
                AddressTag.WORK -> Icons.Filled.Apartment
                else -> Icons.Filled.Home
              },
            contentDescription = null,
            tint = if (isSelected) colors.terracottaAccent else colors.textSecondary,
            modifier = Modifier.size(20.dp),
          )
          Text(
            text = address.label,
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = colors.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          if (address.isDefault) {
            Surface(
              shape = RoundedCornerShape(50),
              color =
                if (colors.isDark) colors.terracottaAccent.copy(alpha = 0.20f)
                else colors.brandOlive,
            ) {
              Text(
                text = "DEFAULT",
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold),
                color = if (colors.isDark) colors.terracottaAccent else Color.White,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
              )
            }
          }
          if (!address.isWithinDeliveryRadius) {
            Surface(
              shape = RoundedCornerShape(50),
              color = colors.terracottaSoft,
            ) {
              Text(
                text = "${"%.1f".format(address.distanceMiles)} mi • Out of Zone",
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                color = colors.terracottaAccent,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
              )
            }
          }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(onClick = onEdit, modifier = Modifier.size(32.dp)) {
            Icon(
              imageVector = Icons.Filled.Edit,
              contentDescription = "Edit ${address.label}",
              tint = colors.textSecondary,
              modifier = Modifier.size(16.dp),
            )
          }
          IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
            Icon(
              imageVector = Icons.Filled.DeleteOutline,
              contentDescription = "Remove ${address.label}",
              tint = colors.textSecondary,
              modifier = Modifier.size(16.dp),
            )
          }
          Box(
            modifier =
              Modifier
                .padding(start = 4.dp)
                .size(24.dp)
                .clip(CircleShape)
                .background(
                  if (isSelected) {
                    if (colors.isDark) colors.terracottaAccent else colors.brandOlive
                  } else colors.surfaceLow
                ),
            contentAlignment = Alignment.Center,
          ) {
            if (isSelected) {
              Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = "Selected",
                tint = if (colors.isDark) colors.onTerracotta else Color.White,
                modifier = Modifier.size(15.dp),
              )
            }
          }
        }
      }

      Column(modifier = Modifier.padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
          text = "${address.recipientName} • ${address.phone}",
          style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
          color = colors.textPrimary,
        )
        Text(
          text = "${address.street}, ${address.cityState} ${address.postalCode}",
          style = MaterialTheme.typography.bodySmall,
          color = colors.textSecondary,
        )

        if (address.instructions.isNotBlank()) {
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = if (colors.isDark) colors.surface else colors.surfaceContainer.copy(alpha = 0.75f),
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
          ) {
            Row(
              modifier = Modifier.padding(10.dp),
              verticalAlignment = Alignment.Top,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.LockOpen,
                contentDescription = null,
                tint = if (colors.isDark) colors.brass else colors.terracotta,
                modifier = Modifier.size(17.dp).padding(top = 1.dp),
              )
              val codeMatch = Regex("#\\d+").find(address.instructions)
              val dropAnnotated =
                buildAnnotatedString {
                  withStyle(
                    SpanStyle(
                      fontWeight = FontWeight.Bold,
                      color = if (colors.isDark) colors.brass else colors.textPrimary,
                    )
                  ) {
                    append("Drop Protocol: ")
                  }
                  if (codeMatch != null) {
                    append(address.instructions.substring(0, codeMatch.range.first))
                    withStyle(
                      SpanStyle(
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        color = if (colors.isDark) colors.brass else colors.terracotta,
                      )
                    ) {
                      append(codeMatch.value)
                    }
                    append(address.instructions.substring(codeMatch.range.last + 1))
                  } else {
                    append(address.instructions)
                  }
                }
              Text(
                text = dropAnnotated,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textPrimary,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun DropOffPreferenceCard(
  preference: DropOffPreference,
  icon: ImageVector,
  subtitle: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(16.dp),
    color = if (selected && colors.isDark) colors.surfaceContainer else colors.surface,
    border =
      BorderStroke(
        width = if (selected) 1.5.dp else 1.dp,
        color =
          if (selected) {
            if (colors.isDark) colors.sage.copy(alpha = 0.5f) else colors.brandOliveText
          } else colors.borderSubtle.copy(alpha = 0.7f),
      ),
    shadowElevation = if (selected) 2.dp else 0.dp,
    modifier = modifier.height(116.dp).testTag("dropoff_${preference.name.lowercase()}"),
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(10.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
    ) {
      Box(
        modifier =
          Modifier
            .size(38.dp)
            .clip(CircleShape)
            .background(if (selected) colors.sageSoft else colors.surfaceLow),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = preference.label,
          tint =
            if (selected) {
              if (colors.isDark) colors.sage else colors.brandOliveText
            } else colors.textSecondary,
          modifier = Modifier.size(20.dp),
        )
      }
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = preference.label,
        style =
          MaterialTheme.typography.labelLarge.copy(
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
          ),
        color = colors.textPrimary,
        textAlign = TextAlign.Center,
        maxLines = 2,
      )
      Spacer(modifier = Modifier.height(2.dp))
      Text(
        text = if (selected) "Selected" else subtitle,
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
        color = if (selected) colors.sage else colors.textSecondary,
        maxLines = 1,
      )
    }
  }
}
