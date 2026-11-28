package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.ui.components.PizzabiLogoBadge
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun PaymentSuccessScreen(
  uiState: PizzabiUiState,
  onTrackLiveOrder: () -> Unit,
  onReturnHome: () -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val context = LocalContext.current
  val order = uiState.checkout.lastCompletedOrder
  val paymentRef = uiState.checkout.lastPaymentReference
  var showReceiptDialog by remember { mutableStateOf(false) }

  BackHandler { onReturnHome() }

  val confettiProgress = remember { Animatable(0f) }
  LaunchedEffect(Unit) {
    confettiProgress.animateTo(
      targetValue = 1f,
      animationSpec = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
    )
  }

  val halo = androidx.compose.animation.core.rememberInfiniteTransition(label = "success_halo")
  val haloScale by
    halo.animateFloat(
      initialValue = 0.96f,
      targetValue = 1.05f,
      animationSpec = infiniteRepeatable(tween(1100), RepeatMode.Reverse),
      label = "halo_scale",
    )

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    // Subtle Celebratory Confetti Burst Canvas behind Top Content
    Canvas(
      modifier = Modifier.fillMaxWidth().height(260.dp)
    ) {
      val t = confettiProgress.value
      val pieces =
        listOf(
          Triple(0.14f, 0.25f, Color(0xFFA13F24)),
          Triple(0.24f, 0.16f, Color(0xFFD6B875)),
          Triple(0.35f, 0.30f, Color(0xFF426E4D)),
          Triple(0.65f, 0.22f, Color(0xFFA13F24)),
          Triple(0.78f, 0.18f, Color(0xFFD6B875)),
          Triple(0.86f, 0.34f, Color(0xFF426E4D)),
          Triple(0.20f, 0.55f, Color(0xFFD6B875)),
          Triple(0.80f, 0.52f, Color(0xFFA13F24)),
        )
      pieces.forEachIndexed { idx, (fx, fy, color) ->
        val cx = size.width * (0.5f + (fx - 0.5f) * t)
        val cy = size.height * (0.4f + (fy - 0.4f) * t + 0.15f * t * t)
        val alpha = (1f - t * 0.45f).coerceIn(0.2f, 0.85f)
        if (idx % 2 == 0) {
          drawCircle(
            color = color.copy(alpha = alpha),
            radius = 5.dp.toPx(),
            center = Offset(cx, cy),
          )
        } else {
          drawRect(
            color = color.copy(alpha = alpha),
            topLeft = Offset(cx, cy),
            size = Size(8.dp.toPx(), 5.dp.toPx()),
          )
        }
      }
    }

    LazyColumn(
      modifier =
        Modifier
          .fillMaxSize()
          .widthIn(max = 600.dp)
          .statusBarsPadding()
          .navigationBarsPadding(),
      contentPadding = PaddingValues(horizontal = 18.dp, vertical = 20.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // 1. Celebratory Emblem & Headline
      item {
        Column(
          modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Box(
            modifier = Modifier.size(104.dp),
            contentAlignment = Alignment.Center,
          ) {
            Box(
              modifier =
                Modifier
                  .size(104.dp)
                  .scale(haloScale)
                  .clip(CircleShape)
                  .background(colors.sageSoft)
            )
            Box(
              modifier =
                Modifier
                  .size(82.dp)
                  .clip(CircleShape)
                  .background(Color(0xFF263A30))
                  .border(2.dp, colors.sage, CircleShape),
              contentAlignment = Alignment.Center,
            ) {
              PizzabiLogoBadge(sizeDp = 52)
            }
            Box(
              modifier =
                Modifier
                  .align(Alignment.BottomEnd)
                  .size(32.dp)
                  .clip(CircleShape)
                  .background(colors.sage)
                  .border(2.dp, colors.background, CircleShape),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = "Confirmed",
                tint = Color.White,
                modifier = Modifier.size(20.dp),
              )
            }
          }

          Surface(
            shape = RoundedCornerShape(50),
            color = colors.sageSoft,
            border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.35f)),
          ) {
            Text(
              text = "PAYMENT CONFIRMED & SECURED",
              style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
              color = colors.sage,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            )
          }

          Text(
            text = "Feast in Motion!",
            style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.ExtraBold),
            color = colors.textPrimary,
            textAlign = TextAlign.Center,
          )
          Text(
            text = "Your ticket has fired directly into Elmwood Brick Oven #02.",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
            textAlign = TextAlign.Center,
          )
        }
      }

      // 2. Kitchen Live Status Card
      item {
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = colors.surface,
          border = BorderStroke(1.dp, colors.borderSubtle),
          shadowElevation = 2.dp,
          modifier = Modifier.fillMaxWidth().testTag("success_kitchen_card"),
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
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.LocalFireDepartment,
                  contentDescription = null,
                  tint = colors.terracotta,
                  modifier = Modifier.size(20.dp),
                )
                Text(
                  text = "Kitchen Live Status",
                  style = MaterialTheme.typography.titleMedium,
                  color = colors.textPrimary,
                )
              }
              Surface(
                shape = RoundedCornerShape(50),
                color = colors.terracottaSoft,
              ) {
                Text(
                  text = "Step 1 of 4",
                  style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                  color = colors.terracotta,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
            }

            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
              Text(
                text = "Dough Stretched & Topped",
                style = MaterialTheme.typography.titleSmall,
                color = colors.textPrimary,
              )
              Text(
                text = "Elmwood Hearth #02 (850°F)",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
              )
            }

            // 4-Segment Progress Bar
            Row(
              modifier = Modifier.fillMaxWidth().height(8.dp),
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Box(
                modifier =
                  Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(50))
                    .background(colors.terracotta)
              )
              repeat(3) {
                Box(
                  modifier =
                    Modifier
                      .weight(1f)
                      .fillMaxHeight()
                      .clip(RoundedCornerShape(50))
                      .background(colors.surfaceContainer)
                )
              }
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text("Prep", style = MaterialTheme.typography.labelSmall, color = colors.terracotta)
              Text("850°F Bake", style = MaterialTheme.typography.labelSmall, color = colors.textSecondary)
              Text("Quality", style = MaterialTheme.typography.labelSmall, color = colors.textSecondary)
              Text(
                text = if (uiState.checkout.isCurbsidePickup) "Curbside" else "Transit",
                style = MaterialTheme.typography.labelSmall,
                color = colors.textSecondary,
              )
            }
          }
        }
      }

      // 3. Transaction Receipt Bento Box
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
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.ReceiptLong,
                  contentDescription = null,
                  tint = colors.brandOliveText,
                  modifier = Modifier.size(19.dp),
                )
                Text(
                  text = "Transaction Receipt",
                  style = MaterialTheme.typography.titleMedium,
                  color = colors.textPrimary,
                )
              }
              Surface(
                onClick = {
                  val clipboard =
                    context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                  clipboard.setPrimaryClip(ClipData.newPlainText("Order ID", order.orderNumber))
                  onShowToast("Copied ${order.orderNumber}")
                },
                shape = RoundedCornerShape(50),
                color = colors.surfaceContainer,
                border = BorderStroke(1.dp, colors.borderSubtle),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Text(
                    text = order.orderNumber,
                    style =
                      MaterialTheme.typography.labelMedium.copy(
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                      ),
                    color = colors.textPrimary,
                  )
                  Icon(
                    imageVector = Icons.Filled.ContentCopy,
                    contentDescription = "Copy order number",
                    tint = colors.terracotta,
                    modifier = Modifier.size(13.dp),
                  )
                }
              }
            }

            HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.6f))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = colors.surfaceContainer,
                modifier = Modifier.weight(1f),
              ) {
                Column(
                  modifier = Modifier.padding(12.dp),
                  verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Text(
                    text = "Amount Paid",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textSecondary,
                  )
                  Text(
                    text = "$${"%.2f".format(order.totalPaid)}",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = colors.textPrimary,
                  )
                }
              }

              Surface(
                shape = RoundedCornerShape(14.dp),
                color = colors.surfaceContainer,
                modifier = Modifier.weight(1f),
              ) {
                Column(
                  modifier = Modifier.padding(12.dp),
                  verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Text(
                      text = order.paymentMethod,
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.textSecondary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                    Icon(
                      imageVector = Icons.Filled.Verified,
                      contentDescription = null,
                      tint = colors.sage,
                      modifier = Modifier.size(13.dp),
                    )
                  }
                  Text(
                    text = paymentRef,
                    style =
                      MaterialTheme.typography.labelLarge.copy(
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                      ),
                    color = colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
              }
            }

            ReceiptMetaRow(
              icon = Icons.Filled.Schedule,
              label = "Estimated Arrival",
              value = "${order.etaWindow} (${order.deliveryWindowLabel})",
            )
            ReceiptMetaRow(
              icon = Icons.Filled.Restaurant,
              label = "Destination",
              value = order.address,
            )

            HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.6f))

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
              Text(
                text = "Bake Basket (${order.items.sumOf { it.quantity }} Items)",
                style = MaterialTheme.typography.labelLarge,
                color = colors.textPrimary,
              )
              order.items.forEach { item ->
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text(
                    text = "${item.quantity}x ${item.name}",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                  )
                  Text(
                    text = "$${"%.2f".format(item.lineTotal)}",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.textPrimary,
                  )
                }
              }
            }
          }
        }
      }

      // 4. Warm Woodfired Craft Teaser Card
      item {
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = colors.surface,
          border = BorderStroke(1.dp, colors.borderSubtle),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Box(modifier = Modifier.fillMaxWidth().height(126.dp)) {
            PizzabiNetworkImage(
              imageUrl = PizzabiCatalog.HEARTH_CRAFT_URL,
              fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
              contentDescription = "Wood-fired sourdough hearth baking",
              modifier = Modifier.fillMaxSize(),
            )
            Box(
              modifier =
                Modifier
                  .fillMaxSize()
                  .background(
                    Brush.horizontalGradient(
                      colors = listOf(Color.Black.copy(alpha = 0.82f), Color.Black.copy(alpha = 0.25f))
                    )
                  )
                  .padding(16.dp),
              contentAlignment = Alignment.CenterStart,
            ) {
              Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                  text = "48-HOUR WILD SOURDOUGH",
                  style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                  color = Color(0xFFFCD34D),
                )
                Text(
                  text = "Blistered by aged white oak in 90 seconds",
                  style = MaterialTheme.typography.titleMedium,
                  color = Color.White,
                )
                Text(
                  text = "Packed in ventilated thermal heat-vault boxes",
                  style = MaterialTheme.typography.bodySmall,
                  color = Color.White.copy(alpha = 0.82f),
                )
              }
            }
          }
        }
      }

      // 5. Primary & Secondary CTAs
      item {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Button(
            onClick = onTrackLiveOrder,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
            modifier = Modifier.fillMaxWidth().height(54.dp).testTag("track_live_order_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.LocalFireDepartment,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(19.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Track Live Order",
              style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
              color = Color.White,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowForward,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(18.dp),
            )
          }

          OutlinedButton(
            onClick = { showReceiptDialog = true },
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("download_invoice_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Download,
              contentDescription = null,
              tint = colors.textPrimary,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Download Tax Invoice & Receipt",
              style = MaterialTheme.typography.titleSmall,
              color = colors.textPrimary,
            )
          }

          TextButton(
            onClick = onReturnHome,
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("return_home_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Home,
              contentDescription = null,
              tint = colors.brandOliveText,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Return to Home Menu",
              style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
              color = colors.brandOliveText,
            )
          }
        }
      }
    }
  }

  if (showReceiptDialog) {
    AlertDialog(
      onDismissRequest = { showReceiptDialog = false },
      containerColor = colors.surface,
      title = { Text("Tax Invoice • ${order.orderNumber}", color = colors.textPrimary) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text("Gateway Ref: $paymentRef", style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
          Text("Method: ${order.paymentMethod}", style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
          HorizontalDivider(color = colors.borderSubtle)
          order.items.forEach {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              Text("${it.quantity}x ${it.name}", style = MaterialTheme.typography.bodySmall, color = colors.textPrimary)
              Text("$${"%.2f".format(it.lineTotal)}", style = MaterialTheme.typography.bodySmall, color = colors.textPrimary)
            }
          }
          HorizontalDivider(color = colors.borderSubtle)
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Total Paid", style = MaterialTheme.typography.titleSmall, color = colors.textPrimary)
            Text("$${"%.2f".format(order.totalPaid)}", style = MaterialTheme.typography.titleSmall, color = colors.terracotta)
          }
        }
      },
      confirmButton = {
        TextButton(
          onClick = {
            showReceiptDialog = false
            onShowToast("Tax invoice saved for ${order.orderNumber}")
          }
        ) {
          Text("Save PDF", color = colors.terracotta, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showReceiptDialog = false }) {
          Text("Close", color = colors.textSecondary)
        }
      },
    )
  }
}

@Composable
private fun ReceiptMetaRow(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  label: String,
  value: String,
) {
  val colors = MaterialTheme.pizzabiColors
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
        imageVector = icon,
        contentDescription = null,
        tint = colors.textSecondary,
        modifier = Modifier.size(15.dp),
      )
      Text(text = label, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
    }
    Text(
      text = value,
      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
      color = colors.textPrimary,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.widthIn(max = 210.dp),
    )
  }
}
