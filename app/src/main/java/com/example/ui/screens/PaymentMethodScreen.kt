package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PaymentOptionId
import com.example.model.PaymentSimulationOutcome
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun PaymentMethodScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onSelectPaymentOption: (PaymentOptionId) -> Unit,
  onSelectSimulationOutcome: (PaymentSimulationOutcome) -> Unit,
  onProceedToPay: () -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val selectedOption = uiState.checkout.selectedPaymentOption
  val selectedOutcome = uiState.checkout.paymentSimulationOutcome
  val pricing = uiState.pricing
  val payable = if (pricing.totalPayable > 0) pricing.totalPayable else 54.48
  val itemCount = if (pricing.itemCount > 0) pricing.itemCount else 3
  val itemsPreview =
    if (uiState.cartItems.isNotEmpty()) {
      uiState.cartItems.joinToString(", ") { "${it.quantity}x ${it.name}" }
    } else {
      "1x Hot Honey Pepperoni, 1x Margherita, 1x Garlic Knots"
    }

  var cardCvv by remember { mutableStateOf("429") }
  var cvvVisible by remember { mutableStateOf(false) }
  var showAllBanks by remember { mutableStateOf(false) }
  var showAddCardDialog by remember { mutableStateOf(false) }
  var addedCardLast4 by remember { mutableStateOf<String?>(null) }

  val accentOlive = if (colors.isDark) colors.sage else colors.brandOlive

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.fillMaxSize().widthIn(max = 640.dp)) {
      PizzabiStackTopBar(
        title = "Payment Method",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )

      Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 124.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          // 1. Order Reference & ETA Pill
          item {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Surface(
                shape = RoundedCornerShape(50),
                color = if (colors.isDark) colors.surfaceContainer else colors.surface,
                border = if (colors.isDark) null else BorderStroke(1.dp, colors.borderSubtle),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  if (colors.isDark) {
                    Icon(
                      imageVector = Icons.Filled.CheckCircle,
                      contentDescription = null,
                      tint = colors.sage,
                      modifier = Modifier.size(15.dp),
                    )
                  } else {
                    Box(
                      modifier = Modifier.size(7.dp).clip(CircleShape).background(colors.terracotta)
                    )
                  }
                  Text(
                    text = if (colors.isDark) "KITCHEN ORDER #PZB-89241" else "Kitchen Order #PZB-89241",
                    style =
                      MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = if (colors.isDark) 0.7.sp else 0.sp,
                      ),
                    color = if (colors.isDark) colors.sage else colors.textPrimary,
                  )
                }
              }
              Surface(
                shape = RoundedCornerShape(50),
                color = if (colors.isDark) colors.surface else Color.Transparent,
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = if (colors.isDark) 10.dp else 0.dp, vertical = 5.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Icon(
                    imageVector = if (colors.isDark) Icons.Filled.Timer else Icons.Filled.Schedule,
                    contentDescription = null,
                    tint = if (colors.isDark) colors.brass else accentOlive,
                    modifier = Modifier.size(15.dp),
                  )
                  Text(
                    text = if (uiState.checkout.isCurbsidePickup) "20 min" else "25–35 min",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (colors.isDark) colors.brass else colors.textSecondary,
                  )
                }
              }
            }
          }

          // 2. Hero Amount Due Card
          item {
            if (colors.isDark) {
              Surface(
                shape = RoundedCornerShape(18.dp),
                color = colors.surfaceContainer,
                shadowElevation = 4.dp,
                modifier = Modifier.fillMaxWidth(),
              ) {
                Column(
                  modifier = Modifier.padding(16.dp),
                  verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                  ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                      Text(
                        text = "AMOUNT DUE",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                        color = colors.textSecondary,
                      )
                      Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                      ) {
                        Text(
                          text = "$${"%.2f".format(payable)}",
                          style =
                            MaterialTheme.typography.displaySmall.copy(
                              fontWeight = FontWeight.ExtraBold
                            ),
                          color = colors.textPrimary,
                        )
                        Text(
                          text =
                            if (uiState.checkout.isCurbsidePickup) "(incl. 10% pickup)"
                            else "(incl. taxes & delivery)",
                          style = MaterialTheme.typography.bodySmall,
                          color = colors.textSecondary,
                          modifier = Modifier.padding(bottom = 6.dp),
                        )
                      }
                    }
                    Box(
                      modifier =
                        Modifier
                          .size(40.dp)
                          .clip(CircleShape)
                          .background(colors.surfaceElevated),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.ReceiptLong,
                        contentDescription = null,
                        tint = colors.terracottaAccent,
                        modifier = Modifier.size(20.dp),
                      )
                    }
                  }

                  Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = colors.surface,
                    modifier = Modifier.fillMaxWidth(),
                  ) {
                    Column(
                      modifier = Modifier.padding(12.dp),
                      verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                      ) {
                        Text(
                          text = "$itemCount Artisanal Items for ${uiState.account.fullName}",
                          style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                          color = colors.sage,
                        )
                        Text(
                          text = "Table #04",
                          style = MaterialTheme.typography.labelSmall,
                          color = colors.brass,
                        )
                      }
                      Text(
                        text = itemsPreview,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                      )
                    }
                  }

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = colors.surface,
                    ) {
                      Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                      ) {
                        Icon(
                          imageVector = Icons.Filled.LocalFireDepartment,
                          contentDescription = null,
                          tint = colors.terracottaAccent,
                          modifier = Modifier.size(15.dp),
                        )
                        Text(
                          text =
                            if (uiState.checkout.isCurbsidePickup) "Direct Hearth • 20 mins"
                            else "Direct Kitchen Dispatch • 25–35 mins",
                          style = MaterialTheme.typography.labelMedium,
                          color = colors.textPrimary,
                        )
                      }
                    }
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.VerifiedUser,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(14.dp),
                      )
                      Text(
                        text = "256-bit SSL",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.textSecondary,
                      )
                    }
                  }
                }
              }
            } else {
              Surface(
                shape = RoundedCornerShape(20.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.borderSubtle),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth(),
              ) {
                Column {
                  Box(
                    modifier =
                      Modifier
                        .fillMaxWidth()
                        .background(
                          Brush.horizontalGradient(
                            colors = listOf(Color(0xFF263A30), Color(0xFF334C3F))
                          )
                        )
                        .padding(18.dp)
                  ) {
                    Row(
                      modifier = Modifier.fillMaxWidth(),
                      horizontalArrangement = Arrangement.SpaceBetween,
                      verticalAlignment = Alignment.CenterVertically,
                    ) {
                      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                          text = "AMOUNT DUE",
                          style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.2.sp),
                          color = Color.White.copy(alpha = 0.72f),
                        )
                        Text(
                          text = "$${"%.2f".format(payable)}",
                          style =
                            MaterialTheme.typography.displaySmall.copy(
                              fontWeight = FontWeight.ExtraBold
                            ),
                          color = Color.White,
                        )
                        Text(
                          text =
                            if (uiState.checkout.isCurbsidePickup) {
                              "(incl. taxes & 10% pickup bonus)"
                            } else {
                              "(incl. taxes & thermal delivery)"
                            },
                          style = MaterialTheme.typography.bodySmall,
                          color = Color.White.copy(alpha = 0.78f),
                        )
                      }
                      Box(
                        modifier =
                          Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.White.copy(alpha = 0.14f))
                            .border(
                              1.dp,
                              Color.White.copy(alpha = 0.22f),
                              RoundedCornerShape(14.dp),
                            ),
                        contentAlignment = Alignment.Center,
                      ) {
                        Icon(
                          imageVector = Icons.Filled.LocalFireDepartment,
                          contentDescription = null,
                          tint = Color(0xFFFCD34D),
                          modifier = Modifier.size(26.dp),
                        )
                      }
                    }
                  }

                  Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Text(
                      text = "$itemCount artisanal items for Alex Rivera",
                      style = MaterialTheme.typography.titleSmall,
                      color = colors.textPrimary,
                    )
                    Text(
                      text = itemsPreview,
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                      maxLines = 2,
                      overflow = TextOverflow.Ellipsis,
                    )
                    HorizontalDivider(
                      color = colors.borderSubtle.copy(alpha = 0.6f),
                      modifier = Modifier.padding(vertical = 4.dp),
                    )
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.VerifiedUser,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(16.dp),
                      )
                      Text(
                        text =
                          if (uiState.checkout.isCurbsidePickup) {
                            "Direct Hearth #04 Dispatch • Ready in 20 mins"
                          } else {
                            "Direct Kitchen Dispatch • Est. 25–35 mins"
                          },
                        style = MaterialTheme.typography.labelMedium,
                        color = accentOlive,
                      )
                    }
                  }
                }
              }
            }
          }

          // 3. Razorpay Verified Gateway Banner
          item {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surfaceContainer,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Box(
                  modifier =
                    Modifier
                      .size(38.dp)
                      .clip(RoundedCornerShape(10.dp))
                      .background(colors.brandOliveSoft),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.Shield,
                    contentDescription = null,
                    tint = colors.brandOliveText,
                    modifier = Modifier.size(20.dp),
                  )
                }
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = "Razorpay Verified Gateway",
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.textPrimary,
                  )
                  Text(
                    text = "256-bit SSL Encrypted & Insured Session",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                  )
                }
                Surface(
                  shape = RoundedCornerShape(50),
                  color = colors.sageSoft,
                  border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.35f)),
                ) {
                  Text(
                    text = "SECURE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = colors.sage,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  )
                }
              }
            }
          }

          // 4. Section A: UPI / Instant Pay
          item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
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
                    imageVector = Icons.Filled.Bolt,
                    contentDescription = null,
                    tint = colors.terracotta,
                    modifier = Modifier.size(18.dp),
                  )
                  Text(
                    text = "UPI / Instant Pay",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.textPrimary,
                  )
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.terracottaSoft,
                  ) {
                    Text(
                      text = "FASTEST",
                      style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                      color = colors.terracotta,
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    )
                  }
                }
                Text(
                  text = "Zero Surcharges",
                  style = MaterialTheme.typography.labelMedium,
                  color = colors.sage,
                )
              }

              // 3-Column Instant App Mosaic
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                UpiAppTile(
                  label = "Google Pay",
                  icon = Icons.Filled.QrCode2,
                  selected = selectedOption == PaymentOptionId.UPI_GPAY,
                  onClick = { onSelectPaymentOption(PaymentOptionId.UPI_GPAY) },
                  modifier = Modifier.weight(1f).testTag("pay_upi_gpay"),
                )
                UpiAppTile(
                  label = "PhonePe",
                  icon = Icons.Filled.Smartphone,
                  selected = selectedOption == PaymentOptionId.UPI_PHONEPE,
                  onClick = { onSelectPaymentOption(PaymentOptionId.UPI_PHONEPE) },
                  modifier = Modifier.weight(1f).testTag("pay_upi_phonepe"),
                )
                UpiAppTile(
                  label = "Paytm UPI",
                  icon = Icons.Filled.AccountBalanceWallet,
                  selected = selectedOption == PaymentOptionId.UPI_PAYTM,
                  onClick = { onSelectPaymentOption(PaymentOptionId.UPI_PAYTM) },
                  modifier = Modifier.weight(1f).testTag("pay_upi_paytm"),
                )
              }

              // Saved UPI ID Card
              val savedUpiSelected = selectedOption == PaymentOptionId.UPI_SAVED
              Surface(
                onClick = { onSelectPaymentOption(PaymentOptionId.UPI_SAVED) },
                shape = RoundedCornerShape(16.dp),
                color = colors.surface,
                border =
                  BorderStroke(
                    width = if (savedUpiSelected) 2.dp else 1.dp,
                    color = if (savedUpiSelected) colors.terracotta else colors.borderSubtle,
                  ),
                modifier = Modifier.fillMaxWidth().testTag("pay_upi_saved"),
              ) {
                Row(
                  modifier = Modifier.padding(14.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(if (savedUpiSelected) colors.terracottaSoft else colors.surfaceContainer),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Bolt,
                      contentDescription = null,
                      tint = if (savedUpiSelected) colors.terracotta else colors.textSecondary,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                  Column(modifier = Modifier.weight(1f)) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                      Text(
                        text = "alex@okaxis",
                        style = MaterialTheme.typography.titleSmall.copy(fontFamily = FontFamily.Monospace),
                        color = colors.textPrimary,
                      )
                      Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = colors.sageSoft,
                      ) {
                        Text(
                          text = "VERIFIED",
                          style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                          color = colors.sage,
                          modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                        )
                      }
                    }
                    Text(
                      text = "Axis Bank Instant Node • Ready",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                  SelectionCheckDot(selected = savedUpiSelected)
                }
              }
            }
          }

          // 5. Section B: Cards in Razorpay Vault
          item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = "Cards in Razorpay Vault",
                  style = MaterialTheme.typography.titleMedium,
                  color = colors.textPrimary,
                )
                Surface(
                  shape = RoundedCornerShape(6.dp),
                  color = colors.surfaceContainer,
                  border = BorderStroke(1.dp, colors.borderSubtle),
                ) {
                  Text(
                    text = "PCI-DSS",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textSecondary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  )
                }
              }

              val cardSelected = selectedOption == PaymentOptionId.SAVED_CARD_VISA
              Surface(
                onClick = { onSelectPaymentOption(PaymentOptionId.SAVED_CARD_VISA) },
                shape = RoundedCornerShape(18.dp),
                color = colors.surface,
                border =
                  BorderStroke(
                    width = if (cardSelected) 2.dp else 1.dp,
                    color = if (cardSelected) colors.terracotta else colors.borderSubtle,
                  ),
                modifier = Modifier.fillMaxWidth().testTag("pay_saved_card_visa"),
              ) {
                Column(
                  modifier = Modifier.padding(14.dp),
                  verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(44.dp)
                          .clip(RoundedCornerShape(12.dp))
                          .background(colors.brandOliveSoft),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.CreditCard,
                        contentDescription = null,
                        tint = colors.brandOliveText,
                        modifier = Modifier.size(22.dp),
                      )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                      Text(
                        text =
                          addedCardLast4?.let { "HDFC Bank Visa •• $it" }
                            ?: "HDFC Bank Visa •• 4829",
                        style = MaterialTheme.typography.titleSmall,
                        color = colors.textPrimary,
                      )
                      Text(
                        text = "Expires 08/27 • Alex Rivera",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                      )
                    }
                    SelectionCheckDot(selected = cardSelected)
                  }

                  AnimatedVisibility(visible = cardSelected) {
                    Row(
                      modifier =
                        Modifier
                          .fillMaxWidth()
                          .clip(RoundedCornerShape(12.dp))
                          .background(colors.surfaceContainer)
                          .padding(horizontal = 12.dp, vertical = 10.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                      Column(modifier = Modifier.weight(1f)) {
                        Text(
                          text = "Security Verification (CVV)",
                          style = MaterialTheme.typography.labelMedium,
                          color = colors.textPrimary,
                        )
                        Text(
                          text = "Encrypted via Razorpay Vault",
                          style = MaterialTheme.typography.bodySmall,
                          color = colors.textSecondary,
                        )
                      }
                      OutlinedTextField(
                        value = cardCvv,
                        onValueChange = { next ->
                          if (next.length <= 4 && next.all { it.isDigit() }) cardCvv = next
                        },
                        singleLine = true,
                        visualTransformation =
                          if (cvvVisible) VisualTransformation.None
                          else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        trailingIcon = {
                          IconButton(onClick = { cvvVisible = !cvvVisible }) {
                            Icon(
                              imageVector =
                                if (cvvVisible) Icons.Filled.VisibilityOff
                                else Icons.Filled.Visibility,
                              contentDescription = "Toggle CVV visibility",
                              modifier = Modifier.size(18.dp),
                            )
                          }
                        },
                        colors =
                          OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = accentOlive,
                            unfocusedBorderColor = colors.borderSubtle,
                            focusedContainerColor = colors.surface,
                            unfocusedContainerColor = colors.surface,
                          ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.width(114.dp).testTag("card_cvv_input"),
                      )
                    }
                  }
                }
              }

              Surface(
                onClick = { showAddCardDialog = true },
                shape = RoundedCornerShape(14.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.borderSubtle),
                modifier = Modifier.fillMaxWidth().height(50.dp).testTag("add_new_card_button"),
              ) {
                Row(
                  modifier = Modifier.fillMaxSize(),
                  horizontalArrangement = Arrangement.Center,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Icon(
                    imageVector = Icons.Filled.AddCircleOutline,
                    contentDescription = null,
                    tint = colors.terracotta,
                    modifier = Modifier.size(19.dp),
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Text(
                    text = "Add New Debit / Credit Card",
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.terracotta,
                  )
                }
              }
            }
          }

          // 6. Section C: Net Banking
          item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              Text(
                text = "Net Banking",
                style = MaterialTheme.typography.titleMedium,
                color = colors.textPrimary,
              )
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                BankTile(
                  code = "HDFC",
                  selected = selectedOption == PaymentOptionId.NET_HDFC,
                  onClick = { onSelectPaymentOption(PaymentOptionId.NET_HDFC) },
                  modifier = Modifier.weight(1f),
                )
                BankTile(
                  code = "ICICI",
                  selected = selectedOption == PaymentOptionId.NET_ICICI,
                  onClick = { onSelectPaymentOption(PaymentOptionId.NET_ICICI) },
                  modifier = Modifier.weight(1f),
                )
                BankTile(
                  code = "SBI",
                  selected = selectedOption == PaymentOptionId.NET_SBI,
                  onClick = { onSelectPaymentOption(PaymentOptionId.NET_SBI) },
                  modifier = Modifier.weight(1f),
                )
                BankTile(
                  code = "Axis",
                  selected = selectedOption == PaymentOptionId.NET_AXIS,
                  onClick = { onSelectPaymentOption(PaymentOptionId.NET_AXIS) },
                  modifier = Modifier.weight(1f),
                )
              }

              Surface(
                onClick = { showAllBanks = !showAllBanks },
                shape = RoundedCornerShape(14.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.borderSubtle),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Text(
                      text = "View All 50+ Supported Banks",
                      style = MaterialTheme.typography.titleSmall,
                      color = colors.textPrimary,
                    )
                    Icon(
                      imageVector =
                        if (showAllBanks) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                      contentDescription = "Expand banks",
                      tint = colors.textSecondary,
                    )
                  }
                  AnimatedVisibility(visible = showAllBanks) {
                    Column(
                      modifier = Modifier.padding(top = 10.dp),
                      verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                      listOf(
                        "Kotak Mahindra Bank" to PaymentOptionId.NET_HDFC,
                        "Chase Premier Online" to PaymentOptionId.NET_ICICI,
                        "Citi Direct Banking" to PaymentOptionId.NET_SBI,
                        "IndusInd NetBanking" to PaymentOptionId.NET_AXIS,
                      ).forEach { (bankName, mappedOption) ->
                        Surface(
                          onClick = {
                            onSelectPaymentOption(mappedOption)
                            onShowToast("Selected $bankName via Razorpay NetBanking")
                          },
                          shape = RoundedCornerShape(10.dp),
                          color = colors.surfaceContainer,
                          modifier = Modifier.fillMaxWidth(),
                        ) {
                          Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                          ) {
                            Text(
                              text = bankName,
                              style = MaterialTheme.typography.bodyMedium,
                              color = colors.textPrimary,
                            )
                            Text(
                              text = "Instant",
                              style = MaterialTheme.typography.labelSmall,
                              color = colors.sage,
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

          // 7. Section D: Doorstep Settlement
          item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              Text(
                text = "Doorstep Settlement",
                style = MaterialTheme.typography.titleMedium,
                color = colors.textPrimary,
              )
              val codSelected = selectedOption == PaymentOptionId.COD_CONTACTLESS
              Surface(
                onClick = { onSelectPaymentOption(PaymentOptionId.COD_CONTACTLESS) },
                shape = RoundedCornerShape(16.dp),
                color = colors.surface,
                border =
                  BorderStroke(
                    width = if (codSelected) 2.dp else 1.dp,
                    color = if (codSelected) colors.terracotta else colors.borderSubtle,
                  ),
                modifier = Modifier.fillMaxWidth().testTag("pay_cod_contactless"),
              ) {
                Row(
                  modifier = Modifier.padding(14.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(colors.brassSoft),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.QrCodeScanner,
                      contentDescription = null,
                      tint = colors.brass,
                      modifier = Modifier.size(21.dp),
                    )
                  }
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = "Pay on Delivery (Contactless)",
                      style = MaterialTheme.typography.titleSmall,
                      color = colors.textPrimary,
                    )
                    Text(
                      text = "Courier carries an encrypted dynamic UPI QR code or accepts cash.",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                  SelectionCheckDot(selected = codSelected)
                }
              }
            }
          }

          // 8. Gateway Verification Outcome Selector (for testing Failed / Pending / Slot Timeout)
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surfaceContainer,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Payments,
                    contentDescription = null,
                    tint = accentOlive,
                    modifier = Modifier.size(17.dp),
                  )
                  Text(
                    text = "GATEWAY RESPONSE SCENARIO",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.9.sp),
                    color = colors.textSecondary,
                  )
                }
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  PaymentSimulationOutcome.entries.forEach { outcome ->
                    val active = selectedOutcome == outcome
                    Surface(
                      onClick = { onSelectSimulationOutcome(outcome) },
                      shape = RoundedCornerShape(50),
                      color = if (active) accentOlive else colors.surface,
                      border =
                        BorderStroke(
                          1.dp,
                          if (active) accentOlive else colors.borderSubtle,
                        ),
                      modifier = Modifier.weight(1f).testTag("sim_outcome_${outcome.name}"),
                    ) {
                      Text(
                        text =
                          when (outcome) {
                            PaymentSimulationOutcome.SUCCESS -> "Approved"
                            PaymentSimulationOutcome.FAILED -> "Declined"
                            PaymentSimulationOutcome.PENDING_BANK -> "Webhook"
                            PaymentSimulationOutcome.SLOT_EXPIRED -> "Expired"
                          },
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                        color =
                          if (active) {
                            if (colors.isDark) Color(0xFF263421) else Color.White
                          } else {
                            colors.textSecondary
                          },
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 7.dp),
                      )
                    }
                  }
                }
              }
            }
          }

          // 9. Crispy Crust Guarantee Assurance Card
          item {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = if (colors.isDark) colors.surfaceLow else colors.sageSoft,
              border =
                if (colors.isDark) null
                else BorderStroke(1.dp, colors.sage.copy(alpha = 0.3f)),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Box(
                  modifier =
                    Modifier
                      .size(34.dp)
                      .clip(CircleShape)
                      .background(colors.sageSoft),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = null,
                    tint = colors.sage,
                    modifier = Modifier.size(18.dp),
                  )
                }
                Column {
                  Text(
                    text = "Crispy Crust Guarantee",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (colors.isDark) colors.sage else colors.brandOliveText,
                  )
                  Text(
                    text =
                      if (colors.isDark) {
                        "Each pie travels in ventilated stone-wool insulation boxes. Re-baked or refunded if crispness drops."
                      } else {
                        "Your 850°F hearth ticket dispatches only after instant confirmation."
                      },
                    style = MaterialTheme.typography.bodySmall,
                    color =
                      if (colors.isDark) colors.textSecondary
                      else colors.brandOliveText.copy(alpha = 0.85f),
                  )
                }
              }
            }
          }
        }

        // Sticky Bottom Checkout CTA
        Surface(
          color =
            if (colors.isDark) colors.surfaceLowest.copy(alpha = 0.94f)
            else colors.surface.copy(alpha = 0.98f),
          shadowElevation = 10.dp,
          modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
        ) {
          Column(modifier = Modifier.navigationBarsPadding()) {
            HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.7f))
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              Column {
                Text(
                  text = "Payable Total",
                  style = MaterialTheme.typography.labelSmall,
                  color = colors.textSecondary,
                )
                Text(
                  text = "$${"%.2f".format(payable)}",
                  style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                  color = if (colors.isDark) colors.brass else colors.textPrimary,
                )
              }

              Button(
                onClick = {
                  if (selectedOption == PaymentOptionId.SAVED_CARD_VISA && cardCvv.length < 3) {
                    onShowToast("Enter your 3-digit CVV to continue")
                  } else {
                    onProceedToPay()
                  }
                },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
                modifier = Modifier.weight(1f).height(52.dp).testTag("pay_securely_button"),
              ) {
                Icon(
                  imageVector = Icons.Filled.Lock,
                  contentDescription = null,
                  tint = colors.onTerracotta,
                  modifier = Modifier.size(17.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text =
                    if (selectedOption == PaymentOptionId.COD_CONTACTLESS) {
                      "Confirm Order ($${"%.2f".format(payable)})"
                    } else {
                      "Pay $${"%.2f".format(payable)} Securely"
                    },
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                  color = colors.onTerracotta,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                  contentDescription = null,
                  tint = colors.onTerracotta,
                  modifier = Modifier.size(17.dp),
                )
              }
            }
          }
        }
      }
    }
  }

  if (showAddCardDialog) {
    var cardNum by remember { mutableStateOf("4532 8819 2044 9104") }
    var cardExpiry by remember { mutableStateOf("11/29") }
    AlertDialog(
      onDismissRequest = { showAddCardDialog = false },
      containerColor = colors.surface,
      title = { Text("Add Card to Razorpay Vault", color = colors.textPrimary) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = cardNum,
            onValueChange = { if (it.length <= 19) cardNum = it },
            label = { Text("Card Number") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
          OutlinedTextField(
            value = cardExpiry,
            onValueChange = { if (it.length <= 5) cardExpiry = it },
            label = { Text("Expiry (MM/YY)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
        }
      },
      confirmButton = {
        TextButton(
          onClick = {
            val digits = cardNum.filter { it.isDigit() }
            if (digits.length >= 4) {
              addedCardLast4 = digits.takeLast(4)
              onSelectPaymentOption(PaymentOptionId.SAVED_CARD_VISA)
              onShowToast("Visa •• ${digits.takeLast(4)} vaulted securely")
            }
            showAddCardDialog = false
          }
        ) {
          Text("Save Card", color = colors.terracotta, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showAddCardDialog = false }) {
          Text("Cancel", color = colors.textSecondary)
        }
      },
    )
  }
}

@Composable
private fun UpiAppTile(
  label: String,
  icon: ImageVector,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(16.dp),
    color = if (selected) colors.terracottaSoft else colors.surface,
    border =
      BorderStroke(
        width = if (selected) 2.dp else 1.dp,
        color = if (selected) colors.terracotta else colors.borderSubtle,
      ),
    modifier = modifier.height(84.dp),
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(8.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = label,
        tint = if (selected) colors.terracotta else colors.textPrimary,
        modifier = Modifier.size(24.dp),
      )
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
        color = if (selected) colors.terracotta else colors.textPrimary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
private fun BankTile(
  code: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(14.dp),
    color = if (selected) colors.brandOliveSoft else colors.surface,
    border =
      BorderStroke(
        width = if (selected) 2.dp else 1.dp,
        color = if (selected) colors.terracotta else colors.borderSubtle,
      ),
    modifier = modifier.height(74.dp),
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(6.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
    ) {
      Icon(
        imageVector = Icons.Filled.AccountBalance,
        contentDescription = code,
        tint = if (selected) colors.terracotta else colors.textSecondary,
        modifier = Modifier.size(20.dp),
      )
      Spacer(modifier = Modifier.height(5.dp))
      Text(
        text = code,
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
        color = colors.textPrimary,
      )
    }
  }
}

@Composable
private fun SelectionCheckDot(selected: Boolean) {
  val colors = MaterialTheme.pizzabiColors
  val activeBg = if (colors.isDark) colors.terracottaAccent else colors.terracotta
  val checkTint = if (colors.isDark) Color(0xFF5B1A03) else Color.White
  Box(
    modifier =
      Modifier
        .size(22.dp)
        .clip(CircleShape)
        .background(if (selected) activeBg else Color.Transparent)
        .border(
          width = 2.dp,
          color = if (selected) activeBg else colors.borderSubtle,
          shape = CircleShape,
        ),
    contentAlignment = Alignment.Center,
  ) {
    if (selected) {
      Icon(
        imageVector = Icons.Filled.Check,
        contentDescription = null,
        tint = checkTint,
        modifier = Modifier.size(14.dp),
      )
    }
  }
}
