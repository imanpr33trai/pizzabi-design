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
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Signpost
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.model.AddressTag
import com.example.model.DeliveryAddress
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
        title = if (editing == null) "Add Delivery Address" else "Edit Delivery Address",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )

      LazyColumn(
        modifier = Modifier.weight(1f).fillMaxWidth(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        // 1. Dispatch Radius Zone Map Card
        item {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = colors.surfaceContainer,
            border = BorderStroke(1.dp, colors.borderSubtle),
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
              PizzabiNetworkImage(
                imageUrl = PizzabiCatalog.DELIVERY_MAP_URL,
                fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
                contentDescription = "Springfield Dispatch Zone Map",
                modifier = Modifier.fillMaxSize(),
              )
              Box(
                modifier =
                  Modifier
                    .fillMaxSize()
                    .background(colors.brandOlive.copy(alpha = 0.12f))
              )

              // Center Dispatch Pin
              Box(
                modifier =
                  Modifier
                    .align(Alignment.Center)
                    .size(84.dp)
                    .clip(CircleShape)
                    .background(
                      if (inRange) colors.sage.copy(alpha = 0.25f)
                      else colors.terracotta.copy(alpha = 0.25f)
                    ),
                contentAlignment = Alignment.Center,
              ) {
                Box(
                  modifier =
                    Modifier
                      .size(42.dp)
                      .clip(CircleShape)
                      .background(if (inRange) colors.brandOlive else colors.terracotta),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = "Pinned location",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp),
                  )
                }
              }

              // Top Status Chips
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
                  color = colors.surface.copy(alpha = 0.95f),
                  shadowElevation = 2.dp,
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
                          .background(if (inRange) colors.sage else colors.terracotta)
                    )
                    Text(
                      text =
                        if (inRange) "Pizzabi Dispatch Radius (Zone 1)"
                        else "Outside 8.0 mi Hearth Zone (${"%.1f".format(pinDistanceMiles)} mi)",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.textPrimary,
                    )
                  }
                }

                Surface(
                  shape = RoundedCornerShape(50),
                  color = colors.surfaceContainer.copy(alpha = 0.94f),
                ) {
                  Text(
                    text = if (inRange) "~22 min prep & drop" else "Pickup Suggested",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textSecondary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                  )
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
                    onShowToast("GPS locked to Zone 1 (3.2 mi from Hearth #04)")
                  },
                  shape = RoundedCornerShape(50),
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = colors.surface.copy(alpha = 0.95f),
                      contentColor = colors.brandOliveText,
                    ),
                  modifier = Modifier.weight(1f).height(44.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.MyLocation,
                    contentDescription = null,
                    modifier = Modifier.size(17.dp),
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text("Detect Location", style = MaterialTheme.typography.labelLarge)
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
                      containerColor = if (inRange) colors.brandOlive else colors.terracotta,
                      contentColor = Color.White,
                    ),
                  modifier = Modifier.weight(1f).height(44.dp).testTag("confirm_pin_button"),
                ) {
                  Icon(
                    imageVector = Icons.Filled.PushPin,
                    contentDescription = null,
                    modifier = Modifier.size(17.dp),
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = if (inRange) "Confirm Pin" else "11.4 mi Pin",
                    style = MaterialTheme.typography.labelLarge,
                  )
                }
              }
            }
          }
        }

        // 2. Contact Details Card
        item {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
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
                  text = "Contact Details",
                  style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                  color = colors.textPrimary,
                )
                Text(
                  text = "COURIER ALERT",
                  style = MaterialTheme.typography.labelSmall,
                  color = colors.textSecondary,
                )
              }

              PizzabiFormField(
                label = "Recipient Full Name",
                value = recipientName,
                onValueChange = { recipientName = it },
                leadingIcon = Icons.Filled.Person,
                placeholder = "Your name",
              )
              PizzabiFormField(
                label = "Phone Number",
                value = phone,
                onValueChange = { phone = it },
                leadingIcon = Icons.Filled.Call,
                placeholder = "Contact phone",
              )
            }
          }
        }

        // 3. Address Particulars Card
        item {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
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
                  text = "Address Particulars",
                  style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                  color = colors.textPrimary,
                )
                Text(
                  text = if (inRange) "In Range" else "Out of Range",
                  style = MaterialTheme.typography.labelLarge,
                  color = if (inRange) colors.sage else colors.terracotta,
                )
              }

              PizzabiFormField(
                label = "House / Flat / Apartment No.",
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
                label = "Locality / Area / Neighborhood",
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
                label = "Delivery & Gate Instructions",
                value = instructions,
                onValueChange = { instructions = it },
                singleLine = false,
                minLines = 2,
              )
            }
          }
        }

        // 4. Address Tag Selector
        item {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Column {
                Text(
                  text = "Address Tag",
                  style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                  color = colors.textPrimary,
                )
                Text(
                  text = "Tag this location for rapid one-touch checkout.",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                )
              }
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
          }
        }

        // 5. Default Address Toggle Card
        item {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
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
                      .size(40.dp)
                      .clip(CircleShape)
                      .background(colors.surfaceContainer),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null,
                    tint = colors.brandOliveText,
                    modifier = Modifier.size(21.dp),
                  )
                }
                Column {
                  Text(
                    text = "Set as Default Address",
                    style = MaterialTheme.typography.titleSmall.copy(fontSize = 16.sp),
                    color = colors.textPrimary,
                  )
                  Text(
                    text = "Use automatically on checkout",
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
                    checkedThumbColor = Color.White,
                    checkedTrackColor = colors.brandOlive,
                  ),
              )
            }
          }
        }

        // 6. Save CTA
        item {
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
            colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
            modifier =
              Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .height(54.dp)
                .testTag("save_address_button"),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.CheckCircle,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(20.dp),
                )
                Text(
                  text = "Save Address & Continue",
                  style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp, fontWeight = FontWeight.Bold),
                  color = Color.White,
                )
              }
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp),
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
  placeholder: String = "",
  singleLine: Boolean = true,
  minLines: Int = 1,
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
              tint = colors.textSecondary,
              modifier = Modifier.size(20.dp),
            )
          }
        } else null,
      shape = RoundedCornerShape(12.dp),
      colors =
        OutlinedTextFieldDefaults.colors(
          focusedContainerColor = colors.surface,
          unfocusedContainerColor = colors.surfaceContainer.copy(alpha = 0.5f),
          focusedBorderColor = colors.brandOliveText,
          unfocusedBorderColor = colors.borderSubtle,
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
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(50),
    color = if (selected) colors.brandOlive else colors.surfaceContainer,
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
        tint = if (selected) Color.White else colors.textPrimary,
        modifier = Modifier.size(18.dp),
      )
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = tag.label,
        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
        color = if (selected) Color.White else colors.textPrimary,
      )
    }
  }
}
