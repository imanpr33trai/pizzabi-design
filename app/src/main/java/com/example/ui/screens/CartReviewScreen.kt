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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Doorbell
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CartItem
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun CartReviewScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onChangeAddress: () -> Unit,
  onAddMoreItems: () -> Unit,
  onUpdateQuantity: (String, Int) -> Unit,
  onCustomizeItem: (String) -> Unit,
  onUpdateChefInstructions: (String) -> Unit,
  onTogglePromo: (Boolean) -> Unit,
  onContinueToPayment: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val pricing = uiState.pricing
  val isPickup = uiState.checkout.isCurbsidePickup

  var showInstructionsDialog by remember { mutableStateOf(false) }
  var draftInstructions by remember(uiState.checkout.chefInstructions) {
    mutableStateOf(uiState.checkout.chefInstructions)
  }

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.fillMaxSize().widthIn(max = 640.dp)) {
      PizzabiStackTopBar(
        title = "Cart Review",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )

      Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 120.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          // 1. Checkout 3-Step Indicator
          item {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surfaceContainer,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(colors.brandOlive),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Check,
                      contentDescription = null,
                      tint = Color.White,
                      modifier = Modifier.size(14.dp),
                    )
                  }
                  Text(
                    text = "1 CART",
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.brandOliveText,
                  )
                }

                Box(
                  modifier = Modifier.width(24.dp).height(2.dp).background(colors.borderSubtle)
                )

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(24.dp)
                          .clip(CircleShape)
                          .background(colors.terracotta),
                      contentAlignment = Alignment.Center,
                    ) {
                      Text(
                        text = "2",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                      )
                    }
                    Text(
                      text = "OVERVIEW",
                      style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                      color = colors.terracotta,
                    )
                  }
                  Spacer(modifier = Modifier.height(3.dp))
                  Box(
                    modifier =
                      Modifier
                        .width(74.dp)
                        .height(2.5.dp)
                        .clip(RoundedCornerShape(50))
                        .background(colors.terracotta)
                  )
                }

                Box(
                  modifier = Modifier.width(24.dp).height(2.dp).background(colors.borderSubtle)
                )

                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(colors.neutralPending),
                    contentAlignment = Alignment.Center,
                  ) {
                    Text(
                      text = "3",
                      style = MaterialTheme.typography.labelLarge,
                      color = colors.textSecondary,
                    )
                  }
                  Text(
                    text = "PAYMENT",
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.textSecondary,
                  )
                }
              }
            }
          }

          // 2. Delivery Destination / Curbside Card
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              shadowElevation = 1.dp,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.Top,
                ) {
                  Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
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
                        imageVector =
                          if (isPickup) Icons.Filled.Storefront else Icons.Filled.TwoWheeler,
                        contentDescription = null,
                        tint = colors.brandOliveText,
                        modifier = Modifier.size(21.dp),
                      )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                      Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                      ) {
                        Text(
                          text =
                            if (isPickup) "Curbside Pickup"
                            else "Delivering to ${uiState.selectedAddress.label}",
                          style = MaterialTheme.typography.titleSmall.copy(fontSize = 16.sp),
                          color = colors.textPrimary,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis,
                        )
                        Surface(
                          shape = RoundedCornerShape(50),
                          color = colors.brassSoft,
                        ) {
                          Text(
                            text = if (isPickup) "20 min" else "25–35 min",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (colors.isDark) colors.brass else Color(0xFF5D4202),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                          )
                        }
                      }
                      Text(
                        text =
                          if (isPickup) "Elmwood Market Hearth #04 • 3.2 mi"
                          else "${uiState.selectedAddress.recipientName} • ${uiState.selectedAddress.street}",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(top = 2.dp),
                      )
                    }
                  }
                  TextButton(
                    onClick = onChangeAddress,
                    modifier = Modifier.testTag("change_address_button"),
                  ) {
                    Text(
                      text = "Change Address",
                      style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                      color = colors.terracotta,
                    )
                  }
                }

                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = colors.surfaceContainer.copy(alpha = 0.75f),
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Doorbell,
                      contentDescription = null,
                      tint = colors.textSecondary,
                      modifier = Modifier.size(17.dp),
                    )
                    Text(
                      text =
                        if (isPickup) "Curbside handoff in vented thermal craft box"
                        else "“${uiState.checkout.dropOffPreference.shortNote} ${uiState.selectedAddress.instructions}”",
                      style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                      color = colors.textSecondary,
                    )
                  }
                }
              }
            }
          }

          // 3. Order Basket Header
          item {
            Row(
              modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Text(
                  text = "Order Basket",
                  style = MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp),
                  color = colors.brandOliveText,
                )
                Surface(
                  shape = RoundedCornerShape(50),
                  color = colors.surfaceContainer,
                ) {
                  Text(
                    text = "${pricing.itemCount} Items",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.brandOliveText,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  )
                }
              }
              TextButton(onClick = onAddMoreItems) {
                Text(
                  text = "Add more",
                  style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                  color = colors.terracotta,
                )
              }
            }
          }

          // Basket Items
          items(uiState.cartItems, key = { it.id }) { item ->
            ReviewCartItemCard(
              item = item,
              onDecrease = { onUpdateQuantity(item.id, -1) },
              onIncrease = { onUpdateQuantity(item.id, 1) },
              onCustomize = { onCustomizeItem(item.menuItemId) },
            )
          }

          // 4. Chef's Instructions Card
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
                  verticalAlignment = Alignment.CenterVertically,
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
                      imageVector = Icons.Filled.Restaurant,
                      contentDescription = null,
                      tint = colors.brandOliveText,
                      modifier = Modifier.size(18.dp),
                    )
                  }
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = "CHEF'S INSTRUCTIONS",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.textSecondary,
                    )
                    Text(
                      text =
                        if (uiState.checkout.chefInstructions.isBlank())
                          "Tap edit to add baking notes"
                        else "“${uiState.checkout.chefInstructions}”",
                      style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                      color = colors.textPrimary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                  }
                }
                IconButton(
                  onClick = { showInstructionsDialog = true },
                  modifier = Modifier.testTag("edit_chef_instructions_button"),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = "Edit chef instructions",
                    tint = colors.textSecondary,
                    modifier = Modifier.size(19.dp),
                  )
                }
              }
            }
          }

          // 5. Promo Card
          item {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = if (uiState.promoApplied) colors.sageSoft else colors.surface,
              border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.25f)),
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
                    modifier = Modifier.size(36.dp).clip(CircleShape).background(colors.sage),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.LocalOffer,
                      contentDescription = null,
                      tint = Color.White,
                      modifier = Modifier.size(18.dp),
                    )
                  }
                  Column {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                      Text(
                        text =
                          if (uiState.promoApplied) "${uiState.promoCode} Applied"
                          else "Apply ${uiState.promoCode}",
                        style = MaterialTheme.typography.titleSmall,
                        color = colors.sage,
                      )
                      Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = colors.sage.copy(alpha = 0.14f),
                      ) {
                        Text(
                          text = "-20%",
                          style = MaterialTheme.typography.labelSmall,
                          color = colors.sage,
                          modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp),
                        )
                      }
                    }
                    Text(
                      text =
                        if (uiState.promoApplied)
                          "You saved $${"%.2f".format(pricing.promoDiscount)} on artisanal pies"
                        else "Tap Apply for 20% off first wood-fired order",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                }
                TextButton(onClick = { onTogglePromo(!uiState.promoApplied) }) {
                  Text(
                    text = if (uiState.promoApplied) "Remove" else "Apply",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = if (uiState.promoApplied) colors.terracotta else colors.sage,
                  )
                }
              }
            }
          }

          // 6. Payment Breakdown Card
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Text(
                  text = "Payment Breakdown",
                  style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                  color = colors.brandOliveText,
                )

                ReviewPriceRow("Item Subtotal", "$${"%.2f".format(pricing.subtotal)}")

                if (pricing.promoDiscount > 0) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Text(
                        text = "Promo Discount (PIZZABI20)",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = colors.sage,
                      )
                      Icon(
                        imageVector = Icons.Filled.Verified,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(15.dp),
                      )
                    }
                    Text(
                      text = "-$${"%.2f".format(pricing.promoDiscount)}",
                      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                      color = colors.sage,
                    )
                  }
                }

                if (pricing.pickupDiscount > 0) {
                  ReviewPriceRow(
                    label = "Curbside Pickup Bonus (10%)",
                    value = "-$${"%.2f".format(pricing.pickupDiscount)}",
                    valueColor = colors.sage,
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
                    Text(
                      text = if (isPickup) "Curbside Packaging" else "Wood-Fired Delivery Fee",
                      style = MaterialTheme.typography.bodyMedium,
                      color = colors.textSecondary,
                    )
                    if (pricing.isFreeDeliveryUnlocked) {
                      Text(
                        text = "$2.49",
                        style =
                          MaterialTheme.typography.bodySmall.copy(
                            textDecoration = TextDecoration.LineThrough
                          ),
                        color = colors.textSecondary.copy(alpha = 0.6f),
                      )
                    }
                  }
                  if (pricing.isFreeDeliveryUnlocked) {
                    Surface(shape = RoundedCornerShape(50), color = colors.sageSoft) {
                      Text(
                        text = "FREE",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = colors.sage,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                      )
                    }
                  } else {
                    Text(
                      text = "$${"%.2f".format(pricing.deliveryFee)}",
                      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                      color = colors.textPrimary,
                    )
                  }
                }

                ReviewPriceRow("Estimated Taxes & Kitchen Fee", "$${"%.2f".format(pricing.tax)}")

                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = colors.surfaceContainer.copy(alpha = 0.55f),
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Column {
                      Text(
                        text = "TOTAL PAYABLE",
                        style = MaterialTheme.typography.labelLarge,
                        color = colors.textSecondary,
                      )
                      Text(
                        text = "Inclusive of all local kitchen dues",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.sage,
                      )
                    }
                    Text(
                      text = "$${"%.2f".format(pricing.totalPayable)}",
                      style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                      color = colors.textPrimary,
                    )
                  }
                }
              }
            }
          }

          // 7. Trust Note
          item {
            Row(
              modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
              horizontalArrangement = Arrangement.Center,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Filled.VerifiedUser,
                contentDescription = null,
                tint = colors.sage,
                modifier = Modifier.size(17.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "100% Artisanal Crust Guarantee • Powered by Razorpay Secure",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
              )
            }
          }
        }

        // Sticky Bottom Checkout Bar
        Surface(
          color = colors.surface.copy(alpha = 0.96f),
          shadowElevation = 10.dp,
          modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
        ) {
          Column {
            HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.6f))
            Row(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .navigationBarsPadding()
                  .padding(horizontal = 16.dp, vertical = 12.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column {
                Text(
                  text = "TOTAL TO PAY",
                  style = MaterialTheme.typography.labelSmall,
                  color = colors.textSecondary,
                )
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Text(
                    text = "$${"%.2f".format(pricing.totalPayable)}",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = colors.textPrimary,
                  )
                  if (pricing.totalSavings > 0) {
                    Surface(shape = RoundedCornerShape(6.dp), color = colors.sageSoft) {
                      Text(
                        text = "Saved $${"%.2f".format(pricing.totalSavings)}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = colors.sage,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                      )
                    }
                  }
                }
              }

              Button(
                onClick = onContinueToPayment,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
                contentPadding = PaddingValues(horizontal = 18.dp),
                modifier = Modifier.height(50.dp).testTag("continue_to_payment_button"),
              ) {
                Text(
                  text = "Continue to Payment",
                  style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp, fontWeight = FontWeight.Bold),
                  color = Color.White,
                )
                Spacer(modifier = Modifier.width(6.dp))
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

  if (showInstructionsDialog) {
    AlertDialog(
      onDismissRequest = { showInstructionsDialog = false },
      containerColor = colors.surface,
      title = { Text("Chef's Instructions", color = colors.textPrimary) },
      text = {
        OutlinedTextField(
          value = draftInstructions,
          onValueChange = { if (it.length <= 140) draftInstructions = it },
          placeholder = { Text("Extra blistered crust, no utensils, etc.") },
          maxLines = 3,
          modifier = Modifier.fillMaxWidth(),
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            onUpdateChefInstructions(draftInstructions)
            showInstructionsDialog = false
          }
        ) {
          Text("Save", color = colors.terracotta, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showInstructionsDialog = false }) {
          Text("Cancel", color = colors.textSecondary)
        }
      },
    )
  }
}

@Composable
private fun ReviewCartItemCard(
  item: CartItem,
  onDecrease: () -> Unit,
  onIncrease: () -> Unit,
  onCustomize: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
    shadowElevation = 1.dp,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      PizzabiNetworkImage(
        imageUrl = item.imageUrl,
        fallbackResId = item.imageResId,
        contentDescription = item.name,
        modifier = Modifier.size(76.dp).clip(RoundedCornerShape(12.dp)),
      )
      Column(modifier = Modifier.weight(1f)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Top,
        ) {
          Text(
            text = item.name,
            style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp),
            color = colors.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f).padding(end = 6.dp),
          )
          Text(
            text = "$${"%.2f".format(item.unitPrice * item.quantity)}",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = colors.textPrimary,
          )
        }
        Text(
          text = item.detailsSummary,
          style = MaterialTheme.typography.bodySmall,
          color = colors.textSecondary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            shape = RoundedCornerShape(50),
            color = colors.surfaceContainer,
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.Remove,
                contentDescription = "Decrease quantity",
                tint = colors.textSecondary,
                modifier = Modifier.size(18.dp).clickable(onClick = onDecrease),
              )
              Text(
                text = "${item.quantity}",
                style = MaterialTheme.typography.labelLarge,
                color = colors.textPrimary,
              )
              Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Increase quantity",
                tint = colors.brandOliveText,
                modifier = Modifier.size(18.dp).clickable(onClick = onIncrease),
              )
            }
          }
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier =
              Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onCustomize)
                .padding(horizontal = 6.dp, vertical = 4.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Tune,
              contentDescription = null,
              tint = colors.terracotta,
              modifier = Modifier.size(15.dp),
            )
            Text(
              text = "Customize",
              style = MaterialTheme.typography.labelLarge,
              color = colors.terracotta,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ReviewPriceRow(
  label: String,
  value: String,
  valueColor: Color = MaterialTheme.pizzabiColors.textPrimary,
) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(text = label, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
      color = valueColor,
    )
  }
}
