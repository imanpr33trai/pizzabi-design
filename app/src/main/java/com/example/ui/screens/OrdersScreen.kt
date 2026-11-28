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
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.TrackedOrder
import com.example.ui.theme.DeepOliveBrand
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun OrdersScreen(
  uiState: PizzabiUiState,
  onOpenLiveTracking: () -> Unit,
  onReorder: (TrackedOrder) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val active = uiState.activeOrder

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 640.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        Column {
          Text(
            text = "Your Orders",
            style = MaterialTheme.typography.headlineMedium,
            color = colors.textPrimary,
          )
          Text(
            text = "Live brick-oven status and artisanal order history",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
          )
        }
      }

      // Active Live Order Card
      item {
        Surface(
          onClick = onOpenLiveTracking,
          shape = RoundedCornerShape(22.dp),
          color = DeepOliveBrand,
          shadowElevation = 4.dp,
          modifier = Modifier.fillMaxWidth().testTag("active_order_card"),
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
                color = colors.terracotta,
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(14.dp),
                  )
                  Text(
                    text = active.statusBadge.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                  )
                }
              }
              Text(
                text = active.orderNumber,
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFFD8D4C8),
              )
            }

            Text(
              text = "Arriving ${active.etaWindow}",
              style = MaterialTheme.typography.headlineSmall,
              color = Color.White,
            )
            Text(
              text = active.items.joinToString(" • ") { "${it.quantity}x ${it.name}" },
              style = MaterialTheme.typography.bodyMedium,
              color = Color(0xFFD8D4C8),
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )

            Row(
              modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "Step ${active.currentStepIndex + 1} of 5 • $${"%.2f".format(active.totalPaid)}",
                style = MaterialTheme.typography.labelLarge,
                color = colors.brass,
              )
              Button(
                onClick = onOpenLiveTracking,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
              ) {
                Text("Track Live", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(15.dp),
                )
              }
            }
          }
        }
      }

      item {
        Text(
          text = "Past Orders",
          style = MaterialTheme.typography.titleLarge,
          color = colors.textPrimary,
          modifier = Modifier.padding(top = 6.dp),
        )
      }

      items(uiState.pastOrders, key = { it.orderNumber }) { pastOrder ->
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
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Box(
                  modifier =
                    Modifier
                      .size(36.dp)
                      .clip(CircleShape)
                      .background(colors.brandOliveSoft),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.ReceiptLong,
                    contentDescription = null,
                    tint = colors.brandOliveText,
                    modifier = Modifier.size(18.dp),
                  )
                }
                Column {
                  Text(
                    text = pastOrder.orderNumber,
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.textPrimary,
                  )
                  Text(
                    text = pastOrder.placedAtLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                }
              }

              Surface(
                shape = RoundedCornerShape(50),
                color = colors.sageSoft,
              ) {
                Text(
                  text = pastOrder.statusBadge,
                  style = MaterialTheme.typography.labelMedium,
                  color = colors.sage,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
            }

            HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.65f))

            pastOrder.items.forEach { item ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = "${item.quantity}x ${item.name}",
                  style = MaterialTheme.typography.bodyMedium,
                  color = colors.textPrimary,
                  modifier = Modifier.weight(1f),
                )
                Text(
                  text = "$${"%.2f".format(item.lineTotal)}",
                  style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                  color = colors.textPrimary,
                )
              }
            }

            Row(
              modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "Total Paid: $${"%.2f".format(pastOrder.totalPaid)}",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = colors.textPrimary,
              )
              OutlinedButton(
                onClick = { onReorder(pastOrder) },
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, colors.terracotta),
                modifier = Modifier.testTag("reorder_btn_${pastOrder.orderNumber}"),
              ) {
                Icon(
                  imageVector = Icons.Filled.Replay,
                  contentDescription = null,
                  tint = colors.terracotta,
                  modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Reorder", color = colors.terracotta, fontWeight = FontWeight.Bold)
              }
            }
          }
        }
      }
    }
  }
}
