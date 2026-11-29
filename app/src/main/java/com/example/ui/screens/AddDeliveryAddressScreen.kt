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
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Domain
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalPizza
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Notes
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Signpost
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.model.AddressTag
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun AddDeliveryAddressScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onSaveAddress: (
    existingId: String?,
    recipientName: String,
    phone: String,
    apartment: String,
    street: String,
    locality: String,
    cityState: String,
    postalCode: String,
    instructions: String,
    tag: AddressTag,
    setAsDefault: Boolean,
    distanceMiles: Double,
  ) -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val editing = uiState.checkout.editingAddress

  var recipientName by remember(editing?.id) {
    mutableStateOf(editing?.recipientName ?: "Alex Rivera")
  }
  var phone by remember(editing?.id) {
    mutableStateOf(editing?.phone ?: "+1 (555) 019-2834")
  }
  var apartment by remember(editing?.id) {
    mutableStateOf(editing?.apartment ?: "Apt 4B, Floor 4")
  }
  var street by remember(editing?.id) {
    mutableStateOf(editing?.street?.substringBefore(",") ?: "742 Evergreen Terr")
  }
  var locality by remember(editing?.id) {
    mutableStateOf(editing?.locality ?: "Springfield Heights")
  }
  var cityState by remember(editing?.id) {
    mutableStateOf(editing?.cityState ?: "Springfield, OR")
  }
  var postalCode by remember(editing?.id) {
    mutableStateOf(editing?.postalCode ?: "97477")
  }
  var instructions by remember(editing?.id) {
    mutableStateOf(
      editing?.instructions ?: "Call box #4902 at main entrance gate. Elevator available."
    )
  }
  var selectedTag by remember(editing?.id) {
    mutableStateOf(editing?.tag ?: AddressTag.HOME)
  }
  var setAsDefault by remember(editing?.id) {
    mutableStateOf(editing?.isDefault ?: true)
  }
  var pinDistanceMiles by remember(editing?.id) {
    mutableDoubleStateOf(editing?.distanceMiles ?: 3.2)
  }
  var pinConfirmed by remember { mutableStateOf(false) }

  val inRange = pinDistanceMiles <= 8.0

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.fillMaxSize().widthIn(max = 640.dp)) {
      PizzabiStackTopBar(
        title =
          if (colors.isDark && editing == null) "Checkout Hearth"
          else if (editing == null) "Add Delivery Address"
          else "Edit Delivery Address",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )

      Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 108.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          // 1. Dispatch Radius Zone Map Card
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.7f)),
              shadowElevation = 2.dp,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Box(modifier = Modifier.fillMaxWidth().height(224.dp)) {
                PizzabiNetworkImage(
                  imageUrl =
                    if (colors.isDark) PizzabiCatalog.DARK_ADD_ADDRESS_MAP_URL
                    else PizzabiCatalog.DELIVERY_MAP_URL,
                  fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
                  contentDescription = "Springfield Dispatch Zone Map",
                  modifier = Modifier.fillMaxSize(),
                )
                Box(
                  modifier =
                    Modifier
                      .fillMaxSize()
                      .background(
                        if (colors.isDark) colors.background.copy(alpha = 0.45f)
                        else colors.brandOlive.copy(alpha = 0.12f)
                      )
                )

                // Concentric Glowing Dispatch Rings + Center Delivery Pin
                Box(
                  modifier =
                    Modifier
                      .align(Alignment.Center)
                      .size(144.dp)
                      .clip(CircleShape)
                      .background(
                        if (inRange) colors.sageSoft.copy(alpha = 0.30f)
                        else colors.terracottaSoft.copy(alpha = 0.30f)
                      ),
                  contentAlignment = Alignment.Center,
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .background(
                          if (inRange) colors.terracottaAccent.copy(alpha = 0.14f)
                          else colors.terracotta.copy(alpha = 0.18f)
                        ),
                    contentAlignment = Alignment.Center,
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(44.dp)
                          .clip(CircleShape)
                          .background(if (inRange) colors.terracotta else colors.errorText),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.LocalPizza,
                        contentDescription = "Pinned location",
                        tint = colors.onTerracotta,
                        modifier = Modifier.size(22.dp),
                      )
                    }
                  }
                }

                // Top Status Pills
                Row(
                  modifier =
                    Modifier
                      .align(Alignment.TopCenter)
                      .fillMaxWidth()
                      .padding(10.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Surface(
                    shape = RoundedCornerShape(50),
                    color =
                      if (colors.isDark) colors.surfaceContainer.copy(alpha = 0.92f)
                      else colors.surface.copy(alpha = 0.95f),
                    shadowElevation = 2.dp,
                    modifier = Modifier.weight(1f, fill = false),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                      Box(
                        modifier =
                          Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(if (inRange) colors.sage else colors.terracottaAccent)
                      )
                      Text(
                        text =
                          if (inRange) "Pizzabi Dispatch (Zone 1) • ~22m drop"
                          else "Outside 8.0 mi Hearth Zone (${"%.1f".format(pinDistanceMiles)} mi)",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (colors.isDark) colors.brass else colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                      )
                    }
                  }

                  Spacer(modifier = Modifier.width(6.dp))

                  Surface(
                    shape = RoundedCornerShape(50),
                    color =
                      if (colors.isDark) colors.surfaceContainer.copy(alpha = 0.92f)
                      else colors.surface.copy(alpha = 0.94f),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Verified,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(13.dp),
                      )
                      Text(
                        text = if (inRange) "Tier A" else "Pickup",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.sage,
                      )
                    }
                  }
                }

                // Bottom Map Pin Controls
                Row(
                  modifier =
                    Modifier
                      .align(Alignment.BottomCenter)
                      .fillMaxWidth()
                      .padding(10.dp),
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Button(
                    onClick = {
                      street = "742 Evergreen Terr"
                      locality = "Springfield Heights"
                      cityState = "Springfield, OR"
                      postalCode = "97477"
                      pinDistanceMiles = 3.2
                      pinConfirmed = false
                      onShowToast("GPS locked to Zone 1 (3.2 mi from Hearth #04)")
                    },
                    shape = RoundedCornerShape(50),
                    colors =
                      ButtonDefaults.buttonColors(
                        containerColor =
                          if (colors.isDark) colors.surfaceContainer.copy(alpha = 0.92f)
                          else colors.surface.copy(alpha = 0.95f),
                        contentColor = colors.textPrimary,
                      ),
                    modifier = Modifier.weight(1f).height(42.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.MyLocation,
                      contentDescription = null,
                      tint = if (colors.isDark) colors.brass else colors.brandOliveText,
                      modifier = Modifier.size(17.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                      text = "Detect Location",
                      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                      maxLines = 1,
                    )
                  }

                  Button(
                    onClick = {
                      pinConfirmed = !pinConfirmed
                      if (!pinConfirmed) {
                        pinDistanceMiles = 3.2
                        onShowToast("Pin verified inside 8.0-mile zone")
                      } else {
                        pinDistanceMiles = 11.4
                        onShowToast("Pin moved 11.4 mi out (tests Radius Alert on Save)")
                      }
                    },
                    shape = RoundedCornerShape(50),
                    colors =
                      ButtonDefaults.buttonColors(
                        containerColor =
                          if (colors.isDark) colors.surfaceContainer.copy(alpha = 0.92f)
                          else if (inRange) colors.brandOlive
                          else colors.terracotta,
                        contentColor = if (colors.isDark) colors.textPrimary else Color.White,
                      ),
                    modifier = Modifier.weight(1f).height(42.dp).testTag("confirm_pin_button"),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.PushPin,
                      contentDescription = null,
                      tint =
                        if (colors.isDark) {
                          if (inRange) colors.terracottaAccent else colors.errorText
                        } else Color.White,
                      modifier = Modifier.size(17.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                      text = if (inRange) "Confirm Pin" else "11.4 mi Pin",
                      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                      maxLines = 1,
                    )
                  }
                }
              }
            }
          }

          // 2. Recipient Information Card
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.7f)),
              modifier = Modifier.fillMaxWidth(),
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
                  Text(
                    text = if (colors.isDark) "Recipient Information" else "Contact Details",
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                    color = colors.textPrimary,
                  )
                  Text(
                    text = if (colors.isDark) "VERIFIED MEMBER" else "COURIER ALERT",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (colors.isDark) colors.sage else colors.textSecondary,
                  )
                }

                PizzabiFormField(
                  label = "Full Name",
                  value = recipientName,
                  onValueChange = { recipientName = it },
                  leadingIcon = Icons.Filled.Person,
                  leadingTint = if (colors.isDark) colors.brass else colors.textSecondary,
                  placeholder = "Recipient's legal name",
                )

                PizzabiFormField(
                  label = "Mobile Contact",
                  value = phone,
                  onValueChange = { phone = it },
                  leadingIcon = Icons.Filled.Call,
                  leadingTint = if (colors.isDark) colors.sage else colors.textSecondary,
                  placeholder = "Phone number",
                  trailingBadge = {
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = colors.sageSoft.copy(alpha = 0.65f),
                    ) {
                      Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                      ) {
                        Icon(
                          imageVector = Icons.Filled.CheckCircle,
                          contentDescription = null,
                          tint = colors.sage,
                          modifier = Modifier.size(13.dp),
                        )
                        Text(
                          text = "SMS Ready",
                          style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                          color = colors.sage,
                        )
                      }
                    }
                  },
                )
              }
            }
          }

          // 3. Address Particulars Card
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.7f)),
              modifier = Modifier.fillMaxWidth(),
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
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.LocalFireDepartment,
                      contentDescription = null,
                      tint = colors.terracottaAccent,
                      modifier = Modifier.size(19.dp),
                    )
                    Text(
                      text = "Address Particulars",
                      style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                      color = colors.textPrimary,
                    )
                  }
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = if (inRange) colors.sageSoft else colors.terracottaSoft,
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
                            .background(if (inRange) colors.sage else colors.terracottaAccent)
                      )
                      Text(
                        text = if (inRange) "In Delivery Range" else "Out of Range",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (inRange) colors.sage else colors.terracottaAccent,
                      )
                    }
                  }
                }

                PizzabiFormField(
                  label = "House / Flat / Apt",
                  value = apartment,
                  onValueChange = { apartment = it },
                  leadingIcon = Icons.Filled.Domain,
                )
                PizzabiFormField(
                  label = "Street Address",
                  value = street,
                  onValueChange = { street = it },
                  leadingIcon = Icons.Filled.Signpost,
                )
                PizzabiFormField(
                  label = "Locality / Neighborhood",
                  value = locality,
                  onValueChange = { locality = it },
                  leadingIcon = Icons.Filled.Map,
                )
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  PizzabiFormField(
                    label = "City & State",
                    value = cityState,
                    onValueChange = { cityState = it },
                    modifier = Modifier.weight(1f),
                  )
                  PizzabiFormField(
                    label = "Postal Code",
                    value = postalCode,
                    onValueChange = { postalCode = it },
                    modifier = Modifier.weight(1f),
                  )
                }
                PizzabiFormField(
                  label = "Courier & Gate Instructions (Optional)",
                  value = instructions,
                  onValueChange = { instructions = it },
                  leadingIcon = Icons.Filled.Notes,
                  leadingTint = if (colors.isDark) colors.brass else colors.textSecondary,
                  singleLine = false,
                  minLines = 2,
                )
              }
            }
          }

          // 4. Address Tag & Primary Address Card
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.7f)),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
              ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                  Text(
                    text = "Tag Address As",
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.textSecondary,
                  )
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                  ) {
                    AddressTagButton(
                      tag = AddressTag.HOME,
                      icon = Icons.Filled.Home,
                      selected = selectedTag == AddressTag.HOME,
                      onClick = { selectedTag = AddressTag.HOME },
                      modifier = Modifier.weight(1f),
                    )
                    AddressTagButton(
                      tag = AddressTag.WORK,
                      icon = Icons.Filled.BusinessCenter,
                      selected = selectedTag == AddressTag.WORK,
                      onClick = { selectedTag = AddressTag.WORK },
                      modifier = Modifier.weight(1f),
                    )
                    AddressTagButton(
                      tag = AddressTag.OTHER,
                      icon = Icons.Filled.Explore,
                      selected = selectedTag == AddressTag.OTHER,
                      onClick = { selectedTag = AddressTag.OTHER },
                      modifier = Modifier.weight(1f),
                    )
                  }
                }

                HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.6f))

                Row(
                  modifier = Modifier.fillMaxWidth(),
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
                          .size(38.dp)
                          .clip(CircleShape)
                          .background(colors.surfaceContainer),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = if (colors.isDark) colors.brass else colors.brandOliveText,
                        modifier = Modifier.size(20.dp),
                      )
                    }
                    Column {
                      Text(
                        text = "Set as primary address",
                        style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp),
                        color = colors.textPrimary,
                      )
                      Text(
                        text = "Used automatically for 1-Tap reorders",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                      )
                    }
                  }
                  Switch(
                    checked = setAsDefault,
                    onCheckedChange = { setAsDefault = it },
                    colors =
                      SwitchDefaults.colors(
                        checkedThumbColor = if (colors.isDark) colors.surfaceLowest else Color.White,
                        checkedTrackColor = if (colors.isDark) colors.sage else colors.brandOlive,
                      ),
                  )
                }
              }
            }
          }
        }

        // Sticky Bottom Action Bar
        Surface(
          color = colors.background.copy(alpha = 0.94f),
          shadowElevation = 10.dp,
          modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
        ) {
          Box(
            modifier =
              Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
          ) {
            Button(
              onClick = {
                if (street.isBlank()) {
                  onShowToast("Please enter a street address")
                  return@Button
                }
                onSaveAddress(
                  editing?.id,
                  recipientName,
                  phone,
                  apartment,
                  street,
                  locality,
                  cityState,
                  postalCode,
                  instructions,
                  selectedTag,
                  setAsDefault,
                  pinDistanceMiles,
                )
              },
              shape = RoundedCornerShape(50),
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = colors.terracotta,
                  contentColor = colors.onTerracotta,
                ),
              modifier =
                Modifier
                  .fillMaxWidth()
                  .height(52.dp)
                  .testTag("save_address_button"),
            ) {
              Text(
                text = "Save Address & Continue",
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
private fun PizzabiFormField(
  label: String,
  value: String,
  onValueChange: (String) -> Unit,
  modifier: Modifier = Modifier,
  leadingIcon: ImageVector? = null,
  leadingTint: Color = MaterialTheme.pizzabiColors.textSecondary,
  placeholder: String = "",
  singleLine: Boolean = true,
  minLines: Int = 1,
  trailingBadge: (@Composable () -> Unit)? = null,
) {
  val colors = MaterialTheme.pizzabiColors
  Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodySmall,
      color = colors.textSecondary,
    )
    OutlinedTextField(
      value = value,
      onValueChange = onValueChange,
      singleLine = singleLine,
      minLines = minLines,
      placeholder =
        if (placeholder.isNotBlank()) {
          { Text(placeholder, color = colors.textSecondary) }
        } else null,
      leadingIcon =
        if (leadingIcon != null) {
          {
            Icon(
              imageVector = leadingIcon,
              contentDescription = null,
              tint = leadingTint,
              modifier = Modifier.size(19.dp),
            )
          }
        } else null,
      trailingIcon = trailingBadge,
      shape = RoundedCornerShape(12.dp),
      colors =
        OutlinedTextFieldDefaults.colors(
          focusedContainerColor = if (colors.isDark) colors.surfaceContainer else colors.surface,
          unfocusedContainerColor =
            if (colors.isDark) colors.surfaceLow else colors.surfaceContainer.copy(alpha = 0.5f),
          focusedBorderColor = if (colors.isDark) colors.brass else colors.brandOliveText,
          unfocusedBorderColor =
            if (colors.isDark) Color.Transparent else colors.borderSubtle,
          focusedTextColor = colors.textPrimary,
          unfocusedTextColor = colors.textPrimary,
        ),
      modifier = Modifier.fillMaxWidth(),
    )
  }
}

@Composable
private fun AddressTagButton(
  tag: AddressTag,
  icon: ImageVector,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val bgColor =
    if (selected) {
      if (colors.isDark) colors.sageSoft else colors.brandOlive
    } else {
      colors.surfaceContainer
    }
  val contentColor =
    if (selected) {
      if (colors.isDark) colors.sage else Color.White
    } else {
      colors.textSecondary
    }

  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(50),
    color = bgColor,
    modifier = modifier.height(48.dp),
  ) {
    Row(
      modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp),
      horizontalArrangement = Arrangement.Center,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = tag.label,
        tint = contentColor,
        modifier = Modifier.size(18.dp),
      )
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = tag.label,
        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
        color = contentColor,
      )
    }
  }
}
