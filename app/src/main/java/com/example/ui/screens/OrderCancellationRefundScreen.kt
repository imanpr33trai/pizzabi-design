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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.VerifiedUser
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.DeepOliveBrand
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun OrderCancellationRefundScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onBrowseMenu: () -> Unit,
  onReturnToOrdersHub: () -> Unit,
  onShowToast: (String) -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val clipboardManager = LocalClipboardManager.current
  val cancelledOrder =
    uiState.pastOrders.firstOrNull {
      it.orderNumber == uiState.selectedCancelledOrderNumber || it.isCancelled
    } ?: uiState.pastOrders.last()

  val rfndRef = cancelledOrder.refundReference.ifEmpty { "rfnd_91823910" }
  var showConciergeDialog by remember { mutableStateOf(false) }

  Scaffold(
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "Refund • ${cancelledOrder.orderNumber}",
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
            onClick = onBrowseMenu,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("refund_browse_menu_btn"),
          ) {
            Icon(
              imageVector = Icons.Filled.RestaurantMenu,
              contentDescription = null,
              tint = colors.onTerracotta,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Browse Wood-Fired Menu", color = colors.onTerracotta, fontWeight = FontWeight.Bold)
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            OutlinedButton(
              onClick = { showConciergeDialog = true },
              shape = RoundedCornerShape(50),
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.weight(1f).height(48.dp).testTag("refund_concierge_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.SupportAgent,
                contentDescription = null,
                tint = colors.brandOliveText,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Concierge",
                color = colors.textPrimary,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
              )
            }
            OutlinedButton(
              onClick = onReturnToOrdersHub,
              shape = RoundedCornerShape(50),
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.weight(1f).height(48.dp).testTag("refund_orders_hub_btn"),
            ) {
              Text(
                text = "Orders Hub",
                color = colors.textPrimary,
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
        // Cancellation Confirmed Hero
        item {
          Surface(
            shape = RoundedCornerShape(22.dp),
            color = if (colors.isDark) colors.surfaceContainer else DeepOliveBrand,
            border = if (colors.isDark) BorderStroke(1.dp, colors.sage.copy(alpha = 0.3f)) else null,
            shadowElevation = 4.dp,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(20.dp),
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
                  Text(
                    text = "CANCELLATION CONFIRMED",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (colors.isDark) colors.sage else Color.White,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                  )
                }
                Text(
                  text = cancelledOrder.orderNumber,
                  style = MaterialTheme.typography.labelMedium,
                  color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
                )
              }

              Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Text(
                  text = "$${"%.2f".format(cancelledOrder.totalPaid)}",
                  style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.ExtraBold),
                  color = if (colors.isDark) colors.textPrimary else Color.White,
                )
                Surface(
                  shape = RoundedCornerShape(8.dp),
                  color = if (colors.isDark) colors.sageSoft else colors.brass.copy(alpha = 0.22f),
                  modifier = Modifier.padding(bottom = 4.dp),
                ) {
                  Text(
                    text = "100% REIMBURSED",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (colors.isDark) colors.sage else colors.brass,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  )
                }
              }

              Text(
                text =
                  "Full refund issued to ${cancelledOrder.paymentMethod}. Zero cancellation penalty under the Pizzabi Fair Hearth Guarantee.",
                style = MaterialTheme.typography.bodyMedium,
                color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
              )
            }
          }
        }

        // Live Refund Journey 3-step timeline
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = "Live Refund Journey",
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
                Surface(shape = RoundedCornerShape(50), color = colors.sageSoft) {
                  Text(
                    text = "SETTLED",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.sage,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                  )
                }
              }

              RefundJourneyStep(
                stepTitle = "1. Order Voided in Kitchen",
                timeLabel = cancelledOrder.deliveryWindowLabel,
                subtitle = "Dough station notified prior to wood-fired stretch.",
              )
              RefundJourneyStep(
                stepTitle = "2. Razorpay Refund Triggered",
                timeLabel = "+1 min",
                subtitle = "Instant gateway reversal reference: $rfndRef",
              )
              RefundJourneyStep(
                stepTitle = "3. Credited to ${cancelledOrder.paymentMethod}",
                timeLabel = "Complete",
                subtitle = "Settled directly back to alex@okaxis UPI vault.",
              )

              Surface(
                shape = RoundedCornerShape(12.dp),
                color = colors.surfaceContainer,
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Column {
                    Text(
                      text = "Razorpay Refund ID",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.textSecondary,
                    )
                    Text(
                      text = rfndRef,
                      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                      color = colors.textPrimary,
                    )
                  }
                  IconButton(
                    onClick = {
                      clipboardManager.setText(AnnotatedString(rfndRef))
                      onShowToast("Copied $rfndRef")
                    }
                  ) {
                    Icon(
                      imageVector = Icons.Filled.ContentCopy,
                      contentDescription = "Copy Refund ID",
                      tint = colors.brandOliveText,
                      modifier = Modifier.size(18.dp),
                    )
                  }
                }
              }
            }
          }
        }

        // Razorpay Breakdown + Cancellation Log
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
              Text(
                text = "Refund & Cancellation Log",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = colors.textPrimary,
              )
              RefundRow("Order Placed", cancelledOrder.placedAtLabel)
              RefundRow(
                "Reason Logged",
                cancelledOrder.cancellationReason.ifEmpty {
                  "Cancelled prior to dough stretching"
                },
              )
              HorizontalDivider(color = colors.borderSubtle)
              RefundRow("Original Subtotal", "$${"%.2f".format(cancelledOrder.subtotal)}")
              if (cancelledOrder.promoDiscount > 0) {
                RefundRow("Promo Applied (PIZZABI20)", "-$${"%.2f".format(cancelledOrder.promoDiscount)}")
              }
              RefundRow("Tax Reversed", "$${"%.2f".format(cancelledOrder.tax)}")
              RefundRow("Cancellation Fee", "$0.00 (Waived)", highlight = colors.sage)
              HorizontalDivider(color = colors.borderSubtle)
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = "Net Reimbursed",
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
                Text(
                  text = "$${"%.2f".format(cancelledOrder.totalPaid)}",
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                  color = colors.sage,
                )
              }
            }
          }
        }

        // Pizzabi Fair Hearth Guarantee
        item {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = if (colors.isDark) colors.surfaceContainer else colors.brassSoft,
            border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              verticalAlignment = Alignment.Top,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.VerifiedUser,
                contentDescription = null,
                tint = if (colors.isDark) colors.brass else colors.terracotta,
                modifier = Modifier.size(22.dp),
              )
              Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                  text = "Pizzabi Fair Hearth Guarantee",
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
                Text(
                  text =
                    "If you cancel before our Pizzaiolo fires your sourdough into the 850°F brick deck, you always receive 100% instant reimbursement with zero fees.",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                )
              }
            }
          }
        }

        item { Spacer(modifier = Modifier.height(10.dp)) }
      }
    }
  }

  if (showConciergeDialog) {
    AlertDialog(
      onDismissRequest = { showConciergeDialog = false },
      title = { Text("Pizzabi Concierge Live Support") },
      text = {
        Text(
          "Your refund ($rfndRef) for ${cancelledOrder.orderNumber} is already verified settled. Would you like a priority ticket if your bank hasn't posted the SMS yet?"
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            showConciergeDialog = false
            onShowToast("Concierge ticket opened for $rfndRef")
          }
        ) {
          Text("Open Ticket")
        }
      },
      dismissButton = {
        TextButton(onClick = { showConciergeDialog = false }) { Text("Close") }
      },
    )
  }
}

@Composable
private fun RefundJourneyStep(stepTitle: String, timeLabel: String, subtitle: String) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.Top,
    horizontalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    Box(
      modifier = Modifier.size(28.dp).clip(CircleShape).background(colors.sageSoft),
      contentAlignment = Alignment.Center,
    ) {
      Icon(
        imageVector = Icons.Filled.CheckCircle,
        contentDescription = null,
        tint = colors.sage,
        modifier = Modifier.size(18.dp),
      )
    }
    Column(modifier = Modifier.weight(1f)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = stepTitle,
          style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
          color = colors.textPrimary,
        )
        Text(
          text = timeLabel,
          style = MaterialTheme.typography.labelSmall,
          color = colors.sage,
        )
      }
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = colors.textSecondary,
      )
    }
  }
}

@Composable
private fun RefundRow(label: String, value: String, highlight: Color? = null) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodyMedium,
      color = colors.textSecondary,
      modifier = Modifier.weight(0.9f),
    )
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
      color = highlight ?: colors.textPrimary,
    )
  }
}
