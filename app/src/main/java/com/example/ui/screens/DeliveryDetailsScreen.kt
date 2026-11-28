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
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.LockClock
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.filled.Notes
import androidx.compose.material.icons.filled.PhoneInTalk
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Verified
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
        title = "Delivery Details",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )

      Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 128.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          // 1. Artisanal Map & Hearth Availability Card
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              shadowElevation = 2.dp,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column {
                Box(modifier = Modifier.fillMaxWidth().height(144.dp)) {
                  PizzabiNetworkImage(
                    imageUrl = PizzabiCatalog.DELIVERY_MAP_URL,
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
                                colors.surface.copy(alpha = 0.45f),
                                colors.surface,
                              )
                          )
                        )
                  )

                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.surface.copy(alpha = 0.94f),
                    shadowElevation = 2.dp,
                    modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                      Box(
                        modifier =
                          Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(colors.sage)
                      )
                      Text(
                        text = "HEARTH STREAM LIVE",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.textPrimary,
                      )
                    }
                  }

                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.surfaceContainer.copy(alpha = 0.94f),
                    modifier = Modifier.align(Alignment.TopEnd).padding(12.dp),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.LocalShipping,
                        contentDescription = null,
                        tint = colors.brandOliveText,
                        modifier = Modifier.size(15.dp),
                      )
                      Text(
                        text = "${"%.1f".format(selectedAddress.distanceMiles)} mi",
                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
                        color = colors.textPrimary,
                      )
                    }
                  }
                }

                Column(
                  modifier = Modifier.offset(y = (-8).dp).padding(horizontal = 16.dp).padding(bottom = 12.dp),
                  verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.surfaceContainer,
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(14.dp),
                      )
                      Text(
                        text = "Available for Express Dispatch",
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.sage,
                      )
                    }
                  }

                  Text(
                    text = "Oven #04: Elmwood Market Hearth",
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp),
                    color = colors.textPrimary,
                  )

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    HearthStatBox(
                      icon = Icons.Filled.Schedule,
                      iconBg = colors.brandOlive,
                      iconTint = Color.White,
                      label = "EST. WINDOW",
                      value = "22–30 mins",
                      modifier = Modifier.weight(1f),
                    )
                    HearthStatBox(
                      icon = Icons.Filled.LocalFireDepartment,
                      iconBg = colors.terracotta,
                      iconTint = Color.White,
                      label = "THERMAL LOCK",
                      value = "850°F Integrity",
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
              border = BorderStroke(1.dp, colors.borderSubtle),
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
                        .background(colors.brandOlive),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.AddLocationAlt,
                      contentDescription = null,
                      tint = Color.White,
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
                      text = "Pin precise drop-off coordinates or floor details",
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
                      .background(colors.surfaceContainer),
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

          // 3. Saved Locations Header
          item {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "Saved Locations",
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp),
                color = colors.textPrimary,
              )
              Text(
                text = "${uiState.savedAddresses.size} destinations",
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

          // 4. Drop-off Preferences Selector
          item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              Text(
                text = "Drop-off Preference",
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp),
                color = colors.textPrimary,
                modifier = Modifier.padding(horizontal = 4.dp),
              )
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                DropOffPreferenceCard(
                  preference = DropOffPreference.LEAVE_AT_DOOR,
                  icon = Icons.Filled.MeetingRoom,
                  selected = selectedDropOff == DropOffPreference.LEAVE_AT_DOOR,
                  onClick = { onSelectDropOffPreference(DropOffPreference.LEAVE_AT_DOOR) },
                  modifier = Modifier.weight(1f),
                )
                DropOffPreferenceCard(
                  preference = DropOffPreference.HAND_IT_TO_ME,
                  icon = Icons.Filled.Handshake,
                  selected = selectedDropOff == DropOffPreference.HAND_IT_TO_ME,
                  onClick = { onSelectDropOffPreference(DropOffPreference.HAND_IT_TO_ME) },
                  modifier = Modifier.weight(1f),
                )
                DropOffPreferenceCard(
                  preference = DropOffPreference.CALL_ON_ARRIVAL,
                  icon = Icons.Filled.PhoneInTalk,
                  selected = selectedDropOff == DropOffPreference.CALL_ON_ARRIVAL,
                  onClick = { onSelectDropOffPreference(DropOffPreference.CALL_ON_ARRIVAL) },
                  modifier = Modifier.weight(1f),
                )
              }
            }
          }

          // 5. Thermal Vault Reassurance Card + Radius Policy Trigger
          item {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surfaceContainer,
              border = BorderStroke(1.dp, colors.borderSubtle),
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
                        .size(46.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(colors.brandOlive),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.LockClock,
                      contentDescription = null,
                      tint = Color.White,
                      modifier = Modifier.size(24.dp),
                    )
                  }
                  Column(modifier = Modifier.weight(1f)) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                      Text(
                        text = "Pizzabi Thermal Vault",
                        style = MaterialTheme.typography.titleSmall.copy(fontSize = 16.sp),
                        color = colors.textPrimary,
                      )
                      Icon(
                        imageVector = Icons.Filled.Verified,
                        contentDescription = null,
                        tint = colors.terracotta,
                        modifier = Modifier.size(16.dp),
                      )
                    }
                    Text(
                      text =
                        "Transported in custom insulated stone-deck containers to preserve 850°F blistered crust crispness.",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                }
                HorizontalDivider(color = colors.borderSubtle)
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
                      color = colors.terracotta,
                    )
                  }
                }
              }
            }
          }
        }

        // 6. Sticky Bottom Action Bar
        Surface(
          color = colors.surface.copy(alpha = 0.96f),
          shadowElevation = 10.dp,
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
                  imageVector = Icons.Filled.LocationOn,
                  contentDescription = null,
                  tint = if (selectedAddress.isWithinDeliveryRadius) colors.sage else colors.terracotta,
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
              Surface(
                shape = RoundedCornerShape(50),
                color = colors.surfaceContainer,
              ) {
                Text(
                  text = "Est 25m",
                  style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                )
              }
            }

            Button(
              onClick = onConfirmDeliverToAddress,
              shape = RoundedCornerShape(50),
              colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
              modifier =
                Modifier
                  .fillMaxWidth()
                  .height(52.dp)
                  .testTag("deliver_to_this_address_button"),
            ) {
              Text(
                text = "Deliver to This Address",
                style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp, fontWeight = FontWeight.Bold),
                color = Color.White,
              )
              Spacer(modifier = Modifier.width(8.dp))
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = Color.White,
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
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = colors.surfaceContainer.copy(alpha = 0.75f),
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
          color = colors.textPrimary,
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
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = colors.surface,
    border =
      BorderStroke(
        width = if (isSelected) 2.dp else 1.dp,
        color = if (isSelected) colors.brandOliveText else colors.borderSubtle,
      ),
    shadowElevation = if (isSelected) 2.dp else 1.dp,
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
        ) {
          Box(
            modifier =
              Modifier
                .size(20.dp)
                .clip(CircleShape)
                .background(if (isSelected) colors.brandOlive else colors.surfaceContainer),
            contentAlignment = Alignment.Center,
          ) {
            if (isSelected) {
              Box(
                modifier = Modifier.size(8.dp).clip(CircleShape).background(Color.White)
              )
            }
          }
          Text(
            text = address.label,
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = colors.textPrimary,
          )
          if (address.isDefault) {
            Surface(
              shape = RoundedCornerShape(50),
              color = colors.brandOlive,
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Check,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(11.dp),
                )
                Text(
                  text = "Default",
                  style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                  color = Color.White,
                )
              }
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
                color = colors.terracotta,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
              )
            }
          }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(onClick = onEdit, modifier = Modifier.size(36.dp)) {
            Icon(
              imageVector = Icons.Filled.Edit,
              contentDescription = "Edit ${address.label}",
              tint = colors.textSecondary,
              modifier = Modifier.size(18.dp),
            )
          }
          IconButton(onClick = onDelete, modifier = Modifier.size(36.dp)) {
            Icon(
              imageVector = Icons.Filled.DeleteOutline,
              contentDescription = "Remove ${address.label}",
              tint = colors.textSecondary,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }

      Column(modifier = Modifier.padding(start = 28.dp, top = 6.dp)) {
        Text(
          text =
            buildAnnotatedString {
              withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = colors.textPrimary)) {
                append(address.recipientName)
              }
              withStyle(SpanStyle(color = colors.textSecondary)) {
                append(" • ${address.phone}")
              }
            },
          style = MaterialTheme.typography.bodyMedium,
        )
        Text(
          text = "${address.street}, ${address.cityState} ${address.postalCode}",
          style = MaterialTheme.typography.bodyMedium,
          color = colors.textPrimary,
          modifier = Modifier.padding(top = 2.dp),
        )
        if (address.instructions.isNotBlank()) {
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = colors.surfaceContainer.copy(alpha = 0.75f),
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
          ) {
            Row(
              modifier = Modifier.padding(10.dp),
              verticalAlignment = Alignment.Top,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector =
                  if (address.tag == AddressTag.WORK) Icons.Filled.Apartment else Icons.Filled.Notes,
                contentDescription = null,
                tint = if (isSelected) colors.terracotta else colors.textSecondary,
                modifier = Modifier.size(16.dp).padding(top = 1.dp),
              )
              Text(
                text = address.instructions,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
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
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(16.dp),
    color = colors.surface,
    border =
      BorderStroke(
        width = if (selected) 2.dp else 1.dp,
        color = if (selected) colors.brandOliveText else colors.borderSubtle,
      ),
    shadowElevation = if (selected) 2.dp else 0.dp,
    modifier = modifier.height(114.dp).testTag("dropoff_${preference.name.lowercase()}"),
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(10.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.SpaceBetween,
    ) {
      Box(
        modifier =
          Modifier
            .size(38.dp)
            .clip(CircleShape)
            .background(colors.surfaceContainer),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = preference.label,
          tint = if (selected) colors.brandOliveText else colors.textSecondary,
          modifier = Modifier.size(20.dp),
        )
      }
      Text(
        text = preference.label,
        style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
        color = colors.textPrimary,
        textAlign = TextAlign.Center,
        maxLines = 2,
      )
      if (selected) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(3.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Check,
            contentDescription = null,
            tint = colors.sage,
            modifier = Modifier.size(13.dp),
          )
          Text(
            text = "Active",
            style = MaterialTheme.typography.labelSmall,
            color = colors.sage,
          )
        }
      } else {
        Spacer(modifier = Modifier.height(14.dp))
      }
    }
  }
}
