package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TimerOff
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PizzabiCatalog
import com.example.model.MenuItem
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun OvenSlotExpiredScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onExploreMenu: () -> Unit,
  onQuickAddItem: (MenuItem) -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val popularDeck =
    listOfNotNull(
      PizzabiCatalog.menuItems.firstOrNull { it.id == "hot_honey_pepperoni" },
      PizzabiCatalog.menuItems.firstOrNull { it.id == "margherita" },
      PizzabiCatalog.menuItems.firstOrNull { it.id == "garlic_herb_knots" },
    )
  val addedDeckIds = remember { mutableStateMapOf<String, Boolean>() }

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.fillMaxSize().widthIn(max = 640.dp)) {
      PizzabiStackTopBar(
        title = "Oven Slot Expired",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )

      LazyColumn(
        modifier = Modifier.weight(1f).fillMaxWidth().navigationBarsPadding(),
        contentPadding =
          PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 36.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        // 1. Custom Brick Oven Illustration + Empty State Hero
        item {
          Surface(
            shape = RoundedCornerShape(24.dp),
            color = if (colors.isDark) colors.background else colors.surface,
            border = if (colors.isDark) null else BorderStroke(1.dp, colors.borderSubtle),
            shadowElevation = if (colors.isDark) 0.dp else 2.dp,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Box {
              if (colors.isDark) {
                Box(
                  modifier =
                    Modifier
                      .align(Alignment.TopCenter)
                      .size(210.dp)
                      .background(
                        Brush.radialGradient(
                          listOf(colors.terracotta.copy(alpha = 0.12f), Color.Transparent)
                        )
                      )
                )
              }

              Column(
                modifier = Modifier.padding(horizontal = if (colors.isDark) 8.dp else 20.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Box(
                  modifier =
                    Modifier.size(
                      width = if (colors.isDark) 132.dp else 210.dp,
                      height = if (colors.isDark) 128.dp else 152.dp,
                    ),
                  contentAlignment = Alignment.Center,
                ) {
                  if (colors.isDark) {
                    Box(
                      modifier =
                        Modifier
                          .size(114.dp)
                          .clip(CircleShape)
                          .background(colors.surfaceContainer.copy(alpha = 0.85f)),
                      contentAlignment = Alignment.Center,
                    ) {
                      BrickOvenIllustration(isDark = true, modifier = Modifier.fillMaxSize().padding(4.dp))
                    }
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = colors.surfaceElevated,
                      shadowElevation = 3.dp,
                      modifier = Modifier.align(Alignment.BottomCenter),
                    ) {
                      Row(
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                      ) {
                        Icon(
                          imageVector = Icons.Filled.TimerOff,
                          contentDescription = "15m Expired",
                          tint = colors.brass,
                          modifier = Modifier.size(13.dp),
                        )
                        Text(
                          text = "15M EXPIRED",
                          style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.7.sp),
                          color = colors.brass,
                        )
                      }
                    }
                  } else {
                    BrickOvenIllustration(isDark = false, modifier = Modifier.fillMaxSize())
                    Surface(
                      shape = CircleShape,
                      color = colors.terracotta,
                      border = BorderStroke(2.5.dp, colors.surface),
                      shadowElevation = 4.dp,
                      modifier = Modifier.align(Alignment.TopEnd).size(42.dp),
                    ) {
                      Box(contentAlignment = Alignment.Center) {
                        Icon(
                          imageVector = Icons.Filled.TimerOff,
                          contentDescription = "Oven slot timer expired",
                          tint = Color.White,
                          modifier = Modifier.size(22.dp),
                        )
                      }
                    }
                  }
                }

                Surface(
                  shape = RoundedCornerShape(50),
                  color = if (colors.isDark) colors.surfaceContainer else colors.terracottaSoft,
                  border =
                    if (colors.isDark) null
                    else BorderStroke(1.dp, colors.terracotta.copy(alpha = 0.3f)),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    if (colors.isDark) {
                      Box(
                        modifier = Modifier.size(6.dp).clip(CircleShape).background(colors.brass)
                      )
                    }
                    Text(
                      text = "SLOT TIMER EXPIRED",
                      style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                      color = if (colors.isDark) colors.brass else colors.terracotta,
                    )
                  }
                }

                Text(
                  text = "Oven Spot Released",
                  style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                  color = colors.textPrimary,
                  textAlign = TextAlign.Center,
                )
                Text(
                  text =
                    if (colors.isDark) {
                      "Your reserved baking slot has timed out. At Pizzabi, we reserve dedicated deck space in our 850°F oak ovens for 15 minutes to guarantee synchronous baking. Your slot was released to the next order in queue."
                    } else {
                      "Your 15-minute checkout hold timed out so fresh dough stays at peak fermentation. No payment was captured."
                    },
                  style = MaterialTheme.typography.bodyMedium,
                  color = colors.textSecondary,
                  textAlign = TextAlign.Center,
                )

                Button(
                  onClick = onExploreMenu,
                  shape = RoundedCornerShape(50),
                  colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
                  modifier = Modifier.fillMaxWidth().height(52.dp).testTag("explore_menu_from_expired"),
                ) {
                  Icon(
                    imageVector = Icons.Filled.RestaurantMenu,
                    contentDescription = null,
                    tint = colors.onTerracotta,
                    modifier = Modifier.size(18.dp),
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Text(
                    text = "Explore Wood-Fired Menu",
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
              }
            }
          }
        }

        // 2. Always Baked Fresh Guarantee Banner
        item {
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = if (colors.isDark) colors.surface else colors.sageSoft,
            border = if (colors.isDark) null else BorderStroke(1.dp, colors.sage.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              if (colors.isDark) {
                Box(
                  modifier = Modifier.size(40.dp).clip(CircleShape).background(colors.sageSoft),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.Verified,
                    contentDescription = null,
                    tint = colors.sage,
                    modifier = Modifier.size(20.dp),
                  )
                }
              } else {
                Icon(
                  imageVector = Icons.Filled.Verified,
                  contentDescription = null,
                  tint = colors.sage,
                )
              }
              Column {
                Text(
                  text = "Always Baked Fresh",
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                  color = if (colors.isDark) colors.textPrimary else colors.brandOliveText,
                )
                Text(
                  text = "100% Wild Sourdough Fermentation Guarantee",
                  style = MaterialTheme.typography.bodySmall,
                  color =
                    if (colors.isDark) colors.textSecondary
                    else colors.brandOliveText.copy(alpha = 0.85f),
                )
              }
            }
          }
        }

        // 3. Popular Right Now (Live Deck)
        item {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                if (!colors.isDark) {
                  Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = null,
                    tint = colors.terracotta,
                    modifier = Modifier.size(18.dp),
                  )
                }
                Text(
                  text = "Popular Right Now",
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
                Surface(
                  shape = RoundedCornerShape(50),
                  color = if (colors.isDark) colors.sageSoft else colors.terracottaSoft,
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                  ) {
                    if (colors.isDark) {
                      Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(colors.sage))
                    }
                    Text(
                      text = if (colors.isDark) "LIVE DECK" else "Live Deck",
                      style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                      color = if (colors.isDark) colors.sage else colors.terracotta,
                    )
                  }
                }
              }
              if (colors.isDark) {
                Text(
                  text = "Next rack batch fires in ~8 minutes",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                  modifier = Modifier.padding(top = 2.dp),
                )
              }
            }
            if (colors.isDark) {
              Icon(
                imageVector = Icons.Filled.LocalFireDepartment,
                contentDescription = null,
                tint = colors.sage,
                modifier = Modifier.size(22.dp),
              )
            }
          }
        }

        items(popularDeck, key = { it.id }) { menuItem ->
          val deckImageUrl =
            if (colors.isDark) {
              when (menuItem.id) {
                "hot_honey_pepperoni" -> PizzabiCatalog.DARK_EXPIRED_PEPPERONI_URL
                "margherita" -> PizzabiCatalog.DARK_EXPIRED_MARGHERITA_URL
                "garlic_herb_knots" -> PizzabiCatalog.DARK_EXPIRED_KNOTS_URL
                else -> menuItem.imageUrl
              }
            } else {
              menuItem.imageUrl
            }
          val cornerBadge =
            when (menuItem.id) {
              "hot_honey_pepperoni" -> "DOC"
              "margherita" -> "Classic"
              else -> "Side"
            }
          val flavorTag =
            when (menuItem.id) {
              "hot_honey_pepperoni" -> "Spicy Oak Char"
              "margherita" -> "Heritage DOC"
              else -> "Deck Starter"
            }
          val isAdded = addedDeckIds[menuItem.id] == true

          Surface(
            shape = RoundedCornerShape(18.dp),
            color = colors.surface,
            border = if (colors.isDark) null else BorderStroke(1.dp, colors.borderSubtle),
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
                    .size(if (colors.isDark) 86.dp else 64.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(
                      width = if (colors.isDark) 0.dp else 1.dp,
                      color = if (colors.isDark) Color.Transparent else colors.borderSubtle,
                      shape = RoundedCornerShape(12.dp),
                    )
              ) {
                PizzabiNetworkImage(
                  imageUrl = deckImageUrl,
                  fallbackResId = menuItem.imageResId,
                  contentDescription = menuItem.name,
                  modifier = Modifier.fillMaxSize(),
                )
                if (colors.isDark) {
                  Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = colors.surfaceLowest.copy(alpha = 0.85f),
                    modifier = Modifier.align(Alignment.TopStart).padding(5.dp),
                  ) {
                    Text(
                      text = cornerBadge.uppercase(),
                      style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                      color = if (cornerBadge == "Classic") colors.sage else colors.brass,
                      modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                    )
                  }
                }
              }

              Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Text(
                    text = menuItem.name,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f).padding(end = 6.dp),
                  )
                  Text(
                    text = "$${"%.2f".format(menuItem.basePrice)}",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = if (colors.isDark) colors.brass else colors.terracotta,
                  )
                }

                if (colors.isDark) {
                  Text(
                    text = menuItem.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                  )
                } else {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Star,
                      contentDescription = null,
                      tint = colors.brass,
                      modifier = Modifier.size(13.dp),
                    )
                    Text(
                      text = "${menuItem.rating} • ${menuItem.prepTime}",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                }

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  if (colors.isDark) {
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = colors.surfaceContainer,
                    ) {
                      Text(
                        text = flavorTag,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.sage,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                      )
                    }
                  } else {
                    Spacer(modifier = Modifier.width(1.dp))
                  }

                  Button(
                    onClick = {
                      addedDeckIds[menuItem.id] = true
                      onQuickAddItem(menuItem)
                      onShowToast("${menuItem.name} queued for new 15m oven deck!")
                    },
                    shape = RoundedCornerShape(50),
                    colors =
                      ButtonDefaults.buttonColors(
                        containerColor =
                          if (isAdded) colors.terracotta
                          else if (colors.isDark) colors.surfaceElevated
                          else colors.brandOlive
                      ),
                    contentPadding = PaddingValues(horizontal = 13.dp),
                    modifier = Modifier.height(36.dp).testTag("expired_quick_add_${menuItem.id}"),
                  ) {
                    val btnFg =
                      if (isAdded) colors.onTerracotta
                      else if (colors.isDark) colors.textPrimary
                      else Color.White
                    Icon(
                      imageVector = if (isAdded) Icons.Filled.Check else Icons.Filled.Add,
                      contentDescription = null,
                      tint = btnFg,
                      modifier = Modifier.size(15.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                      text = if (isAdded) "Added" else "Add",
                      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                      color = btnFg,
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

@Composable
private fun BrickOvenIllustration(isDark: Boolean, modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height

    if (!isDark) {
      // Soft ambient warm aura
      drawCircle(
        color = Color(0xFFD6B875).copy(alpha = 0.16f),
        radius = w * 0.36f,
        center = Offset(w * 0.5f, h * 0.52f),
      )

      // Smoke wisps
      val smokeColor = Color(0xFF9CA3AF).copy(alpha = 0.45f)
      val wisp1 =
        Path().apply {
          moveTo(w * 0.46f, h * 0.18f)
          quadraticTo(w * 0.40f, h * 0.10f, w * 0.48f, h * 0.04f)
        }
      val wisp2 =
        Path().apply {
          moveTo(w * 0.56f, h * 0.20f)
          quadraticTo(w * 0.62f, h * 0.12f, w * 0.54f, h * 0.05f)
        }
      drawPath(wisp1, color = smokeColor, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
      drawPath(wisp2, color = smokeColor, style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round))

      // Chimney
      drawRoundRect(
        color = Color(0xFF263A30),
        topLeft = Offset(w * 0.43f, h * 0.16f),
        size = Size(w * 0.14f, h * 0.16f),
        cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
      )
    }

    // Oven Dome Base
    drawArc(
      color = if (isDark) Color(0xFF242C27) else Color(0xFF263A30),
      startAngle = 180f,
      sweepAngle = 180f,
      useCenter = true,
      topLeft = Offset(w * 0.16f, h * 0.20f),
      size = Size(w * 0.68f, h * 1.04f),
    )

    if (isDark) {
      // Stone Arch Header
      drawArc(
        color = Color(0xFF161D19),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(w * 0.23f, h * 0.30f),
        size = Size(w * 0.54f, h * 0.84f),
      )
    }

    // Hearth Opening Mouth
    drawArc(
      color = if (isDark) Color(0xFF09100C) else Color(0xFF1D2721),
      startAngle = 180f,
      sweepAngle = 180f,
      useCenter = true,
      topLeft = Offset(w * 0.31f, h * 0.42f),
      size = Size(w * 0.38f, h * 0.58f),
    )

    // Ash Deck Ledge
    drawRoundRect(
      color = if (isDark) Color(0xFF2F3632) else Color(0xFF30251F),
      topLeft = Offset(w * 0.12f, h * 0.70f),
      size = Size(w * 0.76f, h * (if (isDark) 0.06f else 0.14f)),
      cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
    )

    // Cooling Ember Bed Particles
    if (isDark) {
      drawCircle(color = Color(0xFFD57757).copy(alpha = 0.85f), radius = 3.dp.toPx(), center = Offset(w * 0.43f, h * 0.66f))
      drawCircle(color = Color(0xFFE2C37F).copy(alpha = 0.9f), radius = 3.5.dp.toPx(), center = Offset(w * 0.50f, h * 0.63f))
      drawCircle(color = Color(0xFFD57757).copy(alpha = 0.75f), radius = 2.5.dp.toPx(), center = Offset(w * 0.57f, h * 0.66f))
      drawCircle(color = Color(0xFFFFB59D).copy(alpha = 0.55f), radius = 1.8.dp.toPx(), center = Offset(w * 0.47f, h * 0.59f))
    } else {
      drawArc(
        color = Color(0xFFA13F24),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(w * 0.37f, h * 0.56f),
        size = Size(w * 0.26f, h * 0.28f),
      )
      drawCircle(
        color = Color(0xFFD6B875),
        radius = 8.dp.toPx(),
        center = Offset(w * 0.50f, h * 0.67f),
      )
    }

    // Pizza Peel Resting in Hearth
    if (isDark) {
      drawLine(
        color = Color(0xFFE2C37F),
        start = Offset(w * 0.38f, h * 0.59f),
        end = Offset(w * 0.61f, h * 0.45f),
        strokeWidth = 2.5.dp.toPx(),
        cap = StrokeCap.Round,
      )
      drawLine(
        color = Color(0xFFE2C37F),
        start = Offset(w * 0.61f, h * 0.45f),
        end = Offset(w * 0.65f, h * 0.48f),
        strokeWidth = 2.5.dp.toPx(),
        cap = StrokeCap.Round,
      )
      drawLine(
        color = Color(0xFFE2C37F),
        start = Offset(w * 0.61f, h * 0.45f),
        end = Offset(w * 0.58f, h * 0.40f),
        strokeWidth = 2.5.dp.toPx(),
        cap = StrokeCap.Round,
      )
    } else {
      drawLine(
        color = Color(0xFFC99E57),
        start = Offset(w * 0.54f, h * 0.76f),
        end = Offset(w * 0.86f, h * 0.90f),
        strokeWidth = 5.dp.toPx(),
        cap = StrokeCap.Round,
      )
      drawRoundRect(
        color = Color(0xFFD6B875),
        topLeft = Offset(w * 0.40f, h * 0.71f),
        size = Size(w * 0.16f, h * 0.08f),
        cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
      )
    }
  }
}
