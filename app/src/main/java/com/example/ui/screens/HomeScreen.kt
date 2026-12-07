package com.example.ui.screens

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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.model.CartItem
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.ui.components.DietaryBadgePill
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.theme.DeepOliveBrand
import com.example.ui.theme.DeepOliveLight
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun HomeScreen(
  uiState: PizzabiUiState,
  onAddressClick: () -> Unit,
  onSearchChange: (String) -> Unit,
  onMicClick: () -> Unit,
  onOpenFilters: () -> Unit,
  onHeroOrderNow: () -> Unit,
  onSelectCategory: (MenuCategory) -> Unit,
  onOpenPizzaCustomizer: (String) -> Unit,
  onToggleFavorite: (String) -> Unit,
  onQuickAdd: (MenuItem) -> Unit,
  onUpdateCartQuantity: (String, Int) -> Unit,
  onViewAllSides: () -> Unit,
  modifier: Modifier = Modifier,
  onOpenSearchStudio: (() -> Unit)? = null,
) {
  val colors = MaterialTheme.pizzabiColors
  val pizzaItems =
    uiState.menuItems.filter {
      if (uiState.selectedCategory == MenuCategory.ALL) it.isPizza else true
    }
  val featuredSide =
    PizzabiCatalog.menuItems.firstOrNull { it.id == "garlic_herb_knots" }

  Box(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 640.dp).testTag("home_feed_list"),
      contentPadding = PaddingValues(bottom = 28.dp),
    ) {
      // 1. Delivery Context Bar & Timing
      item {
        DeliveryContextBar(
          street = uiState.selectedAddress.street,
          onAddressClick = onAddressClick,
        )
      }

      // 2. Search & Filter Hub
      item {
        SearchAndFilterHub(
          query = uiState.searchQuery,
          hasActiveFilters =
            uiState.filterVegetarianOnly ||
              uiState.filterSpicyOnly ||
              uiState.discovery.filterVeganOnly ||
              uiState.discovery.filterGlutenFreeOnly,
          onQueryChange = onSearchChange,
          onMicClick = onMicClick,
          onFilterClick = onOpenFilters,
          onSearchIconClick = onOpenSearchStudio,
        )
      }

      // 3. Promotional Hero Card - Deep Olive Artisanal Banner
      item {
        ArtisanalHeroBanner(onOrderNow = onHeroOrderNow)
      }

      // 4. Horizontal Scrolling Category Chips
      item {
        CuratedCategoriesSection(
          selectedCategory = uiState.selectedCategory,
          onSelectCategory = onSelectCategory,
        )
      }

      // 5. Popular Artisanal Header
      item {
        Row(
          modifier =
            Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp)
              .padding(top = 14.dp, bottom = 10.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text =
                if (uiState.selectedCategory == MenuCategory.ALL) "Popular Artisanal"
                else uiState.selectedCategory.label,
              style = MaterialTheme.typography.headlineSmall,
              color = colors.textPrimary,
            )
            Text(
              text = "Naturally fermented 48h sourdough crusts",
              style = MaterialTheme.typography.bodyMedium,
              color = colors.textSecondary,
            )
          }
          Surface(
            onClick = onOpenFilters,
            shape = CircleShape,
            color = colors.surfaceContainer,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.size(40.dp).testTag("sort_button"),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.Sort,
                contentDescription = "Sort & Filter",
                tint = colors.textSecondary,
                modifier = Modifier.size(20.dp),
              )
            }
          }
        }
      }

      if (pizzaItems.isEmpty()) {
        item {
          Surface(
            shape = RoundedCornerShape(24.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
          ) {
            Column(
              modifier = Modifier.padding(28.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Text(
                text = "No artisanal matches found",
                style = MaterialTheme.typography.titleMedium,
                color = colors.textPrimary,
              )
              Text(
                text = "Try clearing a filter or searching for San Marzano, Truffle, or Pepperoni.",
                style = MaterialTheme.typography.bodyMedium,
                color = colors.textSecondary,
              )
            }
          }
        }
      } else {
        items(pizzaItems, key = { it.id }) { item ->
          val cartItem = uiState.cartItems.firstOrNull { it.menuItemId == item.id }
          val isFaved = item.id in uiState.favorites
          ArtisanalPizzaCard(
            item = item,
            cartItem = cartItem,
            isFavorite = isFaved,
            onCardClick = { onOpenPizzaCustomizer(item.id) },
            onToggleFavorite = { onToggleFavorite(item.id) },
            onQuickAdd = { onQuickAdd(item) },
            onUpdateQuantity = { delta ->
              if (cartItem != null) onUpdateCartQuantity(cartItem.id, delta)
            },
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
          )
        }
      }

      // 6. Signature Sides Section (matches Stitch Home Screen bottom section)
      if (featuredSide != null && uiState.selectedCategory == MenuCategory.ALL && uiState.searchQuery.isBlank()) {
        item {
          Column(modifier = Modifier.padding(horizontal = 16.dp).padding(top = 18.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column {
                Text(
                  text = "Signature Sides",
                  style = MaterialTheme.typography.headlineSmall,
                  color = colors.textPrimary,
                )
                Text(
                  text = "Baked fresh to order with house garlic butter",
                  style = MaterialTheme.typography.bodyMedium,
                  color = colors.textSecondary,
                )
              }
              Text(
                text = "View All",
                style = MaterialTheme.typography.labelLarge,
                color = colors.terracotta,
                modifier =
                  Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onViewAllSides)
                    .padding(horizontal = 6.dp, vertical = 4.dp),
              )
            }

            val sideCartItem = uiState.cartItems.firstOrNull { it.menuItemId == featuredSide.id }
            SignatureSideHorizontalCard(
              item = featuredSide,
              cartItem = sideCartItem,
              onQuickAdd = { onQuickAdd(featuredSide) },
              onUpdateQuantity = { delta ->
                if (sideCartItem != null) onUpdateCartQuantity(sideCartItem.id, delta)
              },
            )
          }
        }
      }
    }
  }
}

@Composable
private fun DeliveryContextBar(street: String, onAddressClick: () -> Unit) {
  val colors = MaterialTheme.pizzabiColors
  val pulseTransition = rememberInfiniteTransition(label = "eta_pulse")
  val dotAlpha by
    pulseTransition.animateFloat(
      initialValue = 0.45f,
      targetValue = 1f,
      animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
      label = "eta_alpha",
    )

  Row(
    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier =
        Modifier
          .weight(1f)
          .clip(RoundedCornerShape(14.dp))
          .clickable(onClick = onAddressClick)
          .padding(vertical = 2.dp)
          .testTag("delivery_location_button"),
    ) {
      Box(
        modifier =
          Modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(colors.surfaceContainer)
            .border(1.dp, colors.borderSubtle, CircleShape),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Filled.LocationOn,
          contentDescription = "Delivery location",
          tint = colors.brandOliveText,
          modifier = Modifier.size(18.dp),
        )
      }
      Spacer(modifier = Modifier.width(10.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = "DELIVER TO",
          style = MaterialTheme.typography.labelSmall,
          color = colors.textSecondary,
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = street,
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
            color = colors.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false),
          )
          Spacer(modifier = Modifier.width(2.dp))
          Icon(
            imageVector = Icons.Filled.ExpandMore,
            contentDescription = "Change delivery location",
            tint = colors.brandOliveText,
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }

    Spacer(modifier = Modifier.width(8.dp))
    Surface(
      shape = RoundedCornerShape(50),
      color = colors.sageSoft,
      border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.3f)),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Box(
          modifier =
            Modifier
              .size(8.dp)
              .alpha(dotAlpha)
              .clip(CircleShape)
              .background(colors.sage)
        )
        Text(
          text = "25-35 min",
          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, fontSize = 12.sp),
          color = colors.brandOliveText,
        )
      }
    }
  }
}

@Composable
private fun SearchAndFilterHub(
  query: String,
  hasActiveFilters: Boolean,
  onQueryChange: (String) -> Unit,
  onMicClick: () -> Unit,
  onFilterClick: () -> Unit,
  onSearchIconClick: (() -> Unit)? = null,
) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    Surface(
      shape = RoundedCornerShape(50),
      color = colors.surfaceContainer,
      border = BorderStroke(1.dp, colors.borderSubtle),
      modifier = Modifier.weight(1f).height(48.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxSize().padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          imageVector = Icons.Filled.Search,
          contentDescription = if (onSearchIconClick != null) "Open full search" else null,
          tint = colors.brandOliveText,
          modifier =
            Modifier
              .size(22.dp)
              .clip(CircleShape)
              .let { mod ->
                if (onSearchIconClick != null) mod.clickable(onClick = onSearchIconClick) else mod
              },
        )
        Spacer(modifier = Modifier.width(8.dp))
        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
          if (query.isEmpty()) {
            Text(
              text = "Search artisanal pizzas, sides, dips…",
              style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.5.sp),
              color = colors.textSecondary.copy(alpha = 0.75f),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
          BasicTextField(
            value = query,
            onValueChange = onQueryChange,
            singleLine = true,
            textStyle =
              MaterialTheme.typography.bodyMedium.copy(
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colors.textPrimary,
              ),
            cursorBrush = SolidColor(colors.brandOliveText),
            modifier = Modifier.fillMaxWidth().testTag("home_search_input"),
          )
        }
        if (query.isNotEmpty()) {
          IconButton(onClick = { onQueryChange("") }, modifier = Modifier.size(32.dp)) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = "Clear search",
              tint = colors.textSecondary,
              modifier = Modifier.size(18.dp),
            )
          }
        } else {
          IconButton(onClick = onMicClick, modifier = Modifier.size(32.dp)) {
            Icon(
              imageVector = Icons.Filled.Mic,
              contentDescription = "Voice search",
              tint = colors.textSecondary,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }
    }

    Surface(
      onClick = onFilterClick,
      shape = CircleShape,
      color = if (hasActiveFilters) colors.terracotta else colors.brandOlive,
      border = BorderStroke(1.dp, if (hasActiveFilters) colors.terracotta else colors.borderSubtle),
      shadowElevation = 2.dp,
      modifier = Modifier.size(48.dp).testTag("open_filters_button"),
    ) {
      Box(contentAlignment = Alignment.Center) {
        Icon(
          imageVector = Icons.Filled.Tune,
          contentDescription = "Open culinary filters",
          tint = Color.White,
          modifier = Modifier.size(20.dp),
        )
      }
    }
  }
}

@Composable
private fun ArtisanalHeroBanner(onOrderNow: () -> Unit) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(24.dp),
    color = DeepOliveBrand,
    border = BorderStroke(1.dp, DeepOliveLight.copy(alpha = 0.55f)),
    shadowElevation = 6.dp,
    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
  ) {
    Box(
      modifier =
        Modifier
          .fillMaxWidth()
          .background(
            Brush.linearGradient(
              colors = listOf(DeepOliveBrand, Color(0xFF1F3027))
            )
          )
          .padding(18.dp)
    ) {
      // Subtle ambient brass glow in bottom-right
      Box(
        modifier =
          Modifier
            .align(Alignment.BottomEnd)
            .offset(x = 24.dp, y = 24.dp)
            .size(140.dp)
            .clip(CircleShape)
            .background(
              Brush.radialGradient(
                colors = listOf(colors.brass.copy(alpha = 0.22f), Color.Transparent)
              )
            )
      )

      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            shape = RoundedCornerShape(50),
            color = Color.White.copy(alpha = 0.12f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.LocalFireDepartment,
                contentDescription = null,
                tint = colors.brass,
                modifier = Modifier.size(14.dp),
              )
              Text(
                text = "WOOD-FIRED NEAPOLITAN",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFF7F3EA),
              )
            }
          }

          Surface(
            shape = RoundedCornerShape(50),
            color = Color.Black.copy(alpha = 0.28f),
            border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.35f)),
          ) {
            Text(
              text = "PIZZABI20",
              style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
              color = colors.brass,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(
              text = "20% OFF",
              style = MaterialTheme.typography.displaySmall.copy(fontSize = 27.sp),
              color = Color.White,
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
              text = "First Wood-Fired Order • San Marzano DOP",
              style = MaterialTheme.typography.bodyMedium,
              color = Color(0xFFD8D4C8),
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(14.dp))
            Button(
              onClick = onOrderNow,
              shape = RoundedCornerShape(50),
              colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
              contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
              modifier = Modifier.testTag("hero_order_now_button"),
            ) {
              Text(
                text = "Order Now",
                style = MaterialTheme.typography.labelLarge,
                color = Color.White,
              )
              Spacer(modifier = Modifier.width(6.dp))
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(16.dp),
              )
            }
          }

          Box(
            modifier =
              Modifier
                .size(110.dp)
                .clip(CircleShape)
                .border(2.dp, colors.brass.copy(alpha = 0.4f), CircleShape)
                .background(colors.brass.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center,
          ) {
            PizzabiNetworkImage(
              imageUrl = PizzabiCatalog.MARGHERITA_URL,
              fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
              contentDescription = "Signature Wood-Fired Margherita Pizza",
              modifier = Modifier.fillMaxSize().clip(CircleShape).rotate(12f),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun CuratedCategoriesSection(
  selectedCategory: MenuCategory,
  onSelectCategory: (MenuCategory) -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  Column(modifier = Modifier.padding(top = 6.dp)) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = "Curated Menu",
        style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp),
        color = colors.textPrimary,
      )
      Text(
        text = "7 CATEGORIES",
        style = MaterialTheme.typography.labelSmall,
        color = colors.brass,
      )
    }

    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      items(MenuCategory.entries) { category ->
        val selected = category == selectedCategory
        Surface(
          onClick = { onSelectCategory(category) },
          shape = RoundedCornerShape(50),
          color =
            if (selected) {
              if (colors.isDark) colors.brandOliveText else colors.brandOlive
            } else {
              colors.surfaceContainer
            },
          border = if (selected) null else BorderStroke(1.dp, colors.borderSubtle),
          shadowElevation = if (selected) 2.dp else 0.dp,
          modifier = Modifier.testTag("category_chip_${category.name}"),
        ) {
          Text(
            text = category.label,
            style =
              MaterialTheme.typography.labelLarge.copy(
                fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                fontSize = 13.sp,
              ),
            color =
              if (selected) {
                if (colors.isDark) colors.brandOlive else Color.White
              } else {
                colors.textPrimary
              },
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
          )
        }
      }
    }
  }
}

@Composable
fun ArtisanalPizzaCard(
  item: MenuItem,
  cartItem: CartItem?,
  isFavorite: Boolean,
  onCardClick: () -> Unit,
  onToggleFavorite: () -> Unit,
  onQuickAdd: () -> Unit,
  onUpdateQuantity: (Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    onClick = onCardClick,
    shape = RoundedCornerShape(24.dp),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
    shadowElevation = 1.dp,
    modifier = modifier.fillMaxWidth().testTag("menu_card_${item.id}"),
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Box(
        modifier =
          Modifier
            .fillMaxWidth()
            .aspectRatio(16f / 10f)
            .clip(RoundedCornerShape(18.dp))
            .background(colors.surfaceContainer)
      ) {
        PizzabiNetworkImage(
          imageUrl = PizzabiCatalog.resolveMenuItemImage(item, colors.isDark),
          fallbackResId = item.imageResId,
          contentDescription = item.name,
          modifier = Modifier.fillMaxSize(),
        )
        DietaryBadgePill(
          badge = item.badge,
          modifier = Modifier.align(Alignment.TopStart).padding(10.dp),
        )
        Surface(
          onClick = onToggleFavorite,
          shape = CircleShape,
          color = colors.surface.copy(alpha = 0.92f),
          border = BorderStroke(1.dp, colors.borderSubtle.copy(alpha = 0.6f)),
          modifier =
            Modifier
              .align(Alignment.TopEnd)
              .padding(10.dp)
              .size(36.dp)
              .testTag("fav_btn_${item.id}"),
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
              contentDescription = "Favorite ${item.name}",
              tint = if (isFavorite) colors.terracotta else colors.textSecondary,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Filled.Star,
              contentDescription = null,
              tint = colors.brass,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "${item.rating}",
              style = MaterialTheme.typography.labelLarge,
              color = colors.textPrimary,
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "(${item.reviewCount} reviews)",
              style = MaterialTheme.typography.bodySmall,
              color = colors.textSecondary,
            )
          }
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = item.name,
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp),
            color = colors.textPrimary,
          )
        }

        Text(
          text = "$${"%.2f".format(item.basePrice)}",
          style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
          color = colors.textPrimary,
        )
      }

      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = item.description,
        style = MaterialTheme.typography.bodyMedium,
        color = colors.textSecondary,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )

      Spacer(modifier = Modifier.height(12.dp))
      HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.65f))
      Spacer(modifier = Modifier.height(10.dp))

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
            imageVector = Icons.Filled.Schedule,
            contentDescription = null,
            tint = colors.textSecondary,
            modifier = Modifier.size(15.dp),
          )
          Text(
            text = item.prepTime,
            style = MaterialTheme.typography.bodySmall,
            color = colors.textSecondary,
          )
          Text("•", style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
          Text(
            text = item.metaTag,
            style =
              MaterialTheme.typography.bodySmall.copy(
                fontWeight = if (item.isSpicy) FontWeight.SemiBold else FontWeight.Normal
              ),
            color = if (item.isSpicy) colors.terracotta else colors.textSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }

        AddOrStepperPill(
          cartItem = cartItem,
          itemId = item.id,
          onQuickAdd = onQuickAdd,
          onUpdateQuantity = onUpdateQuantity,
        )
      }
    }
  }
}

@Composable
fun SignatureSideHorizontalCard(
  item: MenuItem,
  cartItem: CartItem?,
  onQuickAdd: () -> Unit,
  onUpdateQuantity: (Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(24.dp),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
    shadowElevation = 1.dp,
    modifier = modifier.fillMaxWidth().testTag("side_card_${item.id}"),
  ) {
    Row(
      modifier = Modifier.padding(14.dp),
      horizontalArrangement = Arrangement.spacedBy(14.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      PizzabiNetworkImage(
        imageUrl = PizzabiCatalog.resolveMenuItemImage(item, colors.isDark),
        fallbackResId = item.imageResId,
        contentDescription = item.name,
        contentScale = ContentScale.Crop,
        modifier =
          Modifier
            .size(104.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(colors.surfaceContainer),
      )

      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = item.name,
            style = MaterialTheme.typography.titleMedium,
            color = colors.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f).padding(end = 6.dp),
          )
          Text(
            text = "$${"%.2f".format(item.basePrice)}",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
            color = colors.textPrimary,
          )
        }

        Text(
          text = item.description,
          style = MaterialTheme.typography.bodySmall,
          color = colors.textSecondary,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            shape = RoundedCornerShape(50),
            color = colors.sageSoft,
            border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.3f)),
          ) {
            Text(
              text = item.metaTag,
              style = MaterialTheme.typography.labelMedium,
              color = colors.brandOliveText,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }

          AddOrStepperPill(
            cartItem = cartItem,
            itemId = item.id,
            onQuickAdd = onQuickAdd,
            onUpdateQuantity = onUpdateQuantity,
          )
        }
      }
    }
  }
}

@Composable
fun AddOrStepperPill(
  cartItem: CartItem?,
  itemId: String,
  onQuickAdd: () -> Unit,
  onUpdateQuantity: (Int) -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  if (cartItem == null) {
    Surface(
      onClick = onQuickAdd,
      shape = RoundedCornerShape(50),
      color = colors.terracotta,
      shadowElevation = 2.dp,
      modifier = Modifier.minimumInteractiveComponentSize().testTag("add_btn_$itemId"),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.Add,
          contentDescription = null,
          tint = colors.onTerracotta,
          modifier = Modifier.size(16.dp),
        )
        Text(
          text = "ADD",
          style = MaterialTheme.typography.labelLarge,
          color = colors.onTerracotta,
        )
      }
    }
  } else {
    Surface(
      shape = RoundedCornerShape(50),
      color = colors.brandOlive,
      modifier = Modifier.testTag("stepper_$itemId"),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Box(
          modifier =
            Modifier
              .size(28.dp)
              .clip(CircleShape)
              .clickable { onUpdateQuantity(-1) },
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Remove,
            contentDescription = "Decrease quantity",
            tint = Color.White,
            modifier = Modifier.size(16.dp),
          )
        }
        Text(
          text = "${cartItem.quantity}",
          style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
          color = Color.White,
        )
        Box(
          modifier =
            Modifier
              .size(28.dp)
              .clip(CircleShape)
              .clickable { onUpdateQuantity(1) },
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Increase quantity",
            tint = Color.White,
            modifier = Modifier.size(16.dp),
          )
        }
      }
    }
  }
}
