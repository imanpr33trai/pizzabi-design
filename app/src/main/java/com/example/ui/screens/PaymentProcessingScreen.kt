package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState
import kotlinx.coroutines.delay

@Composable
fun PaymentProcessingScreen(
  uiState: PizzabiUiState,
  onProcessingComplete: () -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val payable = if (uiState.pricing.totalPayable > 0) uiState.pricing.totalPayable else 54.48

  var stepIndex by remember { mutableIntStateOf(0) } // 0: Encrypted, 1: Authorizing, 2: Dispatch
  var secondsLeft by remember { mutableIntStateOf(3) }

  BackHandler(enabled = true) {
    onShowToast("Securing payment authorization — please do not exit")
  }

  LaunchedEffect(Unit) {
    delay(900)
    stepIndex = 1
    secondsLeft = 2
    delay(1_000)
    secondsLeft = 1
    stepIndex = 2
    delay(1_000)
    secondsLeft = 0
    delay(350)
    onProcessingComplete()
  }

  val targetProgress =
    when (stepIndex) {
      0 -> 0.34f
      1 -> 0.72f
      else -> 0.96f
    }
  val animatedSweep by
    animateFloatAsState(
      targetValue = targetProgress * 360f,
      animationSpec = tween(durationMillis = 750, easing = FastOutSlowInEasing),
      label = "gateway_progress_sweep",
    )

  val infinite = rememberInfiniteTransition(label = "flame_pulse")
  val flameScale by
    infinite.animateFloat(
      initialValue = 0.94f,
      targetValue = 1.08f,
      animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
      label = "flame_scale",
    )
  val dotAlpha by
    infinite.animateFloat(
      initialValue = 0.4f,
      targetValue = 1f,
      animationSpec = infiniteRepeatable(tween(700), RepeatMode.Reverse),
      label = "gateway_dot_alpha",
    )

  Box(
    modifier =
      modifier
        .fillMaxSize()
        .background(
          Brush.radialGradient(
            colors =
              listOf(
                colors.brassSoft.copy(alpha = 0.45f),
                colors.background,
              )
          )
        )
        .statusBarsPadding()
        .navigationBarsPadding()
        .padding(horizontal = 20.dp, vertical = 16.dp),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
      Surface(
        shape = RoundedCornerShape(26.dp),
        color = colors.surface,
        border = BorderStroke(1.dp, colors.borderSubtle),
        shadowElevation = 6.dp,
        modifier = Modifier.fillMaxWidth().testTag("payment_processing_card"),
      ) {
        Column(
          modifier = Modifier.padding(horizontal = 22.dp, vertical = 26.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          // Animated Circular Progress Ring + Pulsating Center Flame
          Box(
            modifier = Modifier.size(136.dp),
            contentAlignment = Alignment.Center,
          ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
              val strokePx = 10.dp.toPx()
              drawArc(
                color = Color(0xFFF0ECE2),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = strokePx, cap = StrokeCap.Round),
              )
              drawArc(
                color = if (colors.isDark) colors.sage else Color(0xFF263A30),
                startAngle = -90f,
                sweepAngle = animatedSweep,
                useCenter = false,
                style = Stroke(width = strokePx, cap = StrokeCap.Round),
              )
              drawArc(
                color = Color(0xFFD6B875),
                startAngle = -90f + animatedSweep - 24f,
                sweepAngle = 24f,
                useCenter = false,
                style = Stroke(width = strokePx, cap = StrokeCap.Round),
              )
            }

            Box(
              modifier =
                Modifier
                  .size(74.dp)
                  .scale(flameScale)
                  .clip(CircleShape)
                  .background(colors.terracottaSoft)
                  .border(1.5.dp, colors.terracotta.copy(alpha = 0.35f), CircleShape),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.LocalFireDepartment,
                contentDescription = "Authorizing order payment",
                tint = colors.terracotta,
                modifier = Modifier.size(34.dp),
              )
            }
          }

          Surface(
            shape = RoundedCornerShape(50),
            color = colors.brandOliveSoft,
            border = BorderStroke(1.dp, colors.brandOliveText.copy(alpha = 0.25f)),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Box(
                modifier =
                  Modifier
                    .size(7.dp)
                    .alpha(dotAlpha)
                    .clip(CircleShape)
                    .background(colors.terracotta)
              )
              Text(
                text = "GATEWAY HANDSHAKE",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.1.sp),
                color = colors.brandOliveText,
              )
            }
          }

          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text(
              text = "Securing Payment Authorization…",
              style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
              color = colors.textPrimary,
              textAlign = TextAlign.Center,
            )
            Text(
              text = "$${"%.2f".format(payable)} • ${uiState.checkout.selectedPaymentOption.displayTitle}",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
              color = colors.terracotta,
              textAlign = TextAlign.Center,
            )
          }

          Surface(
            shape = RoundedCornerShape(50),
            color = colors.surfaceContainer,
            border = BorderStroke(1.dp, colors.borderSubtle),
          ) {
            Text(
              text = "Order #PZB-89241 • Kitchen Station #02",
              style = MaterialTheme.typography.labelMedium,
              color = colors.textSecondary,
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
            )
          }

          // Anti-duplicate payment warning
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = colors.brassSoft,
            border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.4f)),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Icon(
                imageVector = Icons.Filled.Info,
                contentDescription = null,
                tint = colors.brass,
                modifier = Modifier.size(18.dp),
              )
              Text(
                text =
                  "Please do not close this window, press the back button, or refresh while transaction is processing.",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textPrimary,
              )
            }
          }

          // 3-Step Micro-Timeline
          Row(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            ProcessingStageNode(
              label = "Encrypted",
              completed = stepIndex >= 0,
              active = stepIndex == 0,
            )
            HorizontalDivider(
              modifier = Modifier.weight(1f).padding(horizontal = 6.dp),
              color = if (stepIndex >= 1) colors.sage else colors.borderSubtle,
              thickness = 2.dp,
            )
            ProcessingStageNode(
              label = "Authorizing",
              completed = stepIndex >= 2,
              active = stepIndex == 1,
            )
            HorizontalDivider(
              modifier = Modifier.weight(1f).padding(horizontal = 6.dp),
              color = if (stepIndex >= 2) colors.sage else colors.borderSubtle,
              thickness = 2.dp,
            )
            ProcessingStageNode(
              label = "Dispatch",
              completed = false,
              active = stepIndex == 2,
            )
          }

          HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.6f))

          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Lock,
              contentDescription = null,
              tint = colors.sage,
              modifier = Modifier.size(14.dp),
            )
            Text(
              text = "256-Bit SSL Encrypted • PCI-DSS Level 1 • Razorpay",
              style = MaterialTheme.typography.labelSmall,
              color = colors.textSecondary,
              textAlign = TextAlign.Center,
            )
          }
        }
      }

      // Live Countdown Below Card
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.VerifiedUser,
          contentDescription = null,
          tint = colors.sage,
          modifier = Modifier.size(17.dp),
        )
        Text(
          text =
            if (secondsLeft > 0) {
              "Estimated time remaining: $secondsLeft seconds"
            } else {
              "Finalizing pizza oven ticket…"
            },
          style = MaterialTheme.typography.labelLarge,
          color = colors.textSecondary,
          modifier = Modifier.testTag("processing_countdown_text"),
        )
      }
    }
  }
}

@Composable
private fun ProcessingStageNode(
  label: String,
  completed: Boolean,
  active: Boolean,
) {
  val colors = MaterialTheme.pizzabiColors
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Box(
      modifier =
        Modifier
          .size(26.dp)
          .clip(CircleShape)
          .background(
            when {
              completed -> colors.sage
              active -> colors.terracotta
              else -> colors.surfaceContainer
            }
          )
          .border(
            1.5.dp,
            when {
              completed -> colors.sage
              active -> colors.terracotta
              else -> colors.borderSubtle
            },
            CircleShape,
          ),
      contentAlignment = Alignment.Center,
    ) {
      if (completed) {
        Icon(
          imageVector = Icons.Filled.Check,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(14.dp),
        )
      } else {
        Box(
          modifier =
            Modifier
              .size(8.dp)
              .clip(CircleShape)
              .background(if (active) Color.White else colors.textSecondary.copy(alpha = 0.4f))
        )
      }
    }
    Spacer(modifier = Modifier.height(5.dp))
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color =
        when {
          active -> colors.terracotta
          completed -> colors.sage
          else -> colors.textSecondary
        },
    )
  }
}
