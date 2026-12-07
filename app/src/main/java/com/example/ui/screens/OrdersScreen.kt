package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.model.OrdersDesignMode
import com.example.model.TrackedOrder
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.theme.DeepOliveBrand
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun OrdersScreen(
  uiState: PizzabiUiState,
  onOpenLiveTracking: () -> Unit,
  onReorder: (TrackedOrder) -> Unit,
  modifier: Modifier = Modifier,
  onOpenOrderDetails: () -> Unit = onOpenLiveTracking,
  onOpenCompletedReceipt: (String) -> Unit = {},
  onOpenCancellationRefund: (String) -> Unit = {},
  onBrowseMenu: () -> Unit = {},
  onQuickCravingTap: (String) -> Unit = {},
) {
  if (uiState.discovery.ordersDesignMode == OrdersDesignMode.CLASSIC_LIST) {
    ClassicOrdersListScreen(
      uiState = uiState,
      onOpenLiveTracking = onOpenLiveTracking,
      onOpenOrderDetails = onOpenOrderDetails,
      onOpenCompletedReceipt = onOpenCompletedReceipt,
      onOpenCancellationRefund = onOpenCancellationRefund,
      onReorder = onReorder,
      modifier = modifier,
    )
  } else {
    MyOrdersHubScreen(
      uiState = uiState,
      onOpenLiveTracking = onOpenLiveTracking,
      onOpenOrderDetails = onOpenOrderDetails,
      onOpenCompletedReceipt = onOpenCompletedReceipt,
      onOpenCancellationRefund = onOpenCancellationRefund,
      onReorder = onReorder,
      onBrowseMenu = onBrowseMenu,
      onQuickCravingTap = onQuickCravingTap,
      modifier = modifier,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MyOrdersHubScreen(
  uiState: PizzabiUiState,
  onOpenLiveTracking: () -> Unit,
  onOpenOrderDetails: () -> Unit,
  onOpenCompletedReceipt: (String) -> Unit,
  onOpenCancellationRefund: (String) -> Unit,
  onReorder: (TrackedOrder) -> Unit,
  onBrowseMenu: () -> Unit,
  onQuickCravingTap: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val active = uiState.activeOrder
  var selectedTabIndex by
    remember(uiState.appSettings.defaultOrderTab) {
      mutableStateOf(if (uiState.appSettings.defaultOrderTab == "Past Orders") 1 else 0)
    }

  val activeOrders = listOf(active).filterNot { it.isCancelled }
  val pastOrders = uiState.pastOrders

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
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = "My Orders Hub",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = colors.textPrimary,
          )
          Text(
            text = "Live brick-oven status, digital tax invoices & instant reorders",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
          )
        }
      }

      // Segmented Active / Past Orders Pill Tabs
      item {
        Surface(
          shape = RoundedCornerShape(50),
          color = colors.surfaceContainer,
          border = BorderStroke(1.dp, colors.borderSubtle),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(modifier = Modifier.padding(4.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            listOf(
              "Active (${activeOrders.size})",
              "Past Orders (${pastOrders.size})",
            ).forEachIndexed { idx, label ->
              val selected = selectedTabIndex == idx
              Surface(
                shape = RoundedCornerShape(50),
                color =
                  when {
                    selected && colors.isDark -> colors.surfaceElevated
                    selected -> colors.brandOlive
                    else -> Color.Transparent
                  },
                modifier =
                  Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(50))
                    .clickable { selectedTabIndex = idx }
                    .testTag("orders_hub_tab_$idx"),
              ) {
                Box(
                  modifier = Modifier.padding(vertical = 10.dp),
                  contentAlignment = Alignment.Center,
                ) {
                  Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color =
                      when {
                        selected && colors.isDark -> colors.textPrimary
                        selected -> Color.White
                        else -> colors.textSecondary
                      },
                  )
                }
              }
            }
          }
        }
      }

      if (selectedTabIndex == 0) {
        if (activeOrders.isNotEmpty()) {
          item {
            Surface(
              shape = RoundedCornerShape(22.dp),
              color = if (colors.isDark) colors.surfaceContainer else DeepOliveBrand,
              border = if (colors.isDark) BorderStroke(1.dp, colors.brass.copy(alpha = 0.25f)) else null,
              shadowElevation = 4.dp,
              modifier = Modifier.fillMaxWidth().testTag("active_order_card"),
            ) {
              Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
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
                        text = active.statusBadge.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.onTerracotta,
                      )
                    }
                  }
                  Text(
                    text = "${active.orderNumber} • $${"%.2f".format(active.totalPaid)}",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.brass,
                  )
                }

                // 4-step segmented progress bar
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  repeat(4) { stepIdx ->
                    val filled = stepIdx <= active.currentStepIndex.coerceAtMost(3)
                    Box(
                      modifier =
                        Modifier
                          .weight(1f)
                          .height(6.dp)
                          .clip(RoundedCornerShape(50))
                          .background(
                            if (filled) colors.terracotta
                            else if (colors.isDark) colors.surfaceLowest
                            else Color.White.copy(alpha = 0.2f)
                          )
                    )
                  }
                }

                Text(
                  text = "Arriving ${active.etaWindow}",
                  style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                  color = if (colors.isDark) colors.textPrimary else Color.White,
                )

                // Stacked item avatars + summary
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Box(modifier = Modifier.width(68.dp).height(34.dp)) {
                    val thumbs =
                      if (colors.isDark) {
                        listOf(
                          PizzabiCatalog.DARK_OD_PEPPERONI_URL to R.drawable.img_pizza_pepperoni_1795872895235,
                          PizzabiCatalog.DARK_OD_MARGHERITA_URL to R.drawable.img_pizza_margherita_1795872894103,
                          PizzabiCatalog.DARK_OD_KNOTS_URL to R.drawable.img_garlic_knots_1795872894878,
                        )
                      } else {
                        listOf(
                          PizzabiCatalog.PEPPERONI_URL to R.drawable.img_pizza_pepperoni_1795872895235,
                          PizzabiCatalog.MARGHERITA_URL to R.drawable.img_pizza_margherita_1795872894103,
                          PizzabiCatalog.GARLIC_KNOTS_URL to R.drawable.img_garlic_knots_1795872894878,
                        )
                      }
                    thumbs.forEachIndexed { idx, (url, resId) ->
                      PizzabiNetworkImage(
                        imageUrl = url,
                        fallbackResId = resId,
                        contentDescription = null,
                        modifier =
                          Modifier
                            .offset(x = (idx * 17).dp)
                            .size(34.dp)
                            .clip(CircleShape)
                            .border(
                              1.5.dp,
                              if (colors.isDark) colors.surfaceContainer else DeepOliveBrand,
                              CircleShape,
                            ),
                      )
                    }
                  }
                  Text(
                    text = active.items.joinToString(" • ") { "${it.quantity}x ${it.name}" },
                    style = MaterialTheme.typography.bodySmall,
                    color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                  )
                }

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Button(
                    onClick = onOpenLiveTracking,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
                    modifier = Modifier.weight(1f).height(46.dp).testTag("orders_hub_track_btn"),
                  ) {
                    Text(
                      text = "Track Oven & GPS",
                      color = colors.onTerracotta,
                      fontWeight = FontWeight.Bold,
                      fontSize = 13.sp,
                    )
                  }
                  OutlinedButton(
                    onClick = onOpenOrderDetails,
                    shape = RoundedCornerShape(50),
                    colors =
                      ButtonDefaults.outlinedButtonColors(
                        containerColor = if (colors.isDark) colors.surfaceElevated else Color.Transparent
                      ),
                    border =
                      BorderStroke(
                        1.dp,
                        if (colors.isDark) colors.borderSubtle else Color.White.copy(alpha = 0.45f),
                      ),
                    modifier = Modifier.height(46.dp).testTag("orders_hub_details_btn"),
                  ) {
                    Text(
                      text = "Order Details",
                      color = if (colors.isDark) colors.textPrimary else Color.White,
                      fontWeight = FontWeight.SemiBold,
                      fontSize = 12.sp,
                    )
                  }
                }
              }
            }
          }
        }

        item {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Recent History",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
              color = colors.textPrimary,
            )
            TextButton(onClick = { selectedTabIndex = 1 }) {
              Text("View all (${pastOrders.size})", color = colors.terracotta)
            }
          }
        }

        items(pastOrders.take(2), key = { it.orderNumber }) { order ->
          HubPastOrderCard(
            order = order,
            onCardClick = {
              if (order.isCancelled) onOpenCancellationRefund(order.orderNumber)
              else onOpenCompletedReceipt(order.orderNumber)
            },
            onReorder = { onReorder(order) },
          )
        }
      } else {
        items(pastOrders, key = { it.orderNumber }) { order ->
          HubPastOrderCard(
            order = order,
            onCardClick = {
              if (order.isCancelled) onOpenCancellationRefund(order.orderNumber)
              else onOpenCompletedReceipt(order.orderNumber)
            },
            onReorder = { onReorder(order) },
          )
        }
      }

      // Craving Another Bake Banner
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
              text = "Craving another bake?",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
              color = colors.textPrimary,
            )
            FlowRow(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              listOf(
                "Hot Honey" to "hot_honey_pepperoni",
                "Margherita" to "margherita",
                "Truffle Shiitake" to "wild_truffle_shiitake",
                "Tiramisu" to "tiramisu_al_forno",
              ).forEach { (label, itemId) ->
                Surface(
                  shape = RoundedCornerShape(50),
                  color = if (colors.isDark) colors.surfaceContainer else colors.brassSoft,
                  border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.45f)),
                  modifier =
                    Modifier
                      .clickable { onQuickCravingTap(itemId) }
                      .testTag("orders_craving_$itemId"),
                ) {
                  Text(
                    text = "+ $label",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = colors.textPrimary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                  )
                }
              }
            }
            Button(
              onClick = onBrowseMenu,
              shape = RoundedCornerShape(50),
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = if (colors.isDark) colors.surfaceElevated else colors.brandOlive
                ),
              border = if (colors.isDark) BorderStroke(1.dp, colors.borderSubtle) else null,
              modifier = Modifier.fillMaxWidth().height(48.dp).testTag("orders_hub_browse_menu"),
            ) {
              Icon(
                imageVector = Icons.Filled.RestaurantMenu,
                contentDescription = null,
                tint = if (colors.isDark) colors.textPrimary else Color.White,
                modifier = Modifier.size(17.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "Browse Wood-Fired Menu",
                color = if (colors.isDark) colors.textPrimary else Color.White,
                fontWeight = FontWeight.Bold,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun HubPastOrderCard(
  order: TrackedOrder,
  onCardClick: () -> Unit,
  onReorder: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val cardUrl =
    when {
      order.items.any { it.name.contains("Diavola", ignoreCase = true) } ->
        if (colors.isDark) PizzabiCatalog.DARK_ORDER_DIAVOLA_URL
        else PizzabiCatalog.DIAVOLA_ORDER_URL
      order.items.any { it.name.contains("Margherita", ignoreCase = true) } ->
        if (colors.isDark) PizzabiCatalog.DARK_ORDER_VERACE_URL
        else PizzabiCatalog.VERACE_ORDER_URL
      else ->
        if (colors.isDark) PizzabiCatalog.DARK_PROD_TRUFFLE_URL else PizzabiCatalog.TRUFFLE_URL
    }

  Surface(
    onClick = onCardClick,
    shape = RoundedCornerShape(20.dp),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
    modifier = Modifier.fillMaxWidth().testTag("hub_order_card_${order.orderNumber}"),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        PizzabiNetworkImage(
          imageUrl = cardUrl,
          fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
          contentDescription = order.orderNumber,
          modifier = Modifier.size(56.dp).clip(RoundedCornerShape(14.dp)),
        )
        Column(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text(
              text = order.orderNumber,
              style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
              color = colors.textPrimary,
            )
            if (!order.isCancelled) {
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
                    modifier = Modifier.size(11.dp),
                  )
                  Text("5.0", style = MaterialTheme.typography.labelSmall, color = colors.textPrimary)
                }
              }
            }
          }
          Text(
            text = order.placedAtLabel,
            style = MaterialTheme.typography.bodySmall,
            color = colors.textSecondary,
          )
        }
        Surface(
          shape = RoundedCornerShape(50),
          color = if (order.isCancelled) colors.terracottaSoft else colors.sageSoft,
        ) {
          Text(
            text = order.statusBadge,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = if (order.isCancelled) colors.terracotta else colors.sage,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
      }

      Text(
        text = order.items.joinToString(" • ") { "${it.quantity}x ${it.name}" },
        style = MaterialTheme.typography.bodySmall,
        color = colors.textSecondary,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )

      HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.65f))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column {
          Text(
            text =
              if (order.isCancelled) "Refunded: $${"%.2f".format(order.totalPaid)}"
              else "Total Paid: $${"%.2f".format(order.totalPaid)}",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = if (colors.isDark && !order.isCancelled) colors.brass else colors.textPrimary,
          )
          Text(
            text = if (order.isCancelled) "Tap for Refund Dossier" else "Tap for Tax Invoice & Rating",
            style = MaterialTheme.typography.labelSmall,
            color = colors.brandOliveText,
          )
        }

        OutlinedButton(
          onClick = onReorder,
          shape = RoundedCornerShape(50),
          border = BorderStroke(1.dp, colors.terracotta),
          modifier = Modifier.testTag("reorder_btn_${order.orderNumber}"),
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

@Composable
private fun ClassicOrdersListScreen(
  uiState: PizzabiUiState,
  onOpenLiveTracking: () -> Unit,
  onOpenOrderDetails: () -> Unit,
  onOpenCompletedReceipt: (String) -> Unit,
  onOpenCancellationRefund: (String) -> Unit,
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

      item {
        Surface(
          onClick = onOpenLiveTracking,
          shape = RoundedCornerShape(22.dp),
          color = if (colors.isDark) colors.surfaceContainer else DeepOliveBrand,
          border = if (colors.isDark) BorderStroke(1.dp, colors.brass.copy(alpha = 0.25f)) else null,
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
                    text = active.statusBadge.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.onTerracotta,
                  )
                }
              }
              Text(
                text = active.orderNumber,
                style = MaterialTheme.typography.labelMedium,
                color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
              )
            }

            Text(
              text = "Arriving ${active.etaWindow}",
              style = MaterialTheme.typography.headlineSmall,
              color = if (colors.isDark) colors.textPrimary else Color.White,
            )
            Text(
              text = active.items.joinToString(" • ") { "${it.quantity}x ${it.name}" },
              style = MaterialTheme.typography.bodyMedium,
              color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )

            Row(
              modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              TextButton(onClick = onOpenOrderDetails) {
                Text(
                  text = "View Dossier",
                  color = colors.brass,
                  fontWeight = FontWeight.Bold,
                )
              }
              Button(
                onClick = onOpenLiveTracking,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
              ) {
                Text(
                  text = "Track Live",
                  color = colors.onTerracotta,
                  fontWeight = FontWeight.Bold,
                  fontSize = 13.sp,
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                  contentDescription = null,
                  tint = colors.onTerracotta,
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
          onClick = {
            if (pastOrder.isCancelled) onOpenCancellationRefund(pastOrder.orderNumber)
            else onOpenCompletedReceipt(pastOrder.orderNumber)
          },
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
                color = if (pastOrder.isCancelled) colors.terracottaSoft else colors.sageSoft,
              ) {
                Text(
                  text = pastOrder.statusBadge,
                  style = MaterialTheme.typography.labelMedium,
                  color = if (pastOrder.isCancelled) colors.terracotta else colors.sage,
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
