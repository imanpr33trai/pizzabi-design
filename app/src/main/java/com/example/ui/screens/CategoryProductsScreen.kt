package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PizzabiCatalog
import com.example.model.MenuItem
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

private enum class CategoryQuickFilter(val label: String) {
  ALL("All"),
  VEGETARIAN("Vegetarian"),
  SPICY("Spicy"),
  CHEF_PICK("Chef's Pick"),
}

@Composable
fun CategoryProductsScreen(
  collectionId: String,
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onOpenFilterSheet: () -> Unit,
  onOpenPizzaCustomizer: (String) -> Unit,
  onQuickAdd: (MenuItem) -> Unit,
  onUpdateCartQuantity: (String, Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val collection =
    PizzabiCatalog.curatedCollections.firstOrNull { it.id == collectionId }
      ?: PizzabiCatalog.curatedCollections.first()

  var activeFilter by remember { mutableStateOf(CategoryQuickFilter.ALL) }

  val baseItems =
    PizzabiCatalog.menuItems.filter { item ->
      collection.id in item.collectionIds || collection.id == "wood_fired_neapolitan" && item.isPizza
    }
  val filteredItems =
    baseItems.filter { item ->
      when (activeFilter) {
        CategoryQuickFilter.ALL -> true
        CategoryQuickFilter.VEGETARIAN -> item.isVegetarian
        CategoryQuickFilter.SPICY -> item.isSpicy
        CategoryQuickFilter.CHEF_PICK -> item.isChefPick
      }
    }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = collection.title,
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
        contentPadding = PaddingValues(bottom = 28.dp),
      ) {
        // Subheader & Filter Trigger
        item {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
          ) {
            Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
              Surface(
                shape = RoundedCornerShape(50),
                color = if (colors.isDark) colors.surfaceContainer else colors.brassSoft,
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = null,
                    tint = if (colors.isDark) colors.brass else Color(0xFF78350F),
                    modifier = Modifier.size(13.dp),
                  )
                  Text(
                    text = collection.badgeLabel.uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.5.sp),
                    color = if (colors.isDark) colors.brass else Color(0xFF78350F),
                  )
                }
              }
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = collection.title,
                style = MaterialTheme.typography.headlineMedium,
                color = colors.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Text(
                text = collection.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
                modifier = Modifier.padding(top = 2.dp),
              )
            }

            Surface(
              onClick = onOpenFilterSheet,
              shape = CircleShape,
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              shadowElevation = 2.dp,
              modifier = Modifier.size(44.dp).testTag("category_products_filter_btn"),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Filled.Tune,
                  contentDescription = "Filter and sort products",
                  tint = colors.textPrimary,
                  modifier = Modifier.size(20.dp),
                )
              }
            }
          }
        }

        // Quick-Filter Chips
        item {
          LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            items(CategoryQuickFilter.entries) { filter ->
              val selected = activeFilter == filter
              val selectedBg = if (colors.isDark) colors.sageSoft else colors.brandOlive
              val selectedFg = if (colors.isDark) colors.sage else Color.White
              Surface(
                onClick = { activeFilter = filter },
                shape = RoundedCornerShape(50),
                color = if (selected) selectedBg else colors.surfaceContainer,
                border =
                  BorderStroke(
                    1.dp,
                    when {
                      selected && colors.isDark -> colors.sage.copy(alpha = 0.45f)
                      selected -> colors.brandOlive
                      else -> colors.borderSubtle
                    },
                  ),
                modifier = Modifier.testTag("cat_prod_chip_${filter.name}"),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                  when (filter) {
                    CategoryQuickFilter.ALL -> Unit
                    CategoryQuickFilter.VEGETARIAN ->
                      Icon(
                        imageVector = Icons.Filled.Eco,
                        contentDescription = null,
                        tint = if (selected) selectedFg else colors.sage,
                        modifier = Modifier.size(16.dp),
                      )
                    CategoryQuickFilter.SPICY ->
                      Icon(
                        imageVector = Icons.Filled.Whatshot,
                        contentDescription = null,
                        tint = if (selected) selectedFg else colors.terracotta,
                        modifier = Modifier.size(16.dp),
                      )
                    CategoryQuickFilter.CHEF_PICK ->
                      Icon(
                        imageVector = Icons.Filled.WorkspacePremium,
                        contentDescription = null,
                        tint = if (selected) selectedFg else colors.brass,
                        modifier = Modifier.size(16.dp),
                      )
                  }
                  Text(
                    text = filter.label,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (selected) selectedFg else colors.textPrimary,
                  )
                }
              }
            }
          }
        }

        item { Spacer(modifier = Modifier.height(10.dp)) }

        if (filteredItems.isEmpty()) {
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            ) {
              Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Text(
                  text = "No matching items in ${collection.title}",
                  style = MaterialTheme.typography.titleMedium,
                  color = colors.textPrimary,
                )
                Button(
                  onClick = { activeFilter = CategoryQuickFilter.ALL },
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = if (colors.isDark) colors.terracotta else colors.brandOlive
                    ),
                ) {
                  Text(
                    "Show All",
                    color = if (colors.isDark) colors.onTerracotta else Color.White,
                  )
                }
              }
            }
          }
        } else {
          items(filteredItems, key = { it.id }) { item ->
            val cartItem = uiState.cartItems.firstOrNull { it.menuItemId == item.id }
            Surface(
              onClick = { onOpenPizzaCustomizer(item.id) },
              shape = RoundedCornerShape(20.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              shadowElevation = 2.dp,
              modifier =
                Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 16.dp, vertical = 7.dp)
                  .testTag("cat_prod_card_${item.id}"),
            ) {
              Column {
                Box(modifier = Modifier.fillMaxWidth().height(190.dp)) {
                  PizzabiNetworkImage(
                    imageUrl = PizzabiCatalog.resolveMenuItemImage(item, colors.isDark),
                    fallbackResId = item.imageResId,
                    contentDescription = item.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                  )

                  Row(
                    modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    if (item.isSpicy) {
                      Surface(
                        shape = RoundedCornerShape(50),
                        color = colors.terracotta.copy(alpha = 0.94f),
                      ) {
                        Row(
                          modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                          Icon(
                            imageVector = Icons.Filled.Whatshot,
                            contentDescription = null,
                            tint = colors.onTerracotta,
                            modifier = Modifier.size(13.dp),
                          )
                          Text(
                            text = "SPICY",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.onTerracotta,
                          )
                        }
                      }
                    } else if (item.isVegetarian) {
                      Surface(
                        shape = RoundedCornerShape(50),
                        color = colors.sageSoft.copy(alpha = 0.95f),
                      ) {
                        Row(
                          modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                          Icon(
                            imageVector = Icons.Filled.Eco,
                            contentDescription = null,
                            tint = colors.brandOliveText,
                            modifier = Modifier.size(13.dp),
                          )
                          Text(
                            text = "VEG",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.brandOliveText,
                          )
                        }
                      }
                    }

                    if (item.isChefPick) {
                      Surface(
                        shape = RoundedCornerShape(50),
                        color =
                          if (colors.isDark) colors.surfaceLowest.copy(alpha = 0.9f)
                          else colors.brassSoft.copy(alpha = 0.96f),
                      ) {
                        Row(
                          modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                          Icon(
                            imageVector = Icons.Filled.WorkspacePremium,
                            contentDescription = null,
                            tint = if (colors.isDark) colors.brass else Color(0xFF78350F),
                            modifier = Modifier.size(13.dp),
                          )
                          Text(
                            text = "CHEF'S PICK",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (colors.isDark) colors.brass else Color(0xFF78350F),
                          )
                        }
                      }
                    }
                  }

                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.surface.copy(alpha = 0.95f),
                    shadowElevation = 2.dp,
                    modifier = Modifier.align(Alignment.BottomEnd).padding(12.dp),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = colors.brass,
                        modifier = Modifier.size(15.dp),
                      )
                      Text(
                        text = "${"%.1f".format(item.rating)}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = colors.textPrimary,
                      )
                    }
                  }
                }

                Column(
                  modifier = Modifier.padding(14.dp),
                  verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = colors.textPrimary,
                  )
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
                    Text(
                      text = "$${"%.2f".format(item.basePrice)}",
                      style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                      color = if (colors.isDark) colors.brass else colors.textPrimary,
                    )
                    if (cartItem == null) {
                      Button(
                        onClick = { onQuickAdd(item) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        modifier = Modifier.height(42.dp).testTag("cat_prod_add_${item.id}"),
                      ) {
                        Icon(
                          imageVector = Icons.Filled.Add,
                          contentDescription = null,
                          tint = colors.onTerracotta,
                          modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Add", color = colors.onTerracotta, fontWeight = FontWeight.Bold)
                      }
                    } else {
                      Surface(
                        shape = RoundedCornerShape(50),
                        color = colors.surfaceContainer,
                      ) {
                        Row(
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(8.dp),
                          modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        ) {
                          Box(
                            modifier =
                              Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(colors.surface)
                                .clickable { onUpdateCartQuantity(cartItem.id, -1) },
                            contentAlignment = Alignment.Center,
                          ) {
                            Icon(
                              imageVector = Icons.Filled.Remove,
                              contentDescription = "Decrease quantity",
                              tint = colors.textPrimary,
                              modifier = Modifier.size(16.dp),
                            )
                          }
                          Text(
                            text = cartItem.quantity.toString(),
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = colors.textPrimary,
                          )
                          Box(
                            modifier =
                              Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(if (colors.isDark) colors.terracotta else colors.brandOlive)
                                .clickable { onUpdateCartQuantity(cartItem.id, 1) },
                            contentAlignment = Alignment.Center,
                          ) {
                            Icon(
                              imageVector = Icons.Filled.Add,
                              contentDescription = "Increase quantity",
                              tint = colors.onTerracotta,
                              modifier = Modifier.size(16.dp),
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
    }
  }
}
