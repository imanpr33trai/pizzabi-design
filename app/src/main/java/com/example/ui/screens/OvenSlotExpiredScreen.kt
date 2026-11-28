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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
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
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(20.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Box(
                modifier = Modifier.size(width = 210.dp, height = 152.dp),
                contentAlignment = Alignment.Center,
              ) {
                BrickOvenIllustration(modifier = Modifier.fillMaxSize())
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

              Surface(
                shape = RoundedCornerShape(50),
                color = colors.terracottaSoft,
                border = BorderStroke(1.dp, colors.terracotta.copy(alpha = 0.3f)),
              ) {
                Text(
                  text = "SLOT TIMER EXPIRED",
                  style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                  color = colors.terracotta,
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                )
              }

              Text(
                text = "Oven Spot Released",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = colors.textPrimary,
                textAlign = TextAlign.Center,
              )
              Text(
                text =
                  "Your 15-minute checkout hold timed out so fresh dough stays at peak fermentation. No payment was captured.",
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
                  tint = Color.White,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = "Explore Wood-Fired Menu",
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
            }
          }
        }

        // 2. Always Baked Fresh Guarantee Banner
        item {
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = colors.sageSoft,
            border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.Verified,
                contentDescription = null,
                tint = colors.sage,
              )
              Column {
                Text(
                  text = "Always Baked Fresh",
                  style = MaterialTheme.typography.titleSmall,
                  color = colors.brandOliveText,
                )
                Text(
                  text = "100% Wild Sourdough Fermentation Guarantee — never pre-baked.",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.brandOliveText.copy(alpha = 0.85f),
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
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.LocalFireDepartment,
                contentDescription = null,
                tint = colors.terracotta,
                modifier = Modifier.size(18.dp),
              )
              Text(
                text = "Popular Right Now",
                style = MaterialTheme.typography.titleMedium,
                color = colors.textPrimary,
              )
            }
            Surface(
              shape = RoundedCornerShape(50),
              color = colors.terracottaSoft,
            ) {
              Text(
                text = "Live Deck",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = colors.terracotta,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
              )
            }
          }
        }

        items(popularDeck, key = { it.id }) { menuItem ->
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              PizzabiNetworkImage(
                imageUrl = menuItem.imageUrl,
                fallbackResId = menuItem.imageResId,
                contentDescription = menuItem.name,
                modifier =
                  Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .border(1.dp, colors.borderSubtle, RoundedCornerShape(14.dp)),
              )
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = menuItem.name,
                  style = MaterialTheme.typography.titleSmall,
                  color = colors.textPrimary,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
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
                Text(
                  text = "$${"%.2f".format(menuItem.basePrice)}",
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                  color = colors.terracotta,
                )
              }

              Button(
                onClick = {
                  onQuickAddItem(menuItem)
                  onShowToast("New oven slot held for 15m!")
                },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = colors.brandOlive),
                contentPadding = PaddingValues(horizontal = 14.dp),
                modifier = Modifier.height(42.dp).testTag("expired_quick_add_${menuItem.id}"),
              ) {
                Icon(
                  imageVector = Icons.Filled.Add,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "Add",
                  style = MaterialTheme.typography.labelLarge,
                  color = Color.White,
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun BrickOvenIllustration(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height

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

    // Olive brick dome
    drawArc(
      color = Color(0xFF263A30),
      startAngle = 180f,
      sweepAngle = 180f,
      useCenter = true,
      topLeft = Offset(w * 0.16f, h * 0.24f),
      size = Size(w * 0.68f, h * 0.92f),
    )

    // Oak base hearth ledge
    drawRoundRect(
      color = Color(0xFF30251F),
      topLeft = Offset(w * 0.12f, h * 0.70f),
      size = Size(w * 0.76f, h * 0.16f),
      cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx()),
    )

    // Dark oven mouth
    drawArc(
      color = Color(0xFF1D2721),
      startAngle = 180f,
      sweepAngle = 180f,
      useCenter = true,
      topLeft = Offset(w * 0.32f, h * 0.44f),
      size = Size(w * 0.36f, h * 0.52f),
    )

    // Warm terracotta ember glow inside mouth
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

    // Angled wooden pizza peel resting on hearth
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
