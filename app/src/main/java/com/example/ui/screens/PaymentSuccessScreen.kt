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
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.OutdoorGrill
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WorkspacePremium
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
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
  var copiedOrderId by remember { mutableStateOf(false) }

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
  val livePulseAlpha by
    halo.animateFloat(
      initialValue = 0.4f,
      targetValue = 1f,
      animationSpec = infiniteRepeatable(tween(750), RepeatMode.Reverse),
      label = "kitchen_pulse_alpha",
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
      val cTerracotta = if (colors.isDark) Color(0xFFD57757) else Color(0xFFA13F24)
      val cBrass = if (colors.isDark) Color(0xFFE2C37F) else Color(0xFFD6B875)
      val cSage = if (colors.isDark) Color(0xFFBACCB0) else Color(0xFF426E4D)
      val pieces =
        listOf(
          Triple(0.14f, 0.25f, cTerracotta),
          Triple(0.24f, 0.16f, cBrass),
          Triple(0.35f, 0.30f, cSage),
          Triple(0.65f, 0.22f, cTerracotta),
          Triple(0.78f, 0.18f, cBrass),
          Triple(0.86f, 0.34f, cSage),
          Triple(0.20f, 0.55f, cBrass),
          Triple(0.80f, 0.52f, cTerracotta),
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
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // 1. Celebratory Emblem & Headline
      item {
        Column(
          modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          if (colors.isDark) {
            Box(
              modifier = Modifier.size(96.dp),
              contentAlignment = Alignment.Center,
            ) {
              Box(
                modifier =
                  Modifier
                    .size(96.dp)
                    .scale(haloScale)
                    .clip(CircleShape)
                    .background(
                      Brush.radialGradient(
                        listOf(colors.terracotta.copy(alpha = 0.24f), Color.Transparent)
                      )
                    )
              )
              Surface(
                shape = CircleShape,
                color = colors.surfaceContainer,
                shadowElevation = 6.dp,
                modifier = Modifier.size(80.dp),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Canvas(modifier = Modifier.size(48.dp)) {
                    val w = size.width
                    val h = size.height
                    // Dashed sage circle
                    drawCircle(
                      color = Color(0xFF3E4D38),
                      radius = w * 0.46f,
                      style =
                        Stroke(
                          width = 2.dp.toPx(),
                          pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)),
                        ),
                    )
                    // Wood oven hearth arch
                    val arch =
                      Path().apply {
                        moveTo(w * 0.25f, h * 0.75f)
                        cubicTo(w * 0.25f, h * 0.52f, w * 0.35f, h * 0.33f, w * 0.50f, h * 0.33f)
                        cubicTo(w * 0.65f, h * 0.33f, w * 0.75f, h * 0.52f, w * 0.75f, h * 0.75f)
                      }
                    drawPath(
                      path = arch,
                      color = Color(0xFFE2C37F),
                      style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
                    )
                    // Hearth floor line
                    drawLine(
                      color = Color(0xFFE2C37F),
                      start = Offset(w * 0.19f, h * 0.79f),
                      end = Offset(w * 0.81f, h * 0.79f),
                      strokeWidth = 2.5.dp.toPx(),
                      cap = StrokeCap.Round,
                    )
                    // Central ember flame
                    val flame =
                      Path().apply {
                        moveTo(w * 0.50f, h * 0.42f)
                        cubicTo(w * 0.58f, h * 0.50f, w * 0.58f, h * 0.58f, w * 0.58f, h * 0.58f)
                        cubicTo(w * 0.58f, h * 0.63f, w * 0.54f, h * 0.67f, w * 0.50f, h * 0.67f)
                        cubicTo(w * 0.46f, h * 0.67f, w * 0.42f, h * 0.63f, w * 0.42f, h * 0.58f)
                        cubicTo(w * 0.42f, h * 0.50f, w * 0.50f, h * 0.42f, w * 0.50f, h * 0.42f)
                        close()
                      }
                    drawPath(path = flame, color = Color(0xFFD57757))
                    // Floating sage check badge
                    drawCircle(color = Color(0xFF09100C), radius = w * 0.19f, center = Offset(w * 0.71f, h * 0.29f))
                    drawCircle(color = Color(0xFF3E4D38), radius = w * 0.155f, center = Offset(w * 0.71f, h * 0.29f))
                    val checkPath =
                      Path().apply {
                        moveTo(w * 0.65f, h * 0.29f)
                        lineTo(w * 0.70f, h * 0.34f)
                        lineTo(w * 0.77f, h * 0.25f)
                      }
                    drawPath(
                      path = checkPath,
                      color = Color(0xFFBACCB0),
                      style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round),
                    )
                  }
                }
              }
              Icon(
                imageVector = Icons.Filled.LocalFireDepartment,
                contentDescription = null,
                tint = colors.brass,
                modifier = Modifier.align(Alignment.TopEnd).padding(top = 4.dp, end = 6.dp).size(15.dp),
              )
            }
          } else {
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
          }

          Surface(
            shape = RoundedCornerShape(50),
            color = colors.sageSoft,
            border = if (colors.isDark) null else BorderStroke(1.dp, colors.sage.copy(alpha = 0.35f)),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
              if (colors.isDark) {
                Icon(
                  imageVector = Icons.Filled.Verified,
                  contentDescription = null,
                  tint = colors.sage,
                  modifier = Modifier.size(14.dp),
                )
              }
              Text(
                text = "PAYMENT CONFIRMED & SECURED",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                color = colors.sage,
              )
            }
          }

          Text(
            text = "Feast in Motion!",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = colors.textPrimary,
            textAlign = TextAlign.Center,
          )
          Text(
            text =
              if (colors.isDark) "Your artisanal feast is queued and our pizzaiolo is firing up Oven #02."
              else "Your ticket has fired directly into Elmwood Brick Oven #02.",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 310.dp),
          )
        }
      }

      // 2. Kitchen Live Status Card
      item {
        Surface(
          shape = RoundedCornerShape(18.dp),
          color = colors.surface,
          border = if (colors.isDark) null else BorderStroke(1.dp, colors.borderSubtle),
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
                horizontalArrangement = Arrangement.spacedBy(7.dp),
              ) {
                if (colors.isDark) {
                  Box(
                    modifier =
                      Modifier
                        .size(8.dp)
                        .alpha(livePulseAlpha)
                        .clip(CircleShape)
                        .background(colors.terracotta)
                  )
                  Text(
                    text = "KITCHEN LIVE STATUS",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                    color = colors.sage,
                  )
                } else {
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
              }
              Surface(
                shape = RoundedCornerShape(50),
                color = if (colors.isDark) colors.surfaceContainer else colors.terracottaSoft,
              ) {
                Text(
                  text = "Step 1 of 4",
                  style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                  color = if (colors.isDark) colors.brass else colors.terracotta,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
            }

            if (colors.isDark) {
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = colors.surfaceContainer,
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier = Modifier.padding(12.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(colors.terracotta.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.OutdoorGrill,
                      contentDescription = null,
                      tint = colors.terracottaAccent,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                  Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                      text = "Dough Stretched & Topped",
                      style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                      color = colors.textPrimary,
                    )
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.LocalFireDepartment,
                        contentDescription = null,
                        tint = colors.brass,
                        modifier = Modifier.size(13.dp),
                      )
                      Text(
                        text = "Assigned to Elmwood Hearth #02 (850°F)",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.brass,
                      )
                    }
                  }
                }
              }
            } else {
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
            }

            // 4-Segment Progress Bar
            Row(
              modifier = Modifier.fillMaxWidth().height(7.dp),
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
                      .background(if (colors.isDark) colors.surfaceElevated else colors.surfaceContainer)
                )
              }
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text(
                text = if (colors.isDark) "Prepped" else "Prep",
                style = MaterialTheme.typography.labelSmall,
                color = if (colors.isDark) colors.terracottaAccent else colors.terracotta,
              )
              Text(
                text = if (colors.isDark) "Wood Fired" else "850°F Bake",
                style = MaterialTheme.typography.labelSmall,
                color = colors.textSecondary,
              )
              Text(
                text = if (colors.isDark) "Boxed Warm" else "Quality",
                style = MaterialTheme.typography.labelSmall,
                color = colors.textSecondary,
              )
              Text(
                text =
                  if (uiState.checkout.isCurbsidePickup) "Curbside"
                  else if (colors.isDark) "In Courier"
                  else "Transit",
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
          shape = RoundedCornerShape(18.dp),
          color = colors.surface,
          border = if (colors.isDark) null else BorderStroke(1.dp, colors.borderSubtle),
          shadowElevation = 2.dp,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (colors.isDark) {
              Surface(
                color = colors.surfaceContainer,
                shape = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                      text = "ORDER REFERENCE",
                      style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                      color = colors.textSecondary,
                    )
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                      modifier =
                        Modifier
                          .clip(RoundedCornerShape(6.dp))
                          .clickable {
                            val clipboard =
                              context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("Order ID", order.orderNumber))
                            copiedOrderId = true
                            onShowToast("Copied ${order.orderNumber}")
                          }
                          .padding(vertical = 2.dp),
                    ) {
                      Text(
                        text = order.orderNumber,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = colors.textPrimary,
                      )
                      Icon(
                        imageVector = if (copiedOrderId) Icons.Filled.Check else Icons.Filled.ContentCopy,
                        contentDescription = "Copy order number",
                        tint = if (copiedOrderId) colors.terracottaAccent else colors.sage,
                        modifier = Modifier.size(15.dp),
                      )
                    }
                  }
                  Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                      text = "AMOUNT PAID",
                      style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                      color = colors.textSecondary,
                    )
                    Text(
                      text = "$${"%.2f".format(order.totalPaid)}",
                      style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                      color = colors.brass,
                    )
                  }
                }
              }
            }

            Column(
              modifier = Modifier.padding(
                start = 16.dp,
                end = 16.dp,
                top = if (colors.isDark) 2.dp else 16.dp,
                bottom = 16.dp,
              ),
              verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              if (!colors.isDark) {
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
              }

              if (colors.isDark) {
                // Payment Method Sub-Card
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = colors.surfaceLow,
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 9.dp),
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
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(colors.surfaceElevated),
                        contentAlignment = Alignment.Center,
                      ) {
                        Icon(
                          imageVector = Icons.Filled.AccountBalanceWallet,
                          contentDescription = null,
                          tint = colors.sage,
                          modifier = Modifier.size(16.dp),
                        )
                      }
                      Column {
                        Text(
                          text = order.paymentMethod,
                          style = MaterialTheme.typography.labelMedium,
                          color = colors.textPrimary,
                        )
                        Text(
                          text = paymentRef,
                          style = MaterialTheme.typography.bodySmall,
                          color = colors.textSecondary,
                        )
                      }
                    }
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(14.dp),
                      )
                      Text(
                        text = "Verified",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.sage,
                      )
                    }
                  }
                }

                // Estimated Hearth-to-Door
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = colors.surfaceContainer.copy(alpha = 0.65f),
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(34.dp)
                          .clip(RoundedCornerShape(8.dp))
                          .background(colors.surfaceElevated),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Schedule,
                        contentDescription = null,
                        tint = colors.brass,
                        modifier = Modifier.size(18.dp),
                      )
                    }
                    Column {
                      Text(
                        text = "ESTIMATED HEARTH-TO-DOOR",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                        color = colors.textSecondary,
                      )
                      Text(
                        text =
                          buildAnnotatedString {
                            withStyle(SpanStyle(color = colors.textPrimary, fontWeight = FontWeight.Bold)) {
                              append("7:45 PM ")
                            }
                            withStyle(SpanStyle(color = colors.sage)) {
                              append("(25–35 mins)")
                            }
                          },
                        style = MaterialTheme.typography.labelLarge,
                      )
                    }
                  }
                }

                // Destination
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = colors.surfaceContainer.copy(alpha = 0.65f),
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(34.dp)
                          .clip(RoundedCornerShape(8.dp))
                          .background(colors.surfaceElevated),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.LocationOn,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(18.dp),
                      )
                    }
                    Column {
                      Text(
                        text = "DELIVERING TO",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                        color = colors.textSecondary,
                      )
                      Text(
                        text = uiState.account.fullName,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = colors.textPrimary,
                      )
                      Text(
                        text = order.address,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                      )
                    }
                  }
                }
              } else {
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
              }

              Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Text(
                    text = "Bake Basket (${order.items.sumOf { it.quantity }} Items)",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (colors.isDark) colors.textSecondary else colors.textPrimary,
                  )
                  if (colors.isDark) {
                    Text(
                      text = "Wood Fired Batch",
                      style = MaterialTheme.typography.labelSmall,
                      color = colors.sage,
                    )
                  }
                }
                order.items.forEach { item ->
                  if (colors.isDark) {
                    Surface(
                      shape = RoundedCornerShape(10.dp),
                      color = colors.surfaceLow,
                      modifier = Modifier.fillMaxWidth(),
                    ) {
                      Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                      ) {
                        Row(
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(8.dp),
                          modifier = Modifier.weight(1f).padding(end = 8.dp),
                        ) {
                          Box(
                            modifier =
                              Modifier
                                .size(22.dp)
                                .clip(CircleShape)
                                .background(colors.surfaceElevated),
                            contentAlignment = Alignment.Center,
                          ) {
                            Text(
                              text = "${item.quantity}×",
                              style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                              color = colors.terracottaAccent,
                            )
                          }
                          Text(
                            text = item.name,
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.textPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                          )
                        }
                        Text(
                          text = "$${"%.2f".format(item.lineTotal)}",
                          style = MaterialTheme.typography.labelLarge,
                          color = colors.brass,
                        )
                      }
                    }
                  } else {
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
        }
      }

      // 4. Hearth Guarantee / Woodfired Craft Teaser Card
      item {
        if (colors.isDark) {
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = colors.surface,
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              PizzabiNetworkImage(
                imageUrl = PizzabiCatalog.DARK_SUCCESS_HEARTH_URL,
                fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
                contentDescription = "Wood-fired sourdough hearth baking",
                modifier = Modifier.size(64.dp).clip(RoundedCornerShape(10.dp)),
              )
              Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.WorkspacePremium,
                    contentDescription = null,
                    tint = colors.brass,
                    modifier = Modifier.size(14.dp),
                  )
                  Text(
                    text = "HEARTH GUARANTEE",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                    color = colors.brass,
                  )
                }
                Text(
                  text =
                    "Hand-kneaded with 48-hr fermented biga dough & fresh San Marzano D.O.P. tomatoes.",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textPrimary,
                )
              }
            }
          }
        } else {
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
              imageVector = if (colors.isDark) Icons.Filled.Radar else Icons.Filled.LocalFireDepartment,
              contentDescription = null,
              tint = colors.onTerracotta,
              modifier = Modifier.size(19.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Track Live Order",
              style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
              color = colors.onTerracotta,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowForward,
              contentDescription = null,
              tint = colors.onTerracotta,
              modifier = Modifier.size(18.dp),
            )
          }

          if (colors.isDark) {
            Surface(
              onClick = { showReceiptDialog = true },
              shape = RoundedCornerShape(50),
              color = colors.surfaceContainer,
              modifier = Modifier.fillMaxWidth().height(48.dp).testTag("download_invoice_button"),
            ) {
              Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Icon(
                  imageVector = Icons.Filled.ReceiptLong,
                  contentDescription = null,
                  tint = colors.sage,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = "Download Tax Invoice & Receipt",
                  style = MaterialTheme.typography.titleSmall,
                  color = colors.textPrimary,
                )
              }
            }
          } else {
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
          }

          TextButton(
            onClick = onReturnHome,
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("return_home_button"),
          ) {
            Icon(
              imageVector = if (colors.isDark) Icons.Filled.RestaurantMenu else Icons.Filled.Home,
              contentDescription = null,
              tint = if (colors.isDark) colors.textSecondary else colors.brandOliveText,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Return to Home Menu",
              style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
              color = if (colors.isDark) colors.textSecondary else colors.brandOliveText,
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
