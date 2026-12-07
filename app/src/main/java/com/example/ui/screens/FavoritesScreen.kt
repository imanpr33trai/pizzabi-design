package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PizzabiCatalog
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState
import kotlinx.coroutines.delay

@Composable
fun FavoritesScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onSetFavorite: (String, Boolean) -> Unit,
  onQuickAdd: (MenuItem) -> Unit,
  onAddAllFavorites: () -> Unit,
  onRestoreDefaults: () -> Unit,
  onOpenPizzaCustomizer: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val favoriteItems = PizzabiCatalog.menuItems.filter { it.id in uiState.favorites }
  var lastRemovedItem by remember { mutableStateOf<MenuItem?>(null) }
  val recentlyAddedIds = remember { mutableStateMapOf<String, Boolean>() }

  LaunchedEffect(lastRemovedItem) {
    if (lastRemovedItem != null) {
      delay(3500)
      lastRemovedItem = null
    }
  }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "Saved Favorites",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )
    },
  ) { innerPadding ->
    Box(
      modifier =
        Modifier
          .fillMaxSize()
          .padding(innerPadding)
          .navigationBarsPadding(),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier = Modifier.fillMaxSize().widthIn(max = 640.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        item {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              modifier = Modifier.weight(1f),
            ) {
              Text(
                text = "Saved Favorites",
                style = MaterialTheme.typography.titleLarge,
                color = colors.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Surface(
                shape = RoundedCornerShape(50),
                color = colors.surfaceContainer,
                border = BorderStroke(1.dp, colors.borderSubtle),
              ) {
                Text(
                  text = if (favoriteItems.size == 1) "1 item" else "${favoriteItems.size} items",
                  style = MaterialTheme.typography.labelSmall,
                  color = colors.textSecondary,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
            }

            if (favoriteItems.isNotEmpty()) {
              Surface(
                onClick = {
                  onAddAllFavorites()
                  favoriteItems.forEach { recentlyAddedIds[it.id] = true }
                },
                shape = RoundedCornerShape(50),
                color = colors.surfaceContainer,
                border = BorderStroke(1.dp, colors.borderSubtle),
                modifier = Modifier.testTag("favorites_add_all_btn"),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.ShoppingBag,
                    contentDescription = null,
                    tint = colors.brandOliveText,
                    modifier = Modifier.size(15.dp),
                  )
                  Text(
                    text = "Add all",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = colors.brandOliveText,
                  )
                }
              }
            }
          }
        }

        if (favoriteItems.isEmpty()) {
          item {
            Surface(
              shape = RoundedCornerShape(20.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              shadowElevation = 2.dp,
              modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            ) {
              Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Box(
                  modifier =
                    Modifier
                      .size(64.dp)
                      .clip(CircleShape)
                      .background(colors.terracotta.copy(alpha = 0.14f)),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = null,
                    tint = colors.terracotta,
                    modifier = Modifier.size(30.dp),
                  )
                }
                Text(
                  text = "Your favorites list is resting",
                  style = MaterialTheme.typography.titleMedium,
                  color = colors.textPrimary,
                )
                Text(
                  text =
                    "Tap the heart on any wood-fired pizza, knot, or dolci to keep your cravings close.",
                  style = MaterialTheme.typography.bodyMedium,
                  color = colors.textSecondary,
                  textAlign = TextAlign.Center,
                )
                Button(
                  onClick = onRestoreDefaults,
                  shape = RoundedCornerShape(14.dp),
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = if (colors.isDark) colors.terracotta else colors.brandOlive
                    ),
                  modifier = Modifier.height(48.dp).testTag("restore_favorites_button"),
                ) {
                  Text(
                    text = "Restore Saved Items",
                    color = if (colors.isDark) colors.onTerracotta else Color.White,
                    fontWeight = FontWeight.Bold,
                  )
                }
              }
            }
          }
        } else {
          itemsIndexed(favoriteItems, key = { _, item -> item.id }) { index, item ->
            val isAdded = recentlyAddedIds[item.id] == true
            LaunchedEffect(isAdded) {
              if (isAdded) {
                delay(1200)
                recentlyAddedIds[item.id] = false
              }
            }

            FavoriteHeroCard(
              item = item,
              useOliveButton = index % 2 == 0,
              isRecentlyAdded = isAdded,
              onCardClick = { onOpenPizzaCustomizer(item.id) },
              onRemoveFavorite = {
                lastRemovedItem = item
                onSetFavorite(item.id, false)
              },
              onAddToCart = {
                onQuickAdd(item)
                recentlyAddedIds[item.id] = true
              },
            )
          }
        }

        item { Spacer(modifier = Modifier.height(48.dp)) }
      }

      // Undo Toast Banner
      AnimatedVisibility(
        visible = lastRemovedItem != null,
        enter = fadeIn(),
        exit = fadeOut(),
        modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 24.dp, start = 16.dp, end = 16.dp),
      ) {
        val removed = lastRemovedItem
        if (removed != null) {
          Surface(
            shape = RoundedCornerShape(50),
            color = if (colors.isDark) colors.surfaceElevated else colors.brandOlive,
            shadowElevation = 6.dp,
            modifier = Modifier.testTag("favorites_undo_banner"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Text(
                text = "Removed ${removed.name}",
                style = MaterialTheme.typography.bodySmall,
                color = if (colors.isDark) colors.textPrimary else Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false),
              )
              TextButton(
                onClick = {
                  onSetFavorite(removed.id, true)
                  lastRemovedItem = null
                },
              ) {
                Text(
                  text = "UNDO",
                  style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                  color = colors.brass,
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
private fun FavoriteHeroCard(
  item: MenuItem,
  useOliveButton: Boolean,
  isRecentlyAdded: Boolean,
  onCardClick: () -> Unit,
  onRemoveFavorite: () -> Unit,
  onAddToCart: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val pillLabel =
    when {
      item.id == "tiramisu_al_forno" -> "Dolci"
      item.category == MenuCategory.SIGNATURE_SIDES -> "Shareable"
      item.isVegetarian -> "Vegetarian"
      else -> "Wood-Fired"
    }
  val subTagLabel =
    when {
      item.id == "tiramisu_al_forno" -> "House-made"
      item.category == MenuCategory.SIGNATURE_SIDES -> "Baked to order"
      item.isVegetarian -> "Organic flour"
      else -> "Chef's pick"
    }
  val subTagIcon =
    when {
      item.id == "tiramisu_al_forno" -> Icons.Filled.Coffee
      item.category == MenuCategory.SIGNATURE_SIDES -> Icons.Filled.BakeryDining
      item.isVegetarian -> Icons.Filled.Eco
      else -> Icons.Filled.LocalFireDepartment
    }

  Surface(
    shape = RoundedCornerShape(18.dp),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
    shadowElevation = 2.dp,
    modifier =
      Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(18.dp))
        .clickable(onClick = onCardClick)
        .testTag("favorite_card_${item.id}"),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().height(176.dp)) {
        val resolvedFavImage =
          if (!colors.isDark) item.imageUrl
          else
            when (item.id) {
              "hot_honey_pepperoni" -> PizzabiCatalog.DARK_FAV_PEPPERONI_URL
              "margherita" -> PizzabiCatalog.DARK_FAV_MARGHERITA_URL
              "garlic_herb_knots" -> PizzabiCatalog.DARK_FAV_KNOTS_URL
              "diavola_calabrese" -> PizzabiCatalog.DARK_FAV_DIAVOLA_URL
              "tiramisu_al_forno" -> PizzabiCatalog.DARK_FAV_TIRAMISU_URL
              "blood_orange_aranciata" -> PizzabiCatalog.DARK_FAV_SODA_URL
              else -> PizzabiCatalog.resolveMenuItemImage(item, true)
            }
        PizzabiNetworkImage(
          imageUrl = resolvedFavImage,
          fallbackResId = item.imageResId,
          contentDescription = item.name,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )

        Box(
          modifier =
            Modifier
              .align(Alignment.TopEnd)
              .padding(8.dp)
              .minimumInteractiveComponentSize()
              .clip(CircleShape)
              .background(colors.surface.copy(alpha = 0.92f))
              .clickable(onClick = onRemoveFavorite)
              .testTag("fav_heart_remove_${item.id}"),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Favorite,
            contentDescription = "Remove ${item.name} from favorites",
            tint = colors.terracotta,
            modifier = Modifier.size(21.dp),
          )
        }

        Surface(
          shape = RoundedCornerShape(50),
          color =
            when (pillLabel) {
              "Wood-Fired" ->
                if (colors.isDark) colors.surfaceLowest.copy(alpha = 0.9f)
                else colors.brandOlive.copy(alpha = 0.92f)
              "Dolci" ->
                if (colors.isDark) colors.surfaceLowest.copy(alpha = 0.9f)
                else colors.brassSoft.copy(alpha = 0.95f)
              else -> colors.surfaceContainer.copy(alpha = 0.95f)
            },
          modifier = Modifier.align(Alignment.BottomStart).padding(12.dp),
        ) {
          Text(
            text = pillLabel,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color =
              when (pillLabel) {
                "Wood-Fired" -> if (colors.isDark) colors.terracottaAccent else Color.White
                "Dolci" -> if (colors.isDark) colors.brass else Color(0xFF6B4E1B)
                else -> colors.brandOliveText
              },
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
      }

      Column(
        modifier = Modifier.padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Top,
        ) {
          Text(
            text = item.name,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = colors.textPrimary,
            modifier = Modifier.weight(1f).padding(end = 8.dp),
          )
          Text(
            text = "$${"%.2f".format(item.basePrice)}",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = if (colors.isDark) colors.brass else colors.textPrimary,
          )
        }

        Text(
          text = item.description,
          style = MaterialTheme.typography.bodyMedium,
          color = colors.textSecondary,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )

        Row(
          modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = subTagIcon,
              contentDescription = null,
              tint = if (pillLabel == "Wood-Fired") colors.sage else colors.textSecondary,
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = subTagLabel,
              style = MaterialTheme.typography.labelMedium,
              color = if (pillLabel == "Wood-Fired") colors.sage else colors.textSecondary,
            )
          }

          val btnContainer =
            when {
              isRecentlyAdded && colors.isDark -> colors.sageSoft
              useOliveButton && colors.isDark -> colors.surfaceElevated
              useOliveButton -> colors.brandOlive
              else -> colors.terracotta
            }
          val btnContent =
            when {
              isRecentlyAdded && colors.isDark -> colors.sage
              useOliveButton && colors.isDark -> colors.textPrimary
              useOliveButton -> Color.White
              else -> colors.onTerracotta
            }
          Button(
            onClick = onAddToCart,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = btnContainer),
            modifier = Modifier.height(44.dp).testTag("fav_add_to_cart_${item.id}"),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
          ) {
            Icon(
              imageVector = if (isRecentlyAdded) Icons.Filled.Check else Icons.Filled.AddShoppingCart,
              contentDescription = null,
              tint =
                if (!isRecentlyAdded && useOliveButton && colors.isDark) colors.terracottaAccent
                else btnContent,
              modifier = Modifier.size(17.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (isRecentlyAdded) "Added" else "Add to Cart",
              color = btnContent,
              fontSize = 13.sp,
              fontWeight = FontWeight.Bold,
            )
          }
        }
      }
    }
  }
}
