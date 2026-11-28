package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.ElectricMoped
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.model.OrderStepStatus
import com.example.model.TrackedOrder
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors

@Composable
fun LiveOrderTrackingScreen(
  order: TrackedOrder,
  isDarkTheme: Boolean,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onAdvanceStep: () -> Unit,
  onUpdateDeliveryNote: (String) -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  var summaryExpanded by remember { mutableStateOf(false) }
  var showEditNoteDialog by remember { mutableStateOf(false) }
  var showCallDialog by remember { mutableStateOf(false) }
  var showChatSheet by remember { mutableStateOf(false) }
  var showHelpDialog by remember { mutableStateOf(false) }
  var showReceiptDialog by remember { mutableStateOf(false) }
  var showRulesDialog by remember { mutableStateOf(false) }

  val chevronRotation = if (summaryExpanded) 180f else 0f
  val timelineSteps = PizzabiCatalog.timelineForStep(order)

  val pulse = rememberInfiniteTransition(label = "live_badge_pulse")
  val pulseAlpha by
    pulse.animateFloat(
      initialValue = 0.4f,
      targetValue = 1f,
      animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse),
      label = "live_dot_alpha",
    )

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "Live Order Tracking",
        isDarkTheme = isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )
    },
  ) { innerPadding ->
    Box(
      modifier = Modifier.fillMaxSize().padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      Column(
        modifier =
          Modifier
            .fillMaxSize()
            .widthIn(max = 640.dp)
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
            .padding(bottom = 28.dp),
      ) {
        // 1. Live Status Hero Card
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = colors.surface,
          border = BorderStroke(1.dp, colors.borderSubtle),
          shadowElevation = 2.dp,
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
        ) {
          Box(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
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
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(8.dp)
                          .alpha(pulseAlpha)
                          .clip(CircleShape)
                          .background(Color.White)
                    )
                    Text(
                      text = order.statusBadge.uppercase(),
                      style = MaterialTheme.typography.labelSmall,
                      color = Color.White,
                    )
                  }
                }
                Text(
                  text = order.orderNumber,
                  style = MaterialTheme.typography.labelMedium,
                  color = colors.textSecondary,
                )
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = order.etaWindow,
                  style = MaterialTheme.typography.headlineMedium,
                  color = colors.textPrimary,
                )
                Surface(
                  shape = RoundedCornerShape(50),
                  color = colors.sage.copy(alpha = 0.14f),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Schedule,
                      contentDescription = null,
                      tint = colors.sage,
                      modifier = Modifier.size(14.dp),
                    )
                    Text(
                      text = "Customer Arrival",
                      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                      color = colors.sage,
                    )
                  }
                }
              }

              Text(
                text = order.etaDetail,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                color = colors.terracotta,
              )

              Text(
                text = order.heroHeadline,
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
                color = colors.textSecondary,
              )

              // Brick Oven Hero Photo Card
              Box(
                modifier =
                  Modifier
                    .fillMaxWidth()
                    .height(145.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .border(1.dp, colors.borderSubtle, RoundedCornerShape(14.dp))
              ) {
                PizzabiNetworkImage(
                  imageUrl = PizzabiCatalog.OVEN_LIVE_URL,
                  fallbackResId = R.drawable.img_pizza_pepperoni_1795872895235,
                  contentDescription = "Oak-fired Valrhona Brick Oven #02",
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
                              Color.Black.copy(alpha = 0.25f),
                              Color.Black.copy(alpha = 0.85f),
                            )
                        )
                      )
                      .padding(12.dp),
                  contentAlignment = Alignment.BottomStart,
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
                        imageVector = Icons.Filled.LocalFireDepartment,
                        contentDescription = null,
                        tint = Color(0xFFFCD34D),
                        modifier = Modifier.size(17.dp),
                      )
                      Text(
                        text = "Oak-fired Valrhona Brick Oven #02",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                      )
                    }
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = Color.White.copy(alpha = 0.20f),
                      border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f)),
                    ) {
                      Text(
                        text = "850°F Deck Heat active",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = Color(0xFFFDE68A),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                      )
                    }
                  }
                }
              }

              // Segmented Progress Bar
              val completedFraction = ((order.currentStepIndex) / 5f).coerceIn(0f, 1f)
              val activeSegmentFraction = (1f / 5f)
              Box(
                modifier =
                  Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50))
                    .background(colors.surfaceContainer)
              ) {
                Row(modifier = Modifier.fillMaxSize()) {
                  if (completedFraction > 0f) {
                    Box(
                      modifier =
                        Modifier
                          .fillMaxWidth(completedFraction)
                          .fillMaxHeight()
                          .background(if (colors.isDark) colors.sage else colors.brandOlive)
                    )
                  }
                  Box(
                    modifier =
                      Modifier
                        .fillMaxWidth(
                          (activeSegmentFraction / (1f - completedFraction).coerceAtLeast(0.1f))
                            .coerceIn(0f, 1f)
                        )
                        .fillMaxHeight()
                        .background(colors.terracotta)
                  )
                }
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = "Order Placed (${order.placedAtLabel})",
                  style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                  color = colors.textSecondary,
                )
                Text(
                  text = "Step ${order.currentStepIndex + 1} of 5",
                  style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                  color = colors.terracotta,
                )
                Text(
                  text = "Delivery (${order.deliveryWindowLabel})",
                  style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                  color = colors.textSecondary,
                )
              }
            }
          }
        }

        // 2. Order Timeline Section
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Order Timeline",
              style = MaterialTheme.typography.titleLarge,
              color = colors.textPrimary,
            )
            Surface(
              onClick = onAdvanceStep,
              shape = RoundedCornerShape(50),
              color = colors.surfaceContainer,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.testTag("advance_order_step_pill"),
            ) {
              Text(
                text = "Auto-updating • Next",
                style = MaterialTheme.typography.labelMedium,
                color = colors.textSecondary,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
              )
            }
          }

          Surface(
            shape = RoundedCornerShape(18.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
          ) {
            Column(
              modifier = Modifier.padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              timelineSteps.forEachIndexed { idx, step ->
                val status =
                  when {
                    idx < order.currentStepIndex -> OrderStepStatus.COMPLETED
                    idx == order.currentStepIndex -> OrderStepStatus.ACTIVE
                    else -> OrderStepStatus.PENDING
                  }
                OrderTimelineRow(step = step, status = status)
              }
            }
          }
        }

        // 3. Courier / Delivery Partner Card
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = colors.surface,
          border = BorderStroke(1.dp, colors.borderSubtle),
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
        ) {
          Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f),
              ) {
                Box(modifier = Modifier.size(48.dp)) {
                  PizzabiNetworkImage(
                    imageUrl = PizzabiCatalog.COURIER_MARCO_URL,
                    fallbackResId = R.drawable.pizzabi_launcher_fg_1795872892895,
                    contentDescription = order.courierName,
                    modifier =
                      Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .border(2.dp, colors.sage.copy(alpha = 0.4f), CircleShape),
                  )
                  Box(
                    modifier =
                      Modifier
                        .align(Alignment.BottomEnd)
                        .size(13.dp)
                        .clip(CircleShape)
                        .background(colors.sage)
                        .border(2.dp, colors.surface, CircleShape)
                  )
                }

                Column(modifier = Modifier.weight(1f)) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Text(
                      text = order.courierName,
                      style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp),
                      color = colors.textPrimary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                    Surface(
                      shape = RoundedCornerShape(6.dp),
                      color = colors.surfaceContainer,
                    ) {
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
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
              }

              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(
                  onClick = { showCallDialog = true },
                  shape = CircleShape,
                  color = colors.surfaceContainer,
                  border = BorderStroke(1.dp, colors.borderSubtle),
                  modifier = Modifier.size(48.dp).testTag("call_courier_button"),
                ) {
                  Box(contentAlignment = Alignment.Center) {
                    Icon(
                      imageVector = Icons.Filled.Phone,
                      contentDescription = "Call Marco",
                      tint = colors.textPrimary,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                }
                Surface(
                  onClick = { showChatSheet = true },
                  shape = CircleShape,
                  color = colors.terracotta,
                  modifier = Modifier.size(48.dp).testTag("chat_courier_button"),
                ) {
                  Box(contentAlignment = Alignment.Center) {
                    Icon(
                      imageVector = Icons.AutoMirrored.Filled.Chat,
                      contentDescription = "Message Marco",
                      tint = Color.White,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                }
              }
            }

            Surface(
              shape = RoundedCornerShape(12.dp),
              color = colors.surfaceContainer.copy(alpha = 0.7f),
              border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.6f)),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.ElectricMoped,
                  contentDescription = null,
                  tint = colors.sage,
                  modifier = Modifier.size(18.dp),
                )
                Text(
                  text = order.courierHint,
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                )
              }
            }
          }
        }

        // 4. Delivery Address Tile
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = colors.surface,
          border = BorderStroke(1.dp, colors.borderSubtle),
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top,
          ) {
            Box(
              modifier =
                Modifier
                  .size(40.dp)
                  .clip(CircleShape)
                  .background(colors.surfaceContainer)
                  .border(1.dp, colors.borderSubtle, CircleShape),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Home,
                contentDescription = null,
                tint = colors.terracotta,
                modifier = Modifier.size(20.dp),
              )
            }
            Column(modifier = Modifier.weight(1f)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = "DELIVERY ADDRESS",
                  style = MaterialTheme.typography.labelSmall,
                  color = colors.textSecondary,
                )
                Text(
                  text = "Add Note",
                  style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                  color = colors.terracotta,
                  modifier =
                    Modifier
                      .clip(RoundedCornerShape(6.dp))
                      .clickable { showEditNoteDialog = true }
                      .padding(horizontal = 6.dp, vertical = 2.dp)
                      .testTag("add_delivery_note_button"),
                )
              }
              Text(
                text = order.address,
                style = MaterialTheme.typography.titleSmall,
                color = colors.textPrimary,
              )
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = order.deliveryNote,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
              )
            }
          }
        }

        // 5. Interactive Accordion for Order Summary
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = colors.surface,
          border = BorderStroke(1.dp, colors.borderSubtle),
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
          Column {
            Row(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .clickable { summaryExpanded = !summaryExpanded }
                  .padding(14.dp)
                  .testTag("order_items_accordion"),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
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
                    imageVector = Icons.Filled.ReceiptLong,
                    contentDescription = null,
                    tint = colors.terracotta,
                    modifier = Modifier.size(20.dp),
                  )
                }
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = "Order Items (${order.items.sumOf { it.quantity }} items)",
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.textPrimary,
                  )
                  Text(
                    text = order.items.joinToString(", ") { it.name },
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
              }

              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Text(
                  text = "$${"%.2f".format(order.totalPaid)}",
                  style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                  color = colors.textPrimary,
                )
                Icon(
                  imageVector = Icons.Filled.ExpandMore,
                  contentDescription = "Expand order items",
                  tint = colors.textSecondary,
                  modifier = Modifier.rotate(chevronRotation),
                )
              }
            }

            AnimatedVisibility(visible = summaryExpanded) {
              Column(
                modifier =
                  Modifier
                    .fillMaxWidth()
                    .background(colors.surfaceContainer.copy(alpha = 0.5f))
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                HorizontalDivider(color = colors.borderSubtle)
                order.items.forEach { item ->
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(10.dp),
                      modifier = Modifier.weight(1f),
                    ) {
                      Surface(
                        shape = CircleShape,
                        color = colors.surface,
                        border = BorderStroke(1.dp, colors.borderSubtle),
                        modifier = Modifier.size(26.dp),
                      ) {
                        Box(contentAlignment = Alignment.Center) {
                          Text(
                            text = "${item.quantity}x",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.textPrimary,
                          )
                        }
                      }
                      Column(modifier = Modifier.weight(1f)) {
                        Text(
                          text = item.name,
                          style = MaterialTheme.typography.labelLarge,
                          color = colors.textPrimary,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                          text = item.details,
                          style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                          color = colors.textSecondary,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis,
                        )
                      }
                    }
                    Text(
                      text = "$${"%.2f".format(item.lineTotal)}",
                      style = MaterialTheme.typography.labelLarge,
                      color = colors.textPrimary,
                    )
                  }
                }
                HorizontalDivider(color = colors.borderSubtle)
                OrderReceiptLine("Subtotal", "$${"%.2f".format(order.subtotal)}")
                if (order.promoDiscount > 0) {
                  OrderReceiptLine(
                    "Artisan Crust Promo",
                    "-$${"%.2f".format(order.promoDiscount)}",
                    valueColor = colors.terracotta,
                  )
                }
                OrderReceiptLine(
                  "Wood-Fired Delivery",
                  if (order.deliveryFee == 0.0) "FREE" else "$${"%.2f".format(order.deliveryFee)}",
                  valueColor = colors.sage,
                )
                HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.65f))
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text(
                    text = "Total Paid via ${order.paymentMethod}",
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.textPrimary,
                  )
                  Text(
                    text = "$${"%.2f".format(order.totalPaid)}",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = colors.textPrimary,
                  )
                }
              }
            }
          }
        }

        // 6. Secondary Actions: Need Help & Receipt
        Row(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Surface(
            onClick = { showHelpDialog = true },
            shape = RoundedCornerShape(14.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.weight(1f).height(48.dp).testTag("need_help_button"),
          ) {
            Row(
              modifier = Modifier.fillMaxSize(),
              horizontalArrangement = Arrangement.Center,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.HelpOutline,
                contentDescription = null,
                tint = colors.textSecondary,
                modifier = Modifier.size(19.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text("Need Help", style = MaterialTheme.typography.titleSmall, color = colors.textPrimary)
            }
          }

          Surface(
            onClick = { showReceiptDialog = true },
            shape = RoundedCornerShape(14.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.weight(1f).height(48.dp).testTag("receipt_button"),
          ) {
            Row(
              modifier = Modifier.fillMaxSize(),
              horizontalArrangement = Arrangement.Center,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Filled.Download,
                contentDescription = null,
                tint = colors.textSecondary,
                modifier = Modifier.size(19.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text("Receipt", style = MaterialTheme.typography.titleSmall, color = colors.textPrimary)
            }
          }
        }

        // 7. Pizzabi Crust Guarantee Banner
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = colors.surfaceContainer,
          border = BorderStroke(1.dp, colors.borderSubtle),
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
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
                    .background(colors.brandOliveSoft),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.Celebration,
                  contentDescription = null,
                  tint = colors.brandOliveText,
                  modifier = Modifier.size(20.dp),
                )
              }
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "Pizzabi Crust Guarantee",
                  style = MaterialTheme.typography.titleSmall.copy(fontSize = 13.5.sp),
                  color = colors.textPrimary,
                )
                Text(
                  text = "Crispy on delivery or your next pie is on us.",
                  style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp),
                  color = colors.textSecondary,
                )
              }
            }

            Button(
              onClick = { showRulesDialog = true },
              shape = RoundedCornerShape(50),
              colors = ButtonDefaults.buttonColors(containerColor = colors.brandOlive),
              contentPadding = PaddingValues(horizontal = 18.dp),
              modifier = Modifier.height(44.dp).testTag("guarantee_rules_button"),
            ) {
              Text("Rules", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
          }
        }
      }
    }
  }

  if (showEditNoteDialog) {
    var noteText by remember(order.deliveryNote) { mutableStateOf(order.deliveryNote) }
    AlertDialog(
      onDismissRequest = { showEditNoteDialog = false },
      containerColor = colors.surface,
      title = { Text("Update Delivery Note", color = colors.textPrimary) },
      text = {
        OutlinedTextField(
          value = noteText,
          onValueChange = { if (it.length <= 140) noteText = it },
          label = { Text("Instructions for Marco") },
          minLines = 2,
          modifier = Modifier.fillMaxWidth(),
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            onUpdateDeliveryNote(noteText)
            showEditNoteDialog = false
          }
        ) {
          Text("Save Note", color = colors.terracotta, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showEditNoteDialog = false }) {
          Text("Cancel", color = colors.textSecondary)
        }
      },
    )
  }

  if (showCallDialog) {
    AlertDialog(
      onDismissRequest = { showCallDialog = false },
      containerColor = colors.surface,
      title = { Text("Call ${order.courierName}", color = colors.textPrimary) },
      text = {
        Text(
          "Masked bridge line ready for ${order.courierName} (${order.courierVehicle}). Your personal number remains private.",
          color = colors.textSecondary,
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            showCallDialog = false
            onShowToast("Connecting masked call with ${order.courierName}…")
          }
        ) {
          Text("Place Call", color = colors.terracotta, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showCallDialog = false }) {
          Text("Cancel", color = colors.textSecondary)
        }
      },
    )
  }

  if (showChatSheet) {
    CourierChatBottomSheet(
      courierName = order.courierName,
      onDismiss = { showChatSheet = false },
    )
  }

  if (showHelpDialog) {
    AlertDialog(
      onDismissRequest = { showHelpDialog = false },
      containerColor = colors.surface,
      title = { Text("Pizzabi Concierge Support", color = colors.textPrimary) },
      text = {
        Text(
          "Order ${order.orderNumber} is currently monitored by our kitchen lead. Need silverware, extra chili flakes, or an address adjustment?",
          color = colors.textSecondary,
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            showHelpDialog = false
            onShowToast("Kitchen concierge notified for ${order.orderNumber}")
          }
        ) {
          Text("Request Assistance", color = colors.terracotta, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showHelpDialog = false }) {
          Text("Close", color = colors.textSecondary)
        }
      },
    )
  }

  if (showReceiptDialog) {
    AlertDialog(
      onDismissRequest = { showReceiptDialog = false },
      containerColor = colors.surface,
      title = { Text("Receipt • ${order.orderNumber}", color = colors.textPrimary) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text("Paid via ${order.paymentMethod}", color = colors.textSecondary)
          HorizontalDivider(color = colors.borderSubtle)
          order.items.forEach {
            OrderReceiptLine("${it.quantity}x ${it.name}", "$${"%.2f".format(it.lineTotal)}")
          }
          HorizontalDivider(color = colors.borderSubtle)
          OrderReceiptLine("Subtotal", "$${"%.2f".format(order.subtotal)}")
          if (order.promoDiscount > 0) {
            OrderReceiptLine("Promo (PIZZABI20)", "-$${"%.2f".format(order.promoDiscount)}")
          }
          OrderReceiptLine("Tax & Service", "$${"%.2f".format(order.tax)}")
          OrderReceiptLine("Total Paid", "$${"%.2f".format(order.totalPaid)}")
        }
      },
      confirmButton = {
        TextButton(
          onClick = {
            showReceiptDialog = false
            onShowToast("Receipt saved to your device")
          }
        ) {
          Text("Done", color = colors.brandOliveText, fontWeight = FontWeight.Bold)
        }
      },
    )
  }

  if (showRulesDialog) {
    AlertDialog(
      onDismissRequest = { showRulesDialog = false },
      containerColor = colors.surface,
      title = { Text("Pizzabi Crust Guarantee", color = colors.textPrimary) },
      text = {
        Text(
          "Every pizza leaves our 850°F oak-wood brick oven in a ventilated Heat-Vault. If your crust arrives soggy or below 145°F, tap Need Help within 15 minutes of delivery for an instant credit toward your next pie.",
          color = colors.textSecondary,
        )
      },
      confirmButton = {
        TextButton(onClick = { showRulesDialog = false }) {
          Text("Awesome", color = colors.brandOliveText, fontWeight = FontWeight.Bold)
        }
      },
    )
  }
}

@Composable
private fun OrderTimelineRow(
  step: com.example.model.OrderTimelineStep,
  status: OrderStepStatus,
) {
  val colors = MaterialTheme.pizzabiColors
  when (status) {
    OrderStepStatus.COMPLETED -> {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top,
      ) {
        Box(
          modifier =
            Modifier
              .size(32.dp)
              .clip(CircleShape)
              .background(if (colors.isDark) colors.sage else colors.brandOlive),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Check,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(18.dp),
          )
        }
        Column(modifier = Modifier.weight(1f)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(step.title, style = MaterialTheme.typography.titleSmall, color = colors.textPrimary)
            Text(
              text = step.timeLabel,
              style = MaterialTheme.typography.labelMedium,
              color = colors.textSecondary,
            )
          }
          Text(
            text = step.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = colors.textSecondary,
          )
        }
      }
    }

    OrderStepStatus.ACTIVE -> {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = colors.surfaceContainer,
        border = BorderStroke(1.dp, colors.terracotta.copy(alpha = 0.38f)),
        shadowElevation = 1.dp,
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(12.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.Top,
        ) {
          Box(
            modifier =
              Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(colors.terracotta)
                .border(3.dp, colors.terracotta.copy(alpha = 0.25f), CircleShape),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.LocalFireDepartment,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(18.dp),
            )
          }
          Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = step.title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = colors.terracotta,
                modifier = Modifier.weight(1f),
              )
              Text(
                text = "NOW",
                style = MaterialTheme.typography.labelSmall,
                color = colors.terracotta,
              )
            }
            Text(
              text = step.subtitle,
              style = MaterialTheme.typography.bodySmall,
              color = colors.textPrimary,
            )
            if (step.badgeLabel != null) {
              Surface(
                shape = RoundedCornerShape(50),
                color = colors.terracotta.copy(alpha = 0.12f),
                border = BorderStroke(1.dp, colors.terracotta.copy(alpha = 0.25f)),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Thermostat,
                    contentDescription = null,
                    tint = colors.terracotta,
                    modifier = Modifier.size(14.dp),
                  )
                  Text(
                    text = step.badgeLabel,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = colors.terracotta,
                  )
                }
              }
            }
          }
        }
      }
    }

    OrderStepStatus.PENDING -> {
      Row(
        modifier = Modifier.fillMaxWidth().alpha(0.65f),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top,
      ) {
        Box(
          modifier =
            Modifier
              .size(32.dp)
              .clip(CircleShape)
              .background(colors.background)
              .border(1.5.dp, colors.neutralPending, CircleShape),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector =
              if (step.stepNumber == 4) Icons.Filled.Inventory2 else Icons.Filled.Home,
            contentDescription = null,
            tint = colors.textSecondary,
            modifier = Modifier.size(16.dp),
          )
        }
        Column(modifier = Modifier.weight(1f)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text = step.title,
              style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Medium),
              color = colors.textPrimary,
            )
            Text(
              text = step.timeLabel,
              style = MaterialTheme.typography.labelMedium,
              color = colors.textSecondary,
            )
          }
          Text(
            text = step.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = colors.textSecondary,
          )
        }
      }
    }
  }
}

@Composable
private fun OrderReceiptLine(
  label: String,
  value: String,
  valueColor: Color = MaterialTheme.pizzabiColors.textSecondary,
) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(text = label, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
    Text(
      text = value,
      style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
      color = valueColor,
    )
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CourierChatBottomSheet(
  courierName: String,
  onDismiss: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val messages = remember {
    mutableStateListOf(
      courierName to "Ciao! I'm staged right outside the bakery waiting on Oven #02.",
      "You" to "Thank you! Please leave it inside the lobby bench if needed.",
    )
  }
  var draft by remember { mutableStateOf("") }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    containerColor = colors.surface,
    contentColor = colors.textPrimary,
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Text("Message $courierName", style = MaterialTheme.typography.headlineSmall)
      messages.forEach { (sender, text) ->
        val isMe = sender == "You"
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start,
        ) {
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = if (isMe) colors.brandOlive else colors.surfaceContainer,
          ) {
            Text(
              text = text,
              style = MaterialTheme.typography.bodyMedium,
              color = if (isMe) Color.White else colors.textPrimary,
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            )
          }
        }
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        OutlinedTextField(
          value = draft,
          onValueChange = { draft = it },
          placeholder = { Text("Send a quick note…") },
          singleLine = true,
          shape = RoundedCornerShape(50),
          modifier = Modifier.weight(1f),
        )
        Surface(
          onClick = {
            if (draft.isNotBlank()) {
              messages.add("You" to draft.trim())
              draft = ""
            }
          },
          shape = CircleShape,
          color = colors.terracotta,
          modifier = Modifier.size(48.dp),
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.Send,
              contentDescription = "Send",
              tint = Color.White,
            )
          }
        }
      }
    }
  }
}
