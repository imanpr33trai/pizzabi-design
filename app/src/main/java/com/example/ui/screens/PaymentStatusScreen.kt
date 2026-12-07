package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.core.LinearEasing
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.CreditCardOff
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PriorityHigh
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.example.model.PaymentOptionId
import com.example.model.PaymentStatusMode
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun PaymentStatusScreen(
  uiState: PizzabiUiState,
  initialMode: PaymentStatusMode,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onRetryPayment: (PaymentOptionId) -> Unit,
  onReturnToCartReview: () -> Unit,
  onConfirmWebhookVerified: () -> Unit,
  onViewOrders: () -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val context = LocalContext.current
  val scope = rememberCoroutineScope()

  var activeMode by remember(initialMode) { mutableStateOf(initialMode) }
  var retryMethod by remember { mutableStateOf(PaymentOptionId.UPI_SAVED) }
  var holdSeconds by remember { mutableIntStateOf(583) } // 09:43
  var checkingWebhook by remember { mutableStateOf(false) }

  LaunchedEffect(activeMode) {
    while (holdSeconds > 0) {
      delay(1_000)
      holdSeconds -= 1
    }
  }
  val holdFormatted = "%02d:%02d".format(holdSeconds / 60, holdSeconds % 60)
  val payable = if (uiState.pricing.totalPayable > 0) uiState.pricing.totalPayable else 40.04
  val accentOlive = if (colors.isDark) colors.sage else colors.brandOlive

  val pulse = rememberInfiniteTransition(label = "slot_pulse")
  val pulseAlpha by
    pulse.animateFloat(
      initialValue = 0.45f,
      targetValue = 1f,
      animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse),
      label = "slot_dot_alpha",
    )

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.fillMaxSize().widthIn(max = 640.dp)) {
      PizzabiStackTopBar(
        title = "Payment Status",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )

      LazyColumn(
        modifier = Modifier.weight(1f).fillMaxWidth().navigationBarsPadding(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 36.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        // 1. Pill Segmented Mode Switcher
        item {
          Surface(
            shape = RoundedCornerShape(50),
            color = if (colors.isDark) colors.surface else colors.surfaceContainer,
            border = if (colors.isDark) null else BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(4.dp),
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              StatusModePill(
                label = "Payment Failed",
                icon = Icons.Filled.Error,
                selected = activeMode == PaymentStatusMode.FAILED,
                activeColor = if (colors.isDark) colors.surfaceContainer else colors.terracotta,
                iconTint =
                  if (colors.isDark) colors.errorText
                  else if (activeMode == PaymentStatusMode.FAILED) Color.White
                  else colors.textSecondary,
                onClick = { activeMode = PaymentStatusMode.FAILED },
                modifier = Modifier.weight(1f).testTag("status_mode_failed"),
              )
              StatusModePill(
                label = "Awaiting Bank",
                icon = Icons.Filled.HourglassTop,
                selected = activeMode == PaymentStatusMode.PENDING,
                activeColor = if (colors.isDark) colors.surfaceContainer else colors.brass,
                iconTint =
                  if (colors.isDark) {
                    if (activeMode == PaymentStatusMode.PENDING) colors.brass else colors.textSecondary
                  } else {
                    if (activeMode == PaymentStatusMode.PENDING) Color.White else colors.textSecondary
                  },
                onClick = { activeMode = PaymentStatusMode.PENDING },
                modifier = Modifier.weight(1f).testTag("status_mode_pending"),
              )
            }
          }
        }

        if (activeMode == PaymentStatusMode.FAILED) {
          // FAILED HERO PRESENTATION
          item {
            if (colors.isDark) {
              Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                // Status Icon Badge with Warm Atmospheric Ember Aura
                Box(
                  modifier = Modifier.size(80.dp),
                  contentAlignment = Alignment.Center,
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(
                          Brush.radialGradient(
                            listOf(colors.terracotta.copy(alpha = 0.24f), Color.Transparent)
                          )
                        )
                  )
                  Box(
                    modifier =
                      Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(colors.surfaceContainer),
                    contentAlignment = Alignment.Center,
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(48.dp)
                          .clip(CircleShape)
                          .background(colors.surfaceElevated),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.CreditCardOff,
                        contentDescription = "Payment declined",
                        tint = colors.terracottaAccent,
                        modifier = Modifier.size(26.dp),
                      )
                    }
                  }
                  Box(
                    modifier =
                      Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 4.dp, bottom = 4.dp)
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF93000A)),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.PriorityHigh,
                      contentDescription = null,
                      tint = colors.errorText,
                      modifier = Modifier.size(14.dp),
                    )
                  }
                }

                // Soft Amber Status Tag
                Surface(
                  shape = RoundedCornerShape(50),
                  color = colors.brassContainer.copy(alpha = 0.30f),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(6.dp)
                          .alpha(pulseAlpha)
                          .clip(CircleShape)
                          .background(colors.brass)
                    )
                    Text(
                      text = "SLOT HELD TEMPORARILY",
                      style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.9.sp),
                      color = colors.brass,
                    )
                  }
                }

                Text(
                  text = "Payment Authorization Unsuccessful",
                  style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                  textAlign = TextAlign.Center,
                )

                Text(
                  text =
                    buildAnnotatedString {
                      append("Your bank declined transaction ")
                      withStyle(SpanStyle(color = colors.textPrimary, fontWeight = FontWeight.SemiBold)) {
                        append("#PZB-89241")
                      }
                      append("\n")
                      withStyle(SpanStyle(color = Color(0xFFA38C85), fontSize = 12.sp)) {
                        append("(Code: ${uiState.checkout.lastPaymentErrorCode})")
                      }
                    },
                  style = MaterialTheme.typography.bodyMedium,
                  color = colors.textSecondary,
                  textAlign = TextAlign.Center,
                )

                // Artisan Oven Slot Reserved Card (Emergency Countdown)
                Surface(
                  shape = RoundedCornerShape(16.dp),
                  color = colors.surfaceContainer,
                  shadowElevation = 4.dp,
                  modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                ) {
                  Box {
                    Box(
                      modifier =
                        Modifier
                          .align(Alignment.TopEnd)
                          .size(100.dp)
                          .background(
                            Brush.radialGradient(
                              listOf(colors.brass.copy(alpha = 0.14f), Color.Transparent)
                            )
                          )
                    )
                    Column(
                      modifier = Modifier.padding(14.dp),
                      verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                      Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                      ) {
                        Box(
                          modifier =
                            Modifier
                              .size(36.dp)
                              .clip(CircleShape)
                              .background(colors.surfaceElevated),
                          contentAlignment = Alignment.Center,
                        ) {
                          Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = null,
                            tint = colors.brass,
                            modifier = Modifier.size(20.dp),
                          )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                          Text(
                            text = "Artisan Oven Slot Reserved",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = colors.textPrimary,
                          )
                          Text(
                            text = "Dough rested & prepped for the 800° hearth",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.textSecondary,
                          )
                        }
                      }

                      Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = colors.surfaceLowest.copy(alpha = 0.65f),
                        modifier = Modifier.fillMaxWidth(),
                      ) {
                        Row(
                          modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                          horizontalArrangement = Arrangement.SpaceBetween,
                          verticalAlignment = Alignment.CenterVertically,
                        ) {
                          Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                          ) {
                            Icon(
                              imageVector = Icons.Filled.Timer,
                              contentDescription = null,
                              tint = colors.brass,
                              modifier = Modifier.size(14.dp),
                            )
                            Text(
                              text = "HOLD EXPIRING",
                              style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.9.sp),
                              color = colors.brass,
                            )
                          }
                          Text(
                            text = "$holdFormatted MINS LEFT",
                            style =
                              MaterialTheme.typography.titleSmall.copy(
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                              ),
                            color = colors.brass,
                          )
                        }
                      }
                    }
                  }
                }
              }
            } else {
              Surface(
                shape = RoundedCornerShape(22.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.terracotta.copy(alpha = 0.3f)),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth(),
              ) {
                Column(
                  modifier = Modifier.padding(20.dp),
                  horizontalAlignment = Alignment.CenterHorizontally,
                  verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(colors.terracottaSoft)
                        .border(1.5.dp, colors.terracotta.copy(alpha = 0.35f), CircleShape),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.CreditCardOff,
                      contentDescription = "Payment declined",
                      tint = colors.terracotta,
                      modifier = Modifier.size(30.dp),
                    )
                  }

                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.brassSoft,
                    border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.4f)),
                  ) {
                    Text(
                      text = "SLOT HELD TEMPORARILY",
                      style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.9.sp),
                      color = colors.brass,
                      modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    )
                  }

                  Text(
                    text = "Payment Authorization Unsuccessful",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = colors.textPrimary,
                    textAlign = TextAlign.Center,
                  )
                  Text(
                    text =
                      "Your bank declined the authorization for $${"%.2f".format(payable)}. No funds were captured from your account.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textSecondary,
                    textAlign = TextAlign.Center,
                  )

                  Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = colors.surfaceContainer,
                    border = BorderStroke(1.dp, colors.borderSubtle),
                  ) {
                    Text(
                      text = "Error Code: ${uiState.checkout.lastPaymentErrorCode}",
                      style = MaterialTheme.typography.labelMedium.copy(fontFamily = FontFamily.Monospace),
                      color = colors.terracotta,
                      modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                  }

                  Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = colors.brandOliveSoft,
                    border = BorderStroke(1.dp, colors.brandOliveText.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth(),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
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
                          modifier = Modifier.size(18.dp),
                        )
                        Text(
                          text = "Hearth Deck #02 Slot Held",
                          style = MaterialTheme.typography.labelLarge,
                          color = colors.brandOliveText,
                        )
                      }
                      Text(
                        text = holdFormatted,
                        style =
                          MaterialTheme.typography.titleSmall.copy(
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.ExtraBold,
                          ),
                        color = colors.terracotta,
                      )
                    }
                  }
                }
              }
            }
          }

          // Suggested Quick Retry Radio Options
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = if (colors.isDark) null else BorderStroke(1.dp, colors.borderSubtle),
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
                  Text(
                    text = "Suggested Quick Retry",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.textPrimary,
                  )
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.sageSoft,
                  ) {
                    Text(
                      text = "INSTANT VERIFICATION",
                      style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp),
                      color = colors.sage,
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                  }
                }

                QuickRetryOptionRow(
                  title =
                    if (colors.isDark) "UPI FastPay (Google Pay / PhonePe)"
                    else "UPI FastPay (alex@okaxis)",
                  subtitle =
                    if (colors.isDark) "99.4% recent authorization rate"
                    else "Highest instant bank approval rate",
                  icon = Icons.Filled.Bolt,
                  selected = retryMethod == PaymentOptionId.UPI_SAVED,
                  onClick = { retryMethod = PaymentOptionId.UPI_SAVED },
                  modifier = Modifier.testTag("retry_option_upi"),
                )
                QuickRetryOptionRow(
                  title = "Alternate Credit / Debit Card",
                  subtitle =
                    if (colors.isDark) "Visa, Mastercard, RuPay & Amex"
                    else "HDFC Bank Visa •• 4829 or add card",
                  icon = Icons.Filled.CreditCard,
                  selected = retryMethod == PaymentOptionId.SAVED_CARD_VISA,
                  onClick = { retryMethod = PaymentOptionId.SAVED_CARD_VISA },
                  modifier = Modifier.testTag("retry_option_card"),
                )
              }
            }
          }

          // Retry Actions
          item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              Button(
                onClick = { onRetryPayment(retryMethod) },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
                modifier = Modifier.fillMaxWidth().height(52.dp).testTag("retry_payment_button"),
              ) {
                Icon(
                  imageVector = Icons.Filled.Refresh,
                  contentDescription = null,
                  tint = colors.onTerracotta,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text =
                    if (colors.isDark) "Retry Payment ($${"%.2f".format(payable)})"
                    else "Retry Payment ($${"%.2f".format(payable)})",
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                  color = colors.onTerracotta,
                )
              }

              if (colors.isDark) {
                Surface(
                  onClick = onReturnToCartReview,
                  shape = RoundedCornerShape(50),
                  color = colors.surfaceContainer,
                  modifier = Modifier.fillMaxWidth().height(48.dp),
                ) {
                  Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.ShoppingCart,
                      contentDescription = null,
                      tint = colors.textPrimary,
                      modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                      text = "Return to Cart Review",
                      style = MaterialTheme.typography.titleSmall,
                      color = colors.textPrimary,
                    )
                  }
                }
              } else {
                OutlinedButton(
                  onClick = onReturnToCartReview,
                  shape = RoundedCornerShape(50),
                  border = BorderStroke(1.dp, colors.borderSubtle),
                  modifier = Modifier.fillMaxWidth().height(48.dp),
                ) {
                  Text(
                    text = "Return to Cart Review",
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.textPrimary,
                  )
                }
              }
            }
          }
        } else {
          // PENDING BANK VERIFICATION VIEW
          item {
            val spin = rememberInfiniteTransition(label = "hourglass_spin")
            val rotation by
              spin.animateFloat(
                initialValue = -12f,
                targetValue = 12f,
                animationSpec = infiniteRepeatable(tween(900, easing = LinearEasing), RepeatMode.Reverse),
                label = "hourglass_tilt",
              )

            Surface(
              shape = RoundedCornerShape(22.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.4f)),
              shadowElevation = 2.dp,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Box(
                  modifier =
                    Modifier
                      .size(64.dp)
                      .clip(CircleShape)
                      .background(colors.brassSoft)
                      .border(1.5.dp, colors.brass.copy(alpha = 0.45f), CircleShape),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.HourglassTop,
                    contentDescription = "Awaiting bank verification",
                    tint = colors.brass,
                    modifier = Modifier.size(30.dp).rotate(rotation),
                  )
                }

                Surface(
                  shape = RoundedCornerShape(50),
                  color = colors.brassSoft,
                  border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.35f)),
                ) {
                  Text(
                    text = "AWAITING BANK SETTLEMENT",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.9.sp),
                    color = colors.brass,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                  )
                }

                Text(
                  text = "Payment Verification In Progress",
                  style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                  color = colors.textPrimary,
                  textAlign = TextAlign.Center,
                )
                Text(
                  text =
                    "Your bank is confirming the webhook settlement with Razorpay. Your kitchen ticket stays reserved.",
                  style = MaterialTheme.typography.bodyMedium,
                  color = colors.textSecondary,
                  textAlign = TextAlign.Center,
                )

                Surface(
                  shape = RoundedCornerShape(14.dp),
                  color = colors.terracottaSoft,
                  border = BorderStroke(1.dp, colors.terracotta.copy(alpha = 0.3f)),
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.WarningAmber,
                      contentDescription = null,
                      tint = if (colors.isDark) colors.terracottaAccent else colors.terracotta,
                      modifier = Modifier.size(18.dp),
                    )
                    Text(
                      text = "Do not pay again — duplicate charges are automatically blocked.",
                      style = MaterialTheme.typography.labelMedium,
                      color = if (colors.isDark) colors.terracottaAccent else colors.terracotta,
                    )
                  }
                }
              }
            }
          }

          // Payment Trace Dossier
          item {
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
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Security,
                    contentDescription = null,
                    tint = accentOlive,
                    modifier = Modifier.size(18.dp),
                  )
                  Text(
                    text = "Payment Trace Dossier",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.textPrimary,
                  )
                }

                HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.6f))

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Text(
                    text = "Transaction ID",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier =
                      Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable {
                          val clipboard =
                            context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                          clipboard.setPrimaryClip(
                            ClipData.newPlainText("Payment Ref", uiState.checkout.lastPaymentReference)
                          )
                          onShowToast("Copied ${uiState.checkout.lastPaymentReference}")
                        }
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                  ) {
                    Text(
                      text = uiState.checkout.lastPaymentReference,
                      style =
                        MaterialTheme.typography.labelLarge.copy(
                          fontFamily = FontFamily.Monospace,
                          fontWeight = FontWeight.Bold,
                        ),
                      color = colors.textPrimary,
                    )
                    Icon(
                      imageVector = Icons.Filled.ContentCopy,
                      contentDescription = "Copy transaction ID",
                      tint = colors.terracotta,
                      modifier = Modifier.size(15.dp),
                    )
                  }
                }

                TraceDossierRow("Network", "HDFC UPI Network")
                TraceDossierRow("Oven Allocation", "Protected (Slot #4 • $holdFormatted)")
                TraceDossierRow("Settlement Amount", "$${"%.2f".format(payable)}")
              }
            }
          }

          // 3-Step Verification Progress
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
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
                    text = "Verification Steps",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.textPrimary,
                  )
                  Text(
                    text = "Step 2 of 3",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.brass,
                  )
                }

                VerificationStepRow("Bank Push Sent", "UPI collect approved", completed = true, active = false)
                VerificationStepRow("Webhook Ack", "Awaiting NPCI clearing response", completed = false, active = true)
                VerificationStepRow("Kitchen Ticket", "Auto-fires oven #02 on settlement", completed = false, active = false)
              }
            }
          }

          // Pending Actions
          item {
            val oliveBtnFg = if (colors.isDark) Color(0xFF263421) else Color.White
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              Button(
                onClick = {
                  if (!checkingWebhook) {
                    checkingWebhook = true
                    scope.launch {
                      delay(1_100)
                      checkingWebhook = false
                      onConfirmWebhookVerified()
                    }
                  }
                },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = accentOlive),
                modifier = Modifier.fillMaxWidth().height(52.dp).testTag("check_verification_button"),
              ) {
                if (checkingWebhook) {
                  CircularProgressIndicator(
                    color = oliveBtnFg,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(18.dp),
                  )
                  Spacer(modifier = Modifier.width(10.dp))
                  Text(
                    text = "Syncing with Bank…",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = oliveBtnFg,
                  )
                } else {
                  Icon(
                    imageVector = Icons.Filled.Refresh,
                    contentDescription = null,
                    tint = oliveBtnFg,
                    modifier = Modifier.size(18.dp),
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Text(
                    text = "Check Verification Status",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = oliveBtnFg,
                  )
                }
              }

              OutlinedButton(
                onClick = onViewOrders,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, colors.borderSubtle),
                modifier = Modifier.fillMaxWidth().height(48.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Storefront,
                  contentDescription = null,
                  tint = colors.textPrimary,
                  modifier = Modifier.size(17.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = "View My Orders",
                  style = MaterialTheme.typography.titleSmall,
                  color = colors.textPrimary,
                )
              }
            }
          }
        }

        // Concierge Support Footer
        item {
          if (colors.isDark) {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surfaceLow,
              modifier = Modifier.fillMaxWidth(),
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
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.SupportAgent,
                      contentDescription = null,
                      tint = colors.sage,
                      modifier = Modifier.size(18.dp),
                    )
                    Text(
                      text = "Need Assistance?",
                      style = MaterialTheme.typography.titleSmall,
                      color = colors.textPrimary,
                    )
                  }
                  Text(
                    text = "Response in < 2m",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFA38C85),
                  )
                }

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Surface(
                    onClick = { onShowToast("Live billing chat opened for #PZB-89241") },
                    shape = RoundedCornerShape(12.dp),
                    color = colors.surface,
                    modifier = Modifier.weight(1f),
                  ) {
                    Row(
                      modifier = Modifier.padding(11.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                      Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = "Concierge live chat",
                        tint = colors.terracottaAccent,
                        modifier = Modifier.size(18.dp),
                      )
                      Column {
                        Text(
                          text = "Concierge",
                          style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                          color = colors.textPrimary,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                          text = "Direct live chat",
                          style = MaterialTheme.typography.bodySmall,
                          color = colors.textSecondary,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis,
                        )
                      }
                    }
                  }

                  Surface(
                    onClick = { onShowToast("Checking NPCI & HDFC Razorpay gateway status…") },
                    shape = RoundedCornerShape(12.dp),
                    color = colors.surface,
                    modifier = Modifier.weight(1f),
                  ) {
                    Row(
                      modifier = Modifier.padding(11.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = "Bank portal status",
                        tint = colors.brass,
                        modifier = Modifier.size(18.dp),
                      )
                      Column {
                        Text(
                          text = "Bank Portal",
                          style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                          color = colors.textPrimary,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                          text = "Check network",
                          style = MaterialTheme.typography.bodySmall,
                          color = colors.textSecondary,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis,
                        )
                      }
                    }
                  }
                }
              }
            }
          } else {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surfaceContainer,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = "Pizzabi Billing Concierge",
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.textPrimary,
                  )
                  Text(
                    text = "Instant refund tracing & slot support",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  Surface(
                    onClick = { onShowToast("Connecting to Pizzabi Billing Support…") },
                    shape = CircleShape,
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.borderSubtle),
                    modifier = Modifier.size(44.dp),
                  ) {
                    Box(contentAlignment = Alignment.Center) {
                      Icon(
                        imageVector = Icons.Filled.Phone,
                        contentDescription = "Call support",
                        tint = colors.textPrimary,
                        modifier = Modifier.size(18.dp),
                      )
                    }
                  }
                  Surface(
                    onClick = { onShowToast("Live billing chat opened for #PZB-89241") },
                    shape = CircleShape,
                    color = colors.terracotta,
                    modifier = Modifier.size(44.dp),
                  ) {
                    Box(contentAlignment = Alignment.Center) {
                      Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = "Chat with support",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp),
                      )
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun StatusModePill(
  label: String,
  icon: ImageVector,
  selected: Boolean,
  activeColor: Color,
  iconTint: Color,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(50),
    color = if (selected) activeColor else Color.Transparent,
    shadowElevation = if (selected && colors.isDark) 2.dp else 0.dp,
    modifier = modifier.height(42.dp),
  ) {
    Row(
      modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp),
      horizontalArrangement = Arrangement.Center,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = iconTint,
        modifier = Modifier.size(16.dp),
      )
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
        color =
          if (selected) {
            if (colors.isDark) colors.textPrimary else Color.White
          } else {
            colors.textSecondary
          },
      )
    }
  }
}

@Composable
private fun QuickRetryOptionRow(
  title: String,
  subtitle: String,
  icon: ImageVector,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val containerBg =
    if (colors.isDark) {
      if (selected) colors.surfaceContainer else colors.surfaceLow
    } else {
      if (selected) colors.terracottaSoft else colors.surfaceContainer
    }
  val radioColor = if (colors.isDark) colors.terracottaAccent else colors.terracotta

  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(14.dp),
    color = containerBg,
    border =
      if (colors.isDark) null
      else BorderStroke(
        width = if (selected) 1.5.dp else 1.dp,
        color = if (selected) colors.terracotta else colors.borderSubtle,
      ),
    modifier = modifier.fillMaxWidth(),
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      if (colors.isDark) {
        Box(
          modifier =
            Modifier
              .size(20.dp)
              .clip(CircleShape)
              .background(if (selected) radioColor else colors.surfaceElevated),
          contentAlignment = Alignment.Center,
        ) {
          if (selected) {
            Box(
              modifier =
                Modifier
                  .size(8.dp)
                  .clip(CircleShape)
                  .background(Color(0xFF5B1A03))
            )
          }
        }
      } else {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = if (selected) colors.terracotta else colors.textSecondary,
          modifier = Modifier.size(20.dp),
        )
      }
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          color = colors.textPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color =
            if (colors.isDark && selected) colors.sage
            else colors.textSecondary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
      if (colors.isDark) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = colors.textSecondary,
          modifier = Modifier.size(20.dp),
        )
      } else {
        RadioButton(
          selected = selected,
          onClick = onClick,
          colors = RadioButtonDefaults.colors(selectedColor = colors.terracotta),
        )
      }
    }
  }
}

@Composable
private fun TraceDossierRow(label: String, value: String) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(text = label, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
    Text(
      text = value,
      style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
      color = colors.textPrimary,
    )
  }
}

@Composable
private fun VerificationStepRow(
  title: String,
  subtitle: String,
  completed: Boolean,
  active: Boolean,
) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    Box(
      modifier =
        Modifier
          .size(28.dp)
          .clip(CircleShape)
          .background(
            when {
              completed -> colors.sage
              active -> colors.brass
              else -> colors.surfaceContainer
            }
          ),
      contentAlignment = Alignment.Center,
    ) {
      if (completed) {
        Icon(
          imageVector = Icons.Filled.Check,
          contentDescription = null,
          tint = if (colors.isDark) Color(0xFF263421) else Color.White,
          modifier = Modifier.size(16.dp),
        )
      } else {
        Icon(
          imageVector = Icons.Filled.Schedule,
          contentDescription = null,
          tint =
            if (active) {
              if (colors.isDark) colors.onBrassContainer else Color.White
            } else {
              colors.textSecondary
            },
          modifier = Modifier.size(15.dp),
        )
      }
    }
    Column(modifier = Modifier.weight(1f)) {
      Text(text = title, style = MaterialTheme.typography.titleSmall, color = colors.textPrimary)
      Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
    }
  }
}
