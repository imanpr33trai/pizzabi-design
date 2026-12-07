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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocalPizza
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.SoupKitchen
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PizzabiCatalog
import com.example.model.CartItem
import com.example.model.PairingItem
import com.example.ui.components.PizzabiLogoBadge
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiProfileAvatar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun ShoppingCartScreen(
  uiState: PizzabiUiState,
  onAddressClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onUpdateQuantity: (String, Int) -> Unit,
  onRemoveItem: (String) -> Unit,
  onClearCart: () -> Unit,
  onAddPairing: (PairingItem) -> Unit,
  onTogglePromo: (Boolean) -> Unit,
  onExploreMenu: () -> Unit,
  onProceedToCheckout: () -> Unit,
  onPlaceOrder: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  var showClearConfirm by remember { mutableStateOf(false) }
  var showCheckoutSheet by remember { mutableStateOf(false) }
  var showTaxInfoDialog by remember { mutableStateOf(false) }

  val pricing = uiState.pricing

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.fillMaxSize().widthIn(max = 640.dp)) {
      // Cart Top Bar matching Stitch HTML
      CartTopBar(
        addressLabel = "${uiState.selectedAddress.label} • ${uiState.selectedAddress.street}",
        isDarkTheme = uiState.isDarkTheme,
        onAddressClick = onAddressClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )

      Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
        LazyColumn(
          modifier = Modifier.fillMaxSize().testTag("shopping_cart_list"),
          contentPadding =
            PaddingValues(bottom = if (uiState.cartItems.isNotEmpty()) 96.dp else 24.dp),
        ) {
          // 1. Top Cart Header Banner & Ownership Delight Pill
          item {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f),
              ) {
                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = colors.brandOliveSoft,
                  border = BorderStroke(1.dp, colors.borderSubtle),
                  modifier = Modifier.size(42.dp),
                ) {
                  Box(contentAlignment = Alignment.Center) {
                    Icon(
                      imageVector = Icons.Filled.ShoppingCart,
                      contentDescription = null,
                      tint = colors.brandOliveText,
                      modifier = Modifier.size(21.dp),
                    )
                  }
                }
                Column(modifier = Modifier.weight(1f)) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                  ) {
                    Text(
                      text = "Alex's Artisan Feast",
                      style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp),
                      color = colors.textPrimary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = colors.brandOliveSoft,
                      border = BorderStroke(1.dp, colors.brandOliveText.copy(alpha = 0.25f)),
                    ) {
                      Text(
                        text = "ACTIVE",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.brandOliveText,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                      )
                    }
                  }
                  Text(
                    text =
                      if (pricing.itemCount == 0) "Cart for Alex Rivera • Empty"
                      else "Cart for Alex Rivera • ${pricing.itemCount} freshly prepped items",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                }
              }

              if (uiState.cartItems.isNotEmpty()) {
                IconButton(
                  onClick = { showClearConfirm = true },
                  modifier = Modifier.testTag("clear_cart_button"),
                ) {
                  Icon(
                    imageVector = Icons.Filled.DeleteSweep,
                    contentDescription = "Clear cart",
                    tint = colors.textSecondary,
                  )
                }
              }
            }
          }

          if (uiState.cartItems.isEmpty()) {
            item {
              EmptyCartStateCard(
                onExploreMenu = onExploreMenu,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
              )
            }
          } else {
            // 2. Free Delivery Milestone Delight Meter
            item {
              Surface(
                shape = RoundedCornerShape(18.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.borderSubtle),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 12.dp),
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
                      horizontalArrangement = Arrangement.spacedBy(8.dp),
                      modifier = Modifier.weight(1f),
                    ) {
                      Box(
                        modifier =
                          Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(colors.sageSoft),
                        contentAlignment = Alignment.Center,
                      ) {
                        Icon(
                          imageVector = Icons.Filled.TwoWheeler,
                          contentDescription = null,
                          tint = colors.sage,
                          modifier = Modifier.size(15.dp),
                        )
                      }
                      Text(
                        text =
                          if (pricing.isFreeDeliveryUnlocked)
                            "You unlocked FREE wood-fired delivery!"
                          else
                            "Add $${"%.2f".format(pricing.amountToFreeDelivery)} more for FREE delivery",
                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.5.sp),
                        color = colors.brandOliveText,
                      )
                    }
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = if (pricing.isFreeDeliveryUnlocked) colors.sage else colors.surfaceContainer,
                    ) {
                      Text(
                        text =
                          if (pricing.isFreeDeliveryUnlocked) "$0.00"
                          else "$2.49",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color =
                          if (pricing.isFreeDeliveryUnlocked) Color.White else colors.textSecondary,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp),
                      )
                    }
                  }

                  Box(
                    modifier =
                      Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                        .background(colors.background)
                        .border(1.dp, colors.borderSubtle, RoundedCornerShape(50))
                        .padding(1.dp)
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .fillMaxWidth(pricing.deliveryProgress)
                          .fillMaxHeight()
                          .clip(RoundedCornerShape(50))
                          .background(
                            Brush.horizontalGradient(
                              colors = listOf(colors.brandOlive, colors.sage)
                            )
                          )
                    )
                  }
                }
              }
            }

            // 3. Cart Items List
            items(uiState.cartItems, key = { it.id }) { item ->
              CartItemCard(
                item = item,
                onIncrease = { onUpdateQuantity(item.id, 1) },
                onDecrease = { onUpdateQuantity(item.id, -1) },
                onRemove = { onRemoveItem(item.id) },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp),
              )
            }

            // 4. Chef Special Add-On Strip
            item {
              Column(
                modifier = Modifier.padding(top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Text(
                    text = "PAIRS WONDERFULLY WITH",
                    style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 0.8.sp),
                    color = colors.textSecondary,
                  )
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.LocalFireDepartment,
                      contentDescription = null,
                      tint = colors.terracotta,
                      modifier = Modifier.size(15.dp),
                    )
                    Text(
                      text = "Chef Recommends",
                      style = MaterialTheme.typography.labelMedium,
                      color = colors.terracotta,
                    )
                  }
                }

                LazyRow(
                  contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  items(PizzabiCatalog.pairings, key = { it.id }) { pairing ->
                    PairingSuggestionCard(
                      pairing = pairing,
                      onQuickAdd = { onAddPairing(pairing) },
                    )
                  }
                }
              }
            }

            // 5. Promo Code Pill Box
            item {
              Surface(
                shape = RoundedCornerShape(18.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.borderSubtle),
                modifier =
                  Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(top = 14.dp),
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
                    Surface(
                      shape = RoundedCornerShape(12.dp),
                      color = colors.sageSoft,
                      border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.25f)),
                      modifier = Modifier.size(38.dp),
                    ) {
                      Box(contentAlignment = Alignment.Center) {
                        Icon(
                          imageVector = Icons.Filled.LocalOffer,
                          contentDescription = null,
                          tint = colors.sage,
                          modifier = Modifier.size(19.dp),
                        )
                      }
                    }

                    Column(modifier = Modifier.weight(1f)) {
                      if (uiState.promoApplied) {
                        Row(
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                          Text(
                            text = uiState.promoCode,
                            style =
                              MaterialTheme.typography.labelLarge.copy(
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.ExtraBold,
                              ),
                            color = colors.textPrimary,
                          )
                          Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = colors.sage,
                            modifier = Modifier.size(16.dp),
                          )
                        }
                        Text(
                          text = "20% welcome discount applied (-$${"%.2f".format(pricing.promoDiscount)})",
                          style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                          color = colors.sage,
                        )
                      } else {
                        Text(
                          text = "Have a promo code?",
                          style = MaterialTheme.typography.titleSmall,
                          color = colors.textPrimary,
                        )
                        Text(
                          text = "Tap Apply to activate 20% off (PIZZABI20)",
                          style = MaterialTheme.typography.bodySmall,
                          color = colors.textSecondary,
                        )
                      }
                    }
                  }

                  Surface(
                    onClick = { onTogglePromo(!uiState.promoApplied) },
                    shape = RoundedCornerShape(50),
                    color = if (uiState.promoApplied) colors.background else colors.brandOlive,
                    border = BorderStroke(1.dp, colors.borderSubtle),
                    modifier = Modifier.testTag("promo_toggle_button"),
                  ) {
                    Text(
                      text = if (uiState.promoApplied) "Remove" else "Apply",
                      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                      color = if (uiState.promoApplied) colors.textSecondary else Color.White,
                      modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                    )
                  }
                }
              }
            }

            // 6. Order Summary Card
            item {
              Surface(
                shape = RoundedCornerShape(18.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.borderSubtle),
                modifier =
                  Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(top = 14.dp),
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
                      text = "Order Summary",
                      style = MaterialTheme.typography.titleMedium,
                      color = colors.textPrimary,
                    )
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = colors.background,
                      border = BorderStroke(1.dp, colors.borderSubtle),
                    ) {
                      Text(
                        text = "${pricing.itemCount} Items",
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.textSecondary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                      )
                    }
                  }

                  HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.65f))

                  SummaryPriceRow(
                    label = "Subtotal",
                    value = "$${"%.2f".format(pricing.subtotal)}",
                  )

                  if (uiState.promoApplied && pricing.promoDiscount > 0) {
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
                          text = "Promo Discount (PIZZABI20 - 20%)",
                          style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                          color = colors.sage,
                        )
                        Surface(
                          shape = RoundedCornerShape(4.dp),
                          color = colors.sageSoft,
                          border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.25f)),
                        ) {
                          Text(
                            text = "SAVINGS",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                            color = colors.sage,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                          )
                        }
                      }
                      Text(
                        text = "-$${"%.2f".format(pricing.promoDiscount)}",
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                        color = colors.sage,
                      )
                    }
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
                        text = "Wood-Fired Thermal Delivery",
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.textSecondary,
                      )
                      if (pricing.isFreeDeliveryUnlocked) {
                        Surface(
                          shape = RoundedCornerShape(4.dp),
                          color = colors.sageSoft,
                          border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.25f)),
                        ) {
                          Text(
                            text = "saved $2.49",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = colors.sage,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                          )
                        }
                      }
                    }

                    if (pricing.isFreeDeliveryUnlocked) {
                      Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                      ) {
                        Text(
                          text = "$2.49",
                          style =
                            MaterialTheme.typography.bodySmall.copy(
                              textDecoration = TextDecoration.LineThrough
                            ),
                          color = colors.textSecondary.copy(alpha = 0.6f),
                        )
                        Text(
                          text = "Free",
                          style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                          color = colors.sage,
                        )
                      }
                    } else {
                      Text(
                        text = "$2.49",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = colors.textPrimary,
                      )
                    }
                  }

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                      modifier =
                        Modifier
                          .clip(RoundedCornerShape(6.dp))
                          .clickable { showTaxInfoDialog = true }
                          .padding(vertical = 2.dp),
                    ) {
                      Text(
                        text = "Estimated Tax & Service",
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.textSecondary,
                      )
                      Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = "Tax details",
                        tint = colors.textSecondary,
                        modifier = Modifier.size(15.dp),
                      )
                    }
                    Text(
                      text = "$${"%.2f".format(pricing.tax)}",
                      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                      color = colors.textPrimary,
                    )
                  }

                  HorizontalDivider(color = colors.borderSubtle)

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Column {
                      Text(
                        text = "Total Payable",
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.textPrimary,
                      )
                      Text(
                        text = "Inclusive of all local taxes",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                        color = colors.textSecondary,
                      )
                    }
                    Text(
                      text = "$${"%.2f".format(pricing.totalPayable)}",
                      style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                      color = colors.textPrimary,
                      modifier = Modifier.testTag("cart_total_text"),
                    )
                  }
                }
              }
            }

            // 7. Kitchen Price Validation Disclaimer Note
            item {
              Row(
                modifier = Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 10.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Icon(
                  imageVector = Icons.Filled.VerifiedUser,
                  contentDescription = null,
                  tint = colors.sage,
                  modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = "Prices & menu availability verified with Pizzabi kitchen",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                )
              }
            }
          }
        }

        // Sticky Checkout Action Bar above bottom nav
        if (uiState.cartItems.isNotEmpty()) {
          Surface(
            color = colors.background.copy(alpha = 0.95f),
            shadowElevation = 6.dp,
            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
          ) {
            Column {
              HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.7f))
              Button(
                onClick = onProceedToCheckout,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
                contentPadding = PaddingValues(horizontal = 20.dp),
                modifier =
                  Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .height(54.dp)
                    .testTag("proceed_to_checkout_button"),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Lock,
                      contentDescription = null,
                      tint = Color.White,
                      modifier = Modifier.size(19.dp),
                    )
                    Text(
                      text = "Proceed to Checkout • $${"%.2f".format(pricing.totalPayable)}",
                      style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp, fontWeight = FontWeight.Bold),
                      color = Color.White,
                    )
                  }
                  Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(19.dp),
                  )
                }
              }
            }
          }
        }
      }
    }
  }

  if (showClearConfirm) {
    AlertDialog(
      onDismissRequest = { showClearConfirm = false },
      containerColor = colors.surface,
      title = { Text("Clear your artisan bag?", color = colors.textPrimary) },
      text = {
        Text(
          "This will remove all ${pricing.itemCount} items from your current cart.",
          color = colors.textSecondary,
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            onClearCart()
            showClearConfirm = false
          }
        ) {
          Text("Clear Cart", color = colors.terracotta, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showClearConfirm = false }) {
          Text("Keep Items", color = colors.textPrimary)
        }
      },
    )
  }

  if (showTaxInfoDialog) {
    AlertDialog(
      onDismissRequest = { showTaxInfoDialog = false },
      containerColor = colors.surface,
      title = { Text("Tax & Hearth Service", color = colors.textPrimary) },
      text = {
        Text(
          "Includes 8% local culinary sales tax and insulated thermal heat-vault packaging so your crust arrives crisp at 165°F+.",
          color = colors.textSecondary,
        )
      },
      confirmButton = {
        TextButton(onClick = { showTaxInfoDialog = false }) {
          Text("Got it", color = colors.brandOliveText, fontWeight = FontWeight.Bold)
        }
      },
    )
  }

  if (showCheckoutSheet) {
    CheckoutPaymentBottomSheet(
      totalPayable = pricing.totalPayable,
      addressStreet = uiState.selectedAddress.street,
      onConfirmOrder = { paymentMethod ->
        showCheckoutSheet = false
        onPlaceOrder(paymentMethod)
      },
      onDismiss = { showCheckoutSheet = false },
    )
  }
}

@Composable
private fun CartTopBar(
  addressLabel: String,
  isDarkTheme: Boolean,
  onAddressClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    color = colors.background.copy(alpha = 0.96f),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column {
      Row(
        modifier =
          Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(60.dp)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.weight(1f),
        ) {
          PizzabiLogoBadge(sizeDp = 32)
          Surface(
            onClick = onAddressClick,
            shape = RoundedCornerShape(50),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.weight(1f, fill = false),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Text(
                text = addressLabel,
                style = MaterialTheme.typography.labelMedium.copy(fontSize = 12.sp),
                color = colors.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false),
              )
              Icon(
                imageVector = Icons.Filled.ExpandMore,
                contentDescription = "Change delivery address",
                tint = colors.textSecondary,
                modifier = Modifier.size(16.dp),
              )
            }
          }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(onClick = onToggleTheme) {
            Icon(
              imageVector = if (isDarkTheme) Icons.Filled.DarkMode else Icons.Filled.LightMode,
              contentDescription = "Toggle theme",
              tint = colors.textSecondary,
            )
          }
          PizzabiProfileAvatar(onClick = onProfileClick)
        }
      }
      HorizontalDivider(color = colors.borderSubtle)
    }
  }
}

@Composable
private fun CartItemCard(
  item: CartItem,
  onIncrease: () -> Unit,
  onDecrease: () -> Unit,
  onRemove: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(18.dp),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
    shadowElevation = 1.dp,
    modifier = modifier.fillMaxWidth().testTag("cart_item_${item.menuItemId}"),
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Box(
        modifier =
          Modifier
            .size(80.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(colors.background)
            .border(1.dp, colors.borderSubtle, RoundedCornerShape(14.dp))
      ) {
        PizzabiNetworkImage(
          imageUrl = item.imageUrl,
          fallbackResId = item.imageResId,
          contentDescription = item.name,
          modifier = Modifier.fillMaxSize(),
        )
        Box(
          modifier =
            Modifier
              .align(Alignment.BottomEnd)
              .padding(5.dp)
              .size(10.dp)
              .clip(CircleShape)
              .background(if (item.isVegetarian) colors.sage else colors.terracotta)
              .border(1.5.dp, colors.surface, CircleShape)
        )
      }

      Column(modifier = Modifier.weight(1f)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Top,
        ) {
          Text(
            text = item.name,
            style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp, fontWeight = FontWeight.Bold),
            color = colors.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f).padding(end = 6.dp),
          )
          Icon(
            imageVector = Icons.Filled.DeleteOutline,
            contentDescription = "Remove ${item.name}",
            tint = colors.textSecondary,
            modifier =
              Modifier
                .size(22.dp)
                .clip(CircleShape)
                .clickable(onClick = onRemove)
                .testTag("remove_cart_item_${item.menuItemId}"),
          )
        }

        Text(
          text = item.detailsSummary,
          style = MaterialTheme.typography.bodySmall,
          color = colors.textSecondary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        if (item.specialInstructions.isNotBlank()) {
          Text(
            text = "Note: ${item.specialInstructions}",
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
            color = colors.terracotta,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "$${"%.2f".format(item.unitPrice * item.quantity)}",
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, fontWeight = FontWeight.Bold),
            color = colors.textPrimary,
          )

          Surface(
            shape = RoundedCornerShape(50),
            color = colors.background,
            border = BorderStroke(1.dp, colors.borderSubtle),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 4.dp, vertical = 3.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Box(
                modifier =
                  Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onDecrease),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.Remove,
                  contentDescription = "Decrease quantity",
                  tint = colors.textSecondary,
                  modifier = Modifier.size(15.dp),
                )
              }
              Text(
                text = "${item.quantity}",
                style = MaterialTheme.typography.labelLarge,
                color = colors.textPrimary,
                modifier = Modifier.width(20.dp),
                textAlign = TextAlign.Center,
              )
              Box(
                modifier =
                  Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(colors.brandOlive)
                    .clickable(onClick = onIncrease),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.Add,
                  contentDescription = "Increase quantity",
                  tint = Color.White,
                  modifier = Modifier.size(15.dp),
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun PairingSuggestionCard(
  pairing: PairingItem,
  onQuickAdd: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(18.dp),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
    modifier = Modifier.width(225.dp),
  ) {
    Row(
      modifier = Modifier.padding(10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = colors.background,
        border = BorderStroke(1.dp, colors.borderSubtle),
        modifier = Modifier.size(46.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = if (pairing.isBeverage) Icons.Filled.LocalBar else Icons.Filled.SoupKitchen,
            contentDescription = null,
            tint = if (pairing.isBeverage) colors.terracotta else colors.brass,
            modifier = Modifier.size(22.dp),
          )
        }
      }

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = pairing.name,
          style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
          color = colors.textPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Text(
          text = "+$${"%.2f".format(pairing.price)}",
          style = MaterialTheme.typography.bodySmall,
          color = colors.textSecondary,
        )
      }

      Surface(
        onClick = onQuickAdd,
        shape = CircleShape,
        color = colors.background,
        border = BorderStroke(1.dp, colors.borderSubtle),
        modifier = Modifier.size(34.dp).testTag("pairing_add_${pairing.id}"),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Add ${pairing.name}",
            tint = colors.brandOliveText,
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun EmptyCartStateCard(
  onExploreMenu: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(22.dp),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
    modifier = modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(32.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Box(
        modifier =
          Modifier
            .size(60.dp)
            .clip(CircleShape)
            .background(colors.brandOliveSoft),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Filled.LocalPizza,
          contentDescription = null,
          tint = colors.brandOliveText,
          modifier = Modifier.size(32.dp),
        )
      }
      Text(
        text = "Your cart feels lonely",
        style = MaterialTheme.typography.titleMedium,
        color = colors.textPrimary,
      )
      Text(
        text = "Explore our artisanal wood-fired pies and pairings ready to bake for you!",
        style = MaterialTheme.typography.bodyMedium,
        color = colors.textSecondary,
        textAlign = TextAlign.Center,
      )
      Button(
        onClick = onExploreMenu,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
      ) {
        Text("Explore Artisanal Menu", color = Color.White, fontWeight = FontWeight.Bold)
      }
    }
  }
}

@Composable
private fun SummaryPriceRow(label: String, value: String) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(text = label, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
      color = colors.textPrimary,
    )
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CheckoutPaymentBottomSheet(
  totalPayable: Double,
  addressStreet: String,
  onConfirmOrder: (String) -> Unit,
  onDismiss: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val methods = listOf("Razorpay", "Google Pay", "Visa •••• 4242")
  var selectedMethod by remember { mutableStateOf(methods.first()) }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    containerColor = colors.surface,
    contentColor = colors.textPrimary,
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Text("Confirm Artisanal Order", style = MaterialTheme.typography.headlineSmall)
      Text(
        text = "Delivering to $addressStreet • Est. 25–35 mins",
        style = MaterialTheme.typography.bodyMedium,
        color = colors.textSecondary,
      )

      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        methods.forEach { method ->
          val isSelected = method == selectedMethod
          Surface(
            onClick = { selectedMethod = method },
            shape = RoundedCornerShape(14.dp),
            color = if (isSelected) colors.brandOliveSoft else colors.surfaceContainer,
            border =
              BorderStroke(
                width = if (isSelected) 1.5.dp else 1.dp,
                color = if (isSelected) colors.brandOliveText else colors.borderSubtle,
              ),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.CreditCard,
                  contentDescription = null,
                  tint = colors.brandOliveText,
                )
                Text(method, style = MaterialTheme.typography.titleSmall)
              }
              RadioButton(
                selected = isSelected,
                onClick = { selectedMethod = method },
                colors = RadioButtonDefaults.colors(selectedColor = colors.brandOliveText),
              )
            }
          }
        }
      }

      Button(
        onClick = { onConfirmOrder(selectedMethod) },
        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("confirm_pay_order_button"),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
      ) {
        Icon(
          imageVector = Icons.Filled.Check,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "Pay $${"%.2f".format(totalPayable)} & Fire Oven",
          color = Color.White,
          fontWeight = FontWeight.Bold,
        )
      }
    }
  }
}
