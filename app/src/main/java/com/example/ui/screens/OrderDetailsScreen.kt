package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.DeepOliveBrand
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun OrderDetailsScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onTrackLiveOrder: () -> Unit,
  onCancelOrder: (String) -> Unit,
  onShowToast: (String) -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val order = uiState.activeOrder
  val clipboardManager = LocalClipboardManager.current

  var showCallDialog by remember { mutableStateOf(false) }
  var showChatDialog by remember { mutableStateOf(false) }
  var showInvoiceDialog by remember { mutableStateOf(false) }
  var showCancelHelpDialog by remember { mutableStateOf(false) }

  Scaffold(
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "Order ${order.orderNumber}",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )
    },
    bottomBar = {
      Surface(
        color = colors.surface.copy(alpha = 0.97f),
        shadowElevation = 8.dp,
        border = BorderStroke(1.dp, colors.borderSubtle),
      ) {
        Column(
          modifier =
            Modifier
              .fillMaxWidth()
              .navigationBarsPadding()
              .padding(horizontal = 16.dp, vertical = 12.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Button(
            onClick = onTrackLiveOrder,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("order_details_track_cta"),
          ) {
            Icon(
              imageVector = Icons.Filled.GpsFixed,
              contentDescription = null,
              tint = colors.onTerracotta,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Track Live Order",
              color = colors.onTerracotta,
              fontWeight = FontWeight.Bold,
              fontSize = 15.sp,
            )
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            OutlinedButton(
              onClick = { showInvoiceDialog = true },
              shape = RoundedCornerShape(50),
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.weight(1f).height(48.dp).testTag("order_details_invoice_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.Download,
                contentDescription = null,
                tint = colors.textPrimary,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Tax Invoice",
                color = colors.textPrimary,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
              )
            }
            OutlinedButton(
              onClick = { showCancelHelpDialog = true },
              shape = RoundedCornerShape(50),
              border = BorderStroke(1.dp, colors.terracotta.copy(alpha = 0.45f)),
              modifier = Modifier.weight(1f).height(48.dp).testTag("order_details_help_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.SupportAgent,
                contentDescription = null,
                tint = colors.terracotta,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Help / Cancel",
                color = colors.terracotta,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
              )
            }
          }
        }
      }
    },
  ) { innerPadding ->
    Box(
      modifier = Modifier.fillMaxSize().padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier = Modifier.fillMaxSize().widthIn(max = 640.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        // Order Status & Dossier Hero
        item {
          Surface(
            shape = RoundedCornerShape(22.dp),
            color = if (colors.isDark) colors.surfaceContainer else DeepOliveBrand,
            border = if (colors.isDark) BorderStroke(1.dp, colors.brass.copy(alpha = 0.25f)) else null,
            shadowElevation = 4.dp,
            modifier = Modifier.fillMaxWidth().testTag("order_details_hero_card"),
          ) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Surface(shape = RoundedCornerShape(50), color = colors.terracotta) {
                  Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.LocalFireDepartment,
                      contentDescription = null,
                      tint = colors.onTerracotta,
                      modifier = Modifier.size(14.dp),
                    )
                    Text(
                      text = order.statusBadge.uppercase(),
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.onTerracotta,
                    )
                  }
                }
                Text(
                  text = "Placed ${order.placedAtLabel}",
                  style = MaterialTheme.typography.labelMedium,
                  color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
                )
              }

              Text(
                text = "Arriving ${order.etaWindow}",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = if (colors.isDark) colors.textPrimary else Color.White,
              )
              Text(
                text = order.heroHeadline,
                style = MaterialTheme.typography.bodyMedium,
                color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
              )

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = if (colors.isDark) colors.surfaceLow else Color.White.copy(alpha = 0.12f),
                ) {
                  Text(
                    text = "Oven #02 • 850°F Oak Deck",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.brass,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                  )
                }
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = if (colors.isDark) colors.surfaceLow else Color.White.copy(alpha = 0.12f),
                ) {
                  Text(
                    text = order.etaDetail,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (colors.isDark) colors.textPrimary else Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                  )
                }
              }
            }
          }
        }

        // Courier & Delivery Location Card
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                PizzabiNetworkImage(
                  imageUrl =
                    if (colors.isDark) PizzabiCatalog.DARK_OD_COURIER_MARCO_URL
                    else PizzabiCatalog.COURIER_MARCO_DOSSIER_URL,
                  fallbackResId = R.drawable.pizzabi_launcher_fg_1795872892895,
                  contentDescription = order.courierName,
                  modifier =
                    Modifier
                      .size(54.dp)
                      .clip(CircleShape)
                      .border(1.5.dp, colors.brass.copy(alpha = 0.6f), CircleShape),
                )
                Column(modifier = Modifier.weight(1f)) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Text(
                      text = order.courierName,
                      style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                      color = colors.textPrimary,
                    )
                    Surface(shape = RoundedCornerShape(50), color = colors.brassSoft) {
                      Row(
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp),
                      ) {
                        Icon(
                          imageVector = Icons.Filled.Star,
                          contentDescription = null,
                          tint = colors.brass,
                          modifier = Modifier.size(12.dp),
                        )
                        Text(
                          text = "${order.courierRating}",
                          style = MaterialTheme.typography.labelSmall,
                          color = colors.textPrimary,
                        )
                      }
                    }
                  }
                  Text(
                    text = order.courierVehicle,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                }
                IconButton(
                  onClick = { showCallDialog = true },
                  modifier = Modifier.testTag("order_details_call_courier"),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Call,
                    contentDescription = "Call Courier",
                    tint = colors.brandOliveText,
                  )
                }
                IconButton(
                  onClick = { showChatDialog = true },
                  modifier = Modifier.testTag("order_details_chat_courier"),
                ) {
                  Icon(
                    imageVector = Icons.AutoMirrored.Filled.Chat,
                    contentDescription = "Chat with Courier",
                    tint = colors.terracotta,
                  )
                }
              }

              HorizontalDivider(color = colors.borderSubtle)

              Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.LocationOn,
                  contentDescription = null,
                  tint = colors.terracotta,
                  modifier = Modifier.size(20.dp),
                )
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = "Delivering to ${uiState.selectedAddress.label}",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = colors.textPrimary,
                  )
                  Text(
                    text = order.address,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textPrimary,
                  )
                  Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = colors.surfaceContainer,
                    modifier = Modifier.padding(top = 6.dp).fillMaxWidth(),
                  ) {
                    Text(
                      text = "Gate Note: ${order.deliveryNote}",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    )
                  }
                }
              }
            }
          }
        }

        // Artisan Selection List
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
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
                  text = "Artisan Selection (${order.items.size})",
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
                Surface(shape = RoundedCornerShape(50), color = colors.sageSoft) {
                  Text(
                    text = "WOOD-FIRED",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.sage,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  )
                }
              }

              order.items.forEachIndexed { idx, item ->
                if (idx > 0) HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.6f))
                val matchedImage =
                  PizzabiCatalog.menuItems.firstOrNull {
                    it.name.equals(item.name, ignoreCase = true) ||
                      item.name.contains("Knots", ignoreCase = true) &&
                        it.id == "garlic_herb_knots"
                  }
                val itemImageUrl =
                  if (colors.isDark) {
                    when {
                      item.name.contains("Pepperoni", ignoreCase = true) ->
                        PizzabiCatalog.DARK_OD_PEPPERONI_URL
                      item.name.contains("Margherita", ignoreCase = true) ->
                        PizzabiCatalog.DARK_OD_MARGHERITA_URL
                      item.name.contains("Knots", ignoreCase = true) ->
                        PizzabiCatalog.DARK_OD_KNOTS_URL
                      matchedImage != null ->
                        PizzabiCatalog.resolveMenuItemImage(matchedImage, true)
                      else -> PizzabiCatalog.DARK_OD_PEPPERONI_URL
                    }
                  } else {
                    matchedImage?.imageUrl ?: PizzabiCatalog.PEPPERONI_URL
                  }
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  PizzabiNetworkImage(
                    imageUrl = itemImageUrl,
                    fallbackResId =
                      matchedImage?.imageResId ?: R.drawable.img_pizza_pepperoni_1795872895235,
                    contentDescription = item.name,
                    modifier = Modifier.size(56.dp).clip(RoundedCornerShape(12.dp)),
                  )
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = "${item.quantity}x ${item.name}",
                      style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                      color = colors.textPrimary,
                    )
                    Text(
                      text = item.details,
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                  Text(
                    text = "$${"%.2f".format(item.lineTotal)}",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = colors.textPrimary,
                  )
                }
              }

              // Chef's Hearth Instructions
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (colors.isDark) colors.surfaceContainer else colors.brassSoft,
                border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier = Modifier.padding(12.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Restaurant,
                    contentDescription = null,
                    tint = if (colors.isDark) colors.brass else colors.terracotta,
                    modifier = Modifier.size(18.dp),
                  )
                  Column {
                    Text(
                      text = "Chef's Hearth Instructions",
                      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                      color = colors.textPrimary,
                    )
                    Text(
                      text = uiState.checkout.chefInstructions,
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                }
              }
            }
          }
        }

        // Payment Summary & Gateway Ref
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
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
                    imageVector = Icons.Filled.ReceiptLong,
                    contentDescription = null,
                    tint = colors.brandOliveText,
                    modifier = Modifier.size(18.dp),
                  )
                  Text(
                    text = "Payment Summary",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = colors.textPrimary,
                  )
                }
                Surface(shape = RoundedCornerShape(50), color = colors.sageSoft) {
                  Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Verified,
                      contentDescription = null,
                      tint = colors.sage,
                      modifier = Modifier.size(12.dp),
                    )
                    Text(
                      text = "PAID",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.sage,
                    )
                  }
                }
              }

              SummaryLineRow("Item Subtotal", "$${"%.2f".format(order.subtotal)}")
              if (order.promoDiscount > 0) {
                SummaryLineRow(
                  "Artisanal Promo (PIZZABI20)",
                  "-$${"%.2f".format(order.promoDiscount)}",
                  highlight = colors.sage,
                )
              }
              SummaryLineRow("Thermal Box Delivery", "FREE", highlight = colors.sage)
              SummaryLineRow("Hearth & GST Tax (8%)", "$${"%.2f".format(order.tax)}")
              HorizontalDivider(color = colors.borderSubtle, modifier = Modifier.padding(vertical = 4.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = "Total Paid (${order.paymentMethod})",
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
                Text(
                  text = "$${"%.2f".format(order.totalPaid)}",
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                  color = if (colors.isDark) colors.brass else colors.brandOliveText,
                )
              }

              Surface(
                shape = RoundedCornerShape(12.dp),
                color = colors.surfaceContainer,
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Column {
                    Text(
                      text = "Razorpay Gateway Reference",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.textSecondary,
                    )
                    Text(
                      text = uiState.checkout.lastPaymentReference,
                      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                      color = colors.textPrimary,
                    )
                  }
                  IconButton(
                    onClick = {
                      clipboardManager.setText(AnnotatedString(uiState.checkout.lastPaymentReference))
                      onShowToast("Copied ${uiState.checkout.lastPaymentReference}")
                    }
                  ) {
                    Icon(
                      imageVector = Icons.Filled.ContentCopy,
                      contentDescription = "Copy Payment Reference",
                      tint = colors.brandOliveText,
                      modifier = Modifier.size(18.dp),
                    )
                  }
                }
              }
            }
          }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
      }
    }
  }

  if (showCallDialog) {
    AlertDialog(
      onDismissRequest = { showCallDialog = false },
      title = { Text("Calling ${order.courierName}") },
      text = {
        Text(
          "Connecting masked courier line (+1 555-849-2010) while Marco preps thermal transport."
        )
      },
      confirmButton = {
        TextButton(onClick = { showCallDialog = false }) { Text("End Call") }
      },
    )
  }

  if (showChatDialog) {
    AlertDialog(
      onDismissRequest = { showChatDialog = false },
      title = { Text("Courier Chat • ${order.courierName}") },
      text = {
        Text("Marco: \"Standing by Oven #02! Your ${order.items.firstOrNull()?.name ?: "feast"} smells incredible. Will follow Gate Note #4902.\"")
      },
      confirmButton = {
        TextButton(
          onClick = {
            showChatDialog = false
            onShowToast("Sent quick thumbs-up to Marco")
          }
        ) {
          Text("Sounds great!")
        }
      },
    )
  }

  if (showInvoiceDialog) {
    AlertDialog(
      onDismissRequest = { showInvoiceDialog = false },
      title = { Text("PDF Tax Invoice • ${order.orderNumber}") },
      text = {
        Text(
          "Digital Invoice #INV-2026-89241\n" +
            "Subtotal: $${"%.2f".format(order.subtotal)}\n" +
            "Promo Savings: -$${"%.2f".format(order.promoDiscount)}\n" +
            "Taxes: $${"%.2f".format(order.tax)}\n" +
            "Total Paid: $${"%.2f".format(order.totalPaid)} (${uiState.checkout.lastPaymentReference})\n" +
            "GSTIN: 27AAACP0192K1Z9"
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            showInvoiceDialog = false
            onShowToast("Saved PDF Tax Invoice for ${order.orderNumber}")
          }
        ) {
          Text("Download PDF")
        }
      },
      dismissButton = {
        TextButton(onClick = { showInvoiceDialog = false }) { Text("Close") }
      },
    )
  }

  if (showCancelHelpDialog) {
    AlertDialog(
      onDismissRequest = { showCancelHelpDialog = false },
      title = { Text("Need Help with ${order.orderNumber}?") },
      text = {
        Text(
          "You can cancel before courier dispatch for a 100% instant refund to ${order.paymentMethod}."
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            showCancelHelpDialog = false
            onCancelOrder("Cancelled via Order Details before courier dispatch")
          }
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Filled.Cancel,
              contentDescription = null,
              tint = colors.terracotta,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text("Cancel & Refund", color = colors.terracotta, fontWeight = FontWeight.Bold)
          }
        }
      },
      dismissButton = {
        TextButton(
          onClick = {
            showCancelHelpDialog = false
            onShowToast("Kitchen Concierge ticket opened for ${order.orderNumber}")
          }
        ) {
          Text("Chat Concierge")
        }
      },
    )
  }
}

@Composable
private fun SummaryLineRow(label: String, value: String, highlight: Color? = null) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(text = label, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
      color = highlight ?: colors.textPrimary,
    )
  }
}
