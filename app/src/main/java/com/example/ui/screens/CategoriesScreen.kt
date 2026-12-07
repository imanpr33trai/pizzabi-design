package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalPizza
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PizzabiCatalog
import com.example.model.CategoriesDesignMode
import com.example.model.CategoryCollectionFilter
import com.example.model.CuratedCollection
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.ui.components.PizzabiNetworkImage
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
  onOpenCollection: (String) -> Unit = {},
) {
  when (uiState.discovery.categoriesDesignMode) {
    CategoriesDesignMode.GRID_2COL ->
      CategoriesEditorialGridView(
        onOpenCollection = onOpenCollection,
        modifier = modifier,
      )
    CategoriesDesignMode.CURATED_LIST ->
      CategoriesCuratedListView(
        uiState = uiState,
        onSelectCategory = onSelectCategory,
        onOpenPizzaCustomizer = onOpenPizzaCustomizer,
        onToggleFavorite = onToggleFavorite,
        onQuickAdd = onQuickAdd,
        onUpdateCartQuantity = onUpdateCartQuantity,
        modifier = modifier,
      )
  }
}

@Composable
private fun CategoriesEditorialGridView(
  onOpenCollection: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  var searchText by remember { mutableStateOf("") }
  var activeFilter by remember { mutableStateOf(CategoryCollectionFilter.ALL) }

  val filteredCollections =
    remember(searchText, activeFilter) {
      val q = searchText.trim()
      PizzabiCatalog.curatedCollections.filter { col ->
        val matchesQuery =
          q.isEmpty() ||
            col.title.contains(q, ignoreCase = true) ||
            col.subtitle.contains(q, ignoreCase = true)
        val matchesFilter =
          activeFilter == CategoryCollectionFilter.ALL || col.filterGroup == activeFilter.key
        matchesQuery && matchesFilter
      }
    }

  BoxWithConstraints(
    modifier = modifier.fillMaxSize().background(colors.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    val columns = if (maxWidth >= 700.dp) 3 else 2
    val chunkedRows = remember(filteredCollections, columns) { filteredCollections.chunked(columns) }

    LazyColumn(
      modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Header + Search + Filter Chips
      item {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom,
          ) {
            Text(
              text = "Categories",
              style = MaterialTheme.typography.headlineMedium,
              color = colors.textPrimary,
            )
            Text(
              text = "47 CREATIONS",
              style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
              color = colors.textSecondary,
            )
          }

          Surface(
            shape = RoundedCornerShape(14.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth().height(48.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxSize().padding(horizontal = 14.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = null,
                tint = colors.textSecondary,
                modifier = Modifier.size(20.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                if (searchText.isEmpty()) {
                  Text(
                    text = "Search wood-fired pizzas, sides...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
                BasicTextField(
                  value = searchText,
                  onValueChange = { searchText = it },
                  singleLine = true,
                  textStyle =
                    MaterialTheme.typography.bodyMedium.copy(
                      color = colors.textPrimary,
                      fontWeight = FontWeight.Medium,
                    ),
                  cursorBrush = SolidColor(colors.brandOliveText),
                  modifier = Modifier.fillMaxWidth().testTag("categories_grid_search_input"),
                )
              }
              if (searchText.isNotEmpty()) {
                IconButton(
                  onClick = { searchText = "" },
                  modifier = Modifier.size(28.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(colors.surfaceContainer),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Close,
                      contentDescription = "Clear search",
                      tint = colors.textSecondary,
                      modifier = Modifier.size(14.dp),
                    )
                  }
                }
              }
            }
          }

          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            items(CategoryCollectionFilter.entries) { filter ->
              val selected = activeFilter == filter
              Surface(
                onClick = { activeFilter = filter },
                shape = RoundedCornerShape(50),
                color =
                  when {
                    selected && colors.isDark -> colors.sageSoft
                    selected -> colors.brandOlive
                    else -> colors.surfaceContainer
                  },
                border =
                  BorderStroke(
                    1.dp,
                    when {
                      selected && colors.isDark -> colors.sage.copy(alpha = 0.45f)
                      selected -> colors.brandOlive
                      else -> colors.borderSubtle
                    },
                  ),
                modifier = Modifier.testTag("categories_grid_chip_${filter.name}"),
              ) {
                Text(
                  text = filter.label,
                  style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                  color =
                    when {
                      selected && colors.isDark -> colors.sage
                      selected -> Color.White
                      else -> colors.textPrimary
                    },
                  modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                )
              }
            }
          }
        }
      }

      if (chunkedRows.isEmpty()) {
        item {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = colors.surfaceContainer,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
          ) {
            Column(
              modifier = Modifier.fillMaxWidth().padding(28.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Box(
                modifier =
                  Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(colors.surface),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.LocalFireDepartment,
                  contentDescription = null,
                  tint = colors.terracotta,
                )
              }
              Text(
                text = "No matching categories",
                style = MaterialTheme.typography.titleMedium,
                color = colors.textPrimary,
              )
              Text(
                text = "Try searching for Neapolitan, Calzones, or Salads.",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
              )
              Button(
                onClick = {
                  searchText = ""
                  activeFilter = CategoryCollectionFilter.ALL
                },
                shape = RoundedCornerShape(12.dp),
                colors =
                  ButtonDefaults.buttonColors(
                    containerColor = if (colors.isDark) colors.terracotta else colors.brandOlive
                  ),
              ) {
                Text(
                  "Show all categories",
                  color = if (colors.isDark) colors.onTerracotta else Color.White,
                  fontWeight = FontWeight.Bold,
                )
              }
            }
          }
        }
      } else {
        items(chunkedRows) { rowItems ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            rowItems.forEach { collection ->
              CategoryGridCard(
                collection = collection,
                onClick = { onOpenCollection(collection.id) },
                modifier = Modifier.weight(1f),
              )
            }
            repeat(columns - rowItems.size) {
              Spacer(modifier = Modifier.weight(1f))
            }
          }
        }
      }

      item { Spacer(modifier = Modifier.height(12.dp)) }
    }
  }
}

@Composable
private fun CategoryGridCard(
  collection: CuratedCollection,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(16.dp),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
    shadowElevation = 2.dp,
    modifier = modifier.testTag("category_grid_card_${collection.id}"),
  ) {
    Column {
      Box(
        modifier =
          Modifier
            .fillMaxWidth()
            .aspectRatio(4f / 3f)
            .background(colors.surfaceContainer),
      ) {
        PizzabiNetworkImage(
          imageUrl = PizzabiCatalog.resolveCollectionImage(collection, colors.isDark),
          fallbackResId = collection.fallbackResId,
          contentDescription = collection.title,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        if (collection.isPopular) {
          Surface(
            shape = RoundedCornerShape(50),
            color =
              if (colors.isDark) colors.surfaceLowest.copy(alpha = 0.88f)
              else colors.surface.copy(alpha = 0.92f),
            modifier = Modifier.align(Alignment.TopStart).padding(10.dp),
          ) {
            Text(
              text = "Popular",
              style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
              color = if (colors.isDark) colors.terracottaAccent else colors.terracotta,
              modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
            )
          }
        }
      }

      Column(
        modifier = Modifier.padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Text(
          text = collection.title,
          style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
          color = colors.textPrimary,
          maxLines = 2,
          minLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = collection.itemCountLabel,
            style = MaterialTheme.typography.bodySmall,
            color = colors.textSecondary,
          )
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = "Open ${collection.title}",
            tint = colors.brandOliveText,
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun CategoriesCuratedListView(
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
                when {
                  selected && colors.isDark -> colors.surfaceContainer
                  selected -> colors.brandOlive
                  else -> colors.surface
                },
              border =
                BorderStroke(
                  width = if (selected) 1.5.dp else 1.dp,
                  color =
                    when {
                      selected && colors.isDark -> colors.brass.copy(alpha = 0.45f)
                      selected -> colors.brandOlive
                      else -> colors.borderSubtle
                    },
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
                    color =
                      when {
                        selected && colors.isDark -> colors.textPrimary
                        selected -> Color.White
                        else -> colors.textPrimary
                      },
                  )
                  Text(
                    text = "$count items",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                    color =
                      when {
                        selected && colors.isDark -> colors.brass
                        selected -> Color.White.copy(alpha = 0.75f)
                        else -> colors.textSecondary
                      },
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
