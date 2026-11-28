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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalPizza
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PizzabiCatalog
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun CategoriesScreen(
  uiState: PizzabiUiState,
  onSelectCategory: (MenuCategory) -> Unit,
  onOpenPizzaCustomizer: (String) -> Unit,
  onToggleFavorite: (String) -> Unit,
  onQuickAdd: (MenuItem) -> Unit,
  onUpdateCartQuantity: (String, Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val filteredItems =
    PizzabiCatalog.menuItems.filter { item ->
      uiState.selectedCategory == MenuCategory.ALL || item.category == uiState.selectedCategory
    }

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 640.dp),
      contentPadding = PaddingValues(bottom = 28.dp),
    ) {
      item {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
          Text(
            text = "Artisanal Categories",
            style = MaterialTheme.typography.headlineMedium,
            color = colors.textPrimary,
          )
          Text(
            text = "Explore all 7 curated wood-fired collections",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
          )
        }
      }

      item {
        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          items(MenuCategory.entries) { category ->
            val selected = category == uiState.selectedCategory
            val count =
              if (category == MenuCategory.ALL) PizzabiCatalog.menuItems.size
              else PizzabiCatalog.menuItems.count { it.category == category }

            Surface(
              onClick = { onSelectCategory(category) },
              shape = RoundedCornerShape(18.dp),
              color =
                if (selected) colors.brandOlive
                else colors.surface,
              border =
                BorderStroke(
                  width = if (selected) 1.5.dp else 1.dp,
                  color = if (selected) colors.brandOlive else colors.borderSubtle,
                ),
              shadowElevation = if (selected) 3.dp else 0.dp,
              modifier = Modifier.testTag("categories_tab_${category.name}"),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = categoryIcon(category),
                  contentDescription = null,
                  tint = if (selected) colors.brass else colors.terracotta,
                  modifier = Modifier.size(18.dp),
                )
                Column {
                  Text(
                    text = category.label,
                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                    color = if (selected) Color.White else colors.textPrimary,
                  )
                  Text(
                    text = "$count items",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                    color = if (selected) Color.White.copy(alpha = 0.75f) else colors.textSecondary,
                  )
                }
              }
            }
          }
        }
      }

      item {
        Spacer(modifier = Modifier.height(8.dp))
      }

      items(filteredItems, key = { it.id }) { item ->
        val cartItem = uiState.cartItems.firstOrNull { it.menuItemId == item.id }
        if (item.isPizza) {
          ArtisanalPizzaCard(
            item = item,
            cartItem = cartItem,
            isFavorite = item.id in uiState.favorites,
            onCardClick = { onOpenPizzaCustomizer(item.id) },
            onToggleFavorite = { onToggleFavorite(item.id) },
            onQuickAdd = { onQuickAdd(item) },
            onUpdateQuantity = { delta ->
              if (cartItem != null) onUpdateCartQuantity(cartItem.id, delta)
            },
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp),
          )
        } else {
          SignatureSideHorizontalCard(
            item = item,
            cartItem = cartItem,
            onQuickAdd = { onQuickAdd(item) },
            onUpdateQuantity = { delta ->
              if (cartItem != null) onUpdateCartQuantity(cartItem.id, delta)
            },
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
          )
        }
      }
    }
  }
}

private fun categoryIcon(category: MenuCategory): ImageVector =
  when (category) {
    MenuCategory.ALL -> Icons.Filled.Restaurant
    MenuCategory.WOOD_FIRED -> Icons.Filled.LocalFireDepartment
    MenuCategory.SPICY_BOLD -> Icons.Filled.Whatshot
    MenuCategory.WHITE_TRUFFLE -> Icons.Filled.Spa
    MenuCategory.VEGAN_GF -> Icons.Filled.Eco
    MenuCategory.SIGNATURE_SIDES -> Icons.Filled.LocalPizza
    MenuCategory.CRAFT_SODAS -> Icons.Filled.LocalBar
  }
