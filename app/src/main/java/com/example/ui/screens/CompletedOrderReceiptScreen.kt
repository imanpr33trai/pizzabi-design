package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.TrackedOrder
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.DeepOliveBrand
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CompletedOrderReceiptScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onSelectRating: (Int) -> Unit,
  onToggleFeedbackTag: (String) -> Unit,
  onComplimentChange: (String) -> Unit,
  onSubmitFeedback: () -> Unit,
  onReorderFeast: (TrackedOrder) -> Unit,
  onBackToMenu: () -> Unit,
  onShowToast: (String) -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val order =
    uiState.pastOrders.firstOrNull {
      it.orderNumber == uiState.selectedReceiptOrderNumber && !it.isCancelled
    } ?: uiState.pastOrders.firstOrNull { !it.isCancelled } ?: uiState.activeOrder

  val feedback = uiState.receiptFeedback
  val feedbackTags =
    listOf(
      "Piping Hot",
      "Crispy Leopard Crust",
      "Generous Toppings",
      "Polite Courier",
      "Zero Steam Box",
    )

  Scaffold(
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "Receipt • ${order.orderNumber}",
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
            onClick = { onReorderFeast(order) },
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("receipt_reorder_cta"),
          ) {
            Icon(
              imageVector = Icons.Filled.Replay,
              contentDescription = null,
              tint = colors.onTerracotta,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Reorder This Exact Feast ($${"%.2f".format(order.totalPaid)})",
              color = colors.onTerracotta,
              fontWeight = FontWeight.Bold,
              fontSize = 14.sp,
            )
          }

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            OutlinedButton(
              onClick = { onShowToast("Saved PDF Invoice #INV-2026-8821") },
              shape = RoundedCornerShape(50),
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.weight(1f).height(46.dp).testTag("receipt_pdf_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.Download,
                contentDescription = null,
                tint = colors.textPrimary,
                modifier = Modifier.size(15.dp),
              )
              Spacer(modifier = Modifier.width(5.dp))
              Text("PDF Invoice", color = colors.textPrimary, fontSize = 12.sp)
            }
            OutlinedButton(
              onClick = { onShowToast("Shared feast receipt for ${order.orderNumber}!") },
              shape = RoundedCornerShape(50),
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.weight(1f).height(46.dp).testTag("receipt_share_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.Share,
                contentDescription = null,
                tint = colors.brandOliveText,
                modifier = Modifier.size(15.dp),
              )
              Spacer(modifier = Modifier.width(5.dp))
              Text("Share Feast", color = colors.brandOliveText, fontSize = 12.sp)
            }
            TextButton(
              onClick = onBackToMenu,
              modifier = Modifier.height(46.dp).testTag("receipt_back_menu_btn"),
            ) {
              Text("Menu", color = colors.terracotta, fontWeight = FontWeight.Bold)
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
        // Delivered Hot & Crispy Hero
        item {
          Surface(
            shape = RoundedCornerShape(22.dp),
            color = if (colors.isDark) colors.surfaceContainer else DeepOliveBrand,
            border = if (colors.isDark) BorderStroke(1.dp, colors.brass.copy(alpha = 0.28f)) else null,
            shadowElevation = 4.dp,
            modifier = Modifier.fillMaxWidth(),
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
                Surface(
                  shape = RoundedCornerShape(50),
                  color = if (colors.isDark) colors.sageSoft else colors.sage,
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.LocalFireDepartment,
                      contentDescription = null,
                      tint = if (colors.isDark) colors.sage else Color.White,
                      modifier = Modifier.size(14.dp),
                    )
                    Text(
                      text = "DELIVERED HOT & CRISPY",
                      style = MaterialTheme.typography.labelSmall,
                      color = if (colors.isDark) colors.sage else Color.White,
                    )
                  }
                }
                Text(
                  text = order.deliveryWindowLabel,
                  style = MaterialTheme.typography.labelMedium,
                  color = colors.brass,
                )
              }

              Text(
                text = "Arrived at ${order.deliveryWindowLabel} in 27 mins",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = if (colors.isDark) colors.textPrimary else Color.White,
              )
              Text(
                text = order.heroHeadline,
                style = MaterialTheme.typography.bodyMedium,
                color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
              )

              // Marco V. 148°F Thermal Vault Telemetry Bar
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (colors.isDark) colors.surfaceLow else Color.White.copy(alpha = 0.12f),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Thermostat,
                      contentDescription = null,
                      tint = colors.brass,
                      modifier = Modifier.size(18.dp),
                    )
                    Column {
                      Text(
                        text = "${order.courierName} • Thermal Vault",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = if (colors.isDark) colors.textPrimary else Color.White,
                      )
                      Text(
                        text = "Box temp at handoff: 148°F",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
                      )
                    }
                  }
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Timer,
                      contentDescription = null,
                      tint = colors.brass,
                      modifier = Modifier.size(14.dp),
                    )
                    Text(
                      text = "27m",
                      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                      color = colors.brass,
                    )
                  }
                }
              }
            }
          }
        }

        // Interactive Wood-Fired Feedback Card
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
                Column {
                  Text(
                    text = "Wood-Fired Feedback",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = colors.textPrimary,
                  )
                  Text(
                    text = "Earn +25 Hearth Embers for rating your bake",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                }
                if (feedback.isSubmitted) {
                  Surface(shape = RoundedCornerShape(50), color = colors.sageSoft) {
                    Text(
                      text = "SUBMITTED",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.sage,
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    )
                  }
                }
              }

              // 5-Star Selector
              Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                (1..5).forEach { star ->
                  val filled = star <= feedback.rating
                  IconButton(
                    onClick = { onSelectRating(star) },
                    modifier = Modifier.testTag("receipt_star_$star"),
                  ) {
                    Icon(
                      imageVector =
                        if (filled) Icons.Filled.Star else Icons.Outlined.StarOutline,
                      contentDescription = "$star stars",
                      tint = if (filled) colors.brass else colors.textSecondary,
                      modifier = Modifier.size(30.dp),
                    )
                  }
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = "${feedback.rating}.0 / 5.0",
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
              }

              // Toggleable Feedback Tags
              FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                feedbackTags.forEach { tag ->
                  val selected = tag in feedback.selectedTags
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = if (selected) colors.brandOliveSoft else colors.surfaceContainer,
                    border =
                      BorderStroke(
                        1.dp,
                        if (selected) colors.brandOliveText else colors.borderSubtle,
                      ),
                    modifier =
                      Modifier
                        .clickable { onToggleFeedbackTag(tag) }
                        .testTag("receipt_tag_$tag"),
                  ) {
                    Text(
                      text = tag,
                      style = MaterialTheme.typography.labelMedium,
                      color = if (selected) colors.brandOliveText else colors.textSecondary,
                      modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                    )
                  }
                }
              }

              OutlinedTextField(
                value = feedback.complimentText,
                onValueChange = onComplimentChange,
                label = { Text("Compliments to the Oven Master") },
                placeholder = { Text("e.g., Leopard char on the pepperoni was perfection!") },
                minLines = 2,
                maxLines = 3,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().testTag("receipt_compliment_input"),
              )

              Button(
                onClick = onSubmitFeedback,
                shape = RoundedCornerShape(50),
                colors =
                  ButtonDefaults.buttonColors(
                    containerColor = if (colors.isDark) colors.terracotta else colors.brandOlive
                  ),
                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("receipt_submit_feedback"),
              ) {
                Text(
                  text = if (feedback.isSubmitted) "Update Feedback" else "Send Compliments (+25 Embers)",
                  color = if (colors.isDark) colors.onTerracotta else Color.White,
                  fontWeight = FontWeight.Bold,
                )
              }
            }
          }
        }

        // Digital Tax Invoice
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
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
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.ReceiptLong,
                    contentDescription = null,
                    tint = colors.brandOliveText,
                  )
                  Column {
                    Text(
                      text = "Digital Tax Invoice",
                      style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                      color = colors.textPrimary,
                    )
                    Text(
                      text = "#INV-2026-8821 • ${order.placedAtLabel}",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                }
              }

              HorizontalDivider(color = colors.borderSubtle)

              order.items.forEach { item ->
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = "${item.quantity}x ${item.name}",
                      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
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
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = colors.textPrimary,
                  )
                }
              }

              HorizontalDivider(color = colors.borderSubtle)

              InvoiceMetricRow("Subtotal", "$${"%.2f".format(order.subtotal)}")
              if (order.promoDiscount > 0) {
                InvoiceMetricRow(
                  "Promo Savings (PIZZABI20)",
                  "-$${"%.2f".format(order.promoDiscount)}",
                  highlight = colors.sage,
                )
              }
              InvoiceMetricRow("GST / VAT (8%)", "$${"%.2f".format(order.tax)}")
              InvoiceMetricRow("Thermal Delivery", "FREE", highlight = colors.sage)

              HorizontalDivider(color = colors.borderSubtle)

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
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
                modifier = Modifier.fillMaxWidth(),
              ) {
                Column(
                  modifier = Modifier.padding(12.dp),
                  verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                  Text(
                    text = "Pizzabi Artisanal Hearth Kitchens Pvt. Ltd.",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = colors.textPrimary,
                  )
                  Text(
                    text = "GSTIN: 27AAACP0192K1Z9  •  FSSAI Lic: 11518018000492",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textSecondary,
                  )
                }
              }
            }
          }
        }

        item { Spacer(modifier = Modifier.height(10.dp)) }
      }
    }
  }
}

@Composable
private fun InvoiceMetricRow(label: String, value: String, highlight: Color? = null) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(text = label, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
    Text(
      text = value,
      style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
      color = highlight ?: colors.textPrimary,
    )
  }
}
