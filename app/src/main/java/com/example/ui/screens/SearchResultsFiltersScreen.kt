package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PizzabiCatalog
import com.example.model.MenuItem
import com.example.model.SortOption
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SearchResultsFiltersScreen(
  uiState: PizzabiUiState,
  openFilterInitially: Boolean,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onQueryChange: (String) -> Unit,
  onToggleVegetarian: () -> Unit,
  onToggleVegan: () -> Unit,
  onToggleGlutenFree: () -> Unit,
  onMaxPriceChange: (Float) -> Unit,
  onSelectMinRating: (Double?) -> Unit,
  onToggleInStockSlot: () -> Unit,
  onCycleSort: (SortOption) -> Unit,
  onResetFilters: () -> Unit,
  onQuickAdd: (MenuItem) -> Unit,
  onUpdateCartQuantity: (String, Int) -> Unit,
  onOpenPizzaCustomizer: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  var showFilterSheet by remember(openFilterInitially) { mutableStateOf(openFilterInitially) }
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  val results = uiState.menuItems

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "Search Results",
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
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        // Search Input + Filter Button
        item {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              shadowElevation = 2.dp,
              modifier = Modifier.weight(1f).height(48.dp),
            ) {
              Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp),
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
                  if (uiState.searchQuery.isEmpty()) {
                    Text(
                      text = "Margherita, Truffle, Pepperoni...",
                      style = MaterialTheme.typography.bodyMedium,
                      color = colors.textSecondary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                  }
                  BasicTextField(
                    value = uiState.searchQuery,
                    onValueChange = onQueryChange,
                    singleLine = true,
                    textStyle =
                      MaterialTheme.typography.bodyMedium.copy(
                        color = colors.textPrimary,
                        fontWeight = FontWeight.Medium,
                      ),
                    cursorBrush = SolidColor(colors.brandOliveText),
                    modifier = Modifier.fillMaxWidth().testTag("results_search_input"),
                  )
                }
                if (uiState.searchQuery.isNotEmpty()) {
                  IconButton(
                    onClick = { onQueryChange("") },
                    modifier = Modifier.size(32.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Close,
                      contentDescription = "Clear search",
                      tint = colors.textSecondary,
                      modifier = Modifier.size(18.dp),
                    )
                  }
                }
              }
            }

            Surface(
              onClick = { showFilterSheet = true },
              shape = RoundedCornerShape(14.dp),
              color = if (colors.isDark) colors.terracotta else colors.brandOlive,
              shadowElevation = 2.dp,
              modifier = Modifier.size(48.dp).testTag("open_filter_menu_sheet_btn"),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Filled.Tune,
                  contentDescription = "Open filter menu",
                  tint = colors.onTerracotta,
                  modifier = Modifier.size(20.dp),
                )
              }
            }
          }
        }

        // Results Count + Sort Selector
        item {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text =
                if (results.size == 1) "1 result found" else "${results.size} results found",
              style = MaterialTheme.typography.bodySmall,
              color = colors.textSecondary,
            )
            Surface(
              onClick = {
                val entries = SortOption.entries
                val next = entries[(entries.indexOf(uiState.sortOption) + 1) % entries.size]
                onCycleSort(next)
              },
              shape = RoundedCornerShape(10.dp),
              color = Color.Transparent,
              modifier = Modifier.testTag("results_sort_toggle"),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.SwapVert,
                  contentDescription = "Change sort",
                  tint = colors.textPrimary,
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text = uiState.sortOption.label.uppercase(),
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
              }
            }
          }
        }

        if (results.isEmpty()) {
          item {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            ) {
              Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Text(
                  text = "No matching artisanal creations",
                  style = MaterialTheme.typography.titleMedium,
                  color = colors.textPrimary,
                )
                Text(
                  text = "Try loosening dietary, rating, or price range filters.",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                )
                TextButton(onClick = onResetFilters) {
                  Text("Reset All Filters", color = colors.terracotta, fontWeight = FontWeight.Bold)
                }
              }
            }
          }
        } else {
          items(results, key = { it.id }) { item ->
            val cartItem = uiState.cartItems.firstOrNull { it.menuItemId == item.id }
            Surface(
              onClick = { onOpenPizzaCustomizer(item.id) },
              shape = RoundedCornerShape(16.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              shadowElevation = 1.dp,
              modifier = Modifier.fillMaxWidth().testTag("search_result_card_${item.id}"),
            ) {
              Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                val resolvedResultUrl =
                  if (!colors.isDark) item.imageUrl
                  else
                    when (item.id) {
                      "hot_honey_pepperoni" -> PizzabiCatalog.DARK_SR_PEPPERONI_URL
                      "diavola_calabrese" -> PizzabiCatalog.DARK_SR_DIAVOLA_URL
                      "garlic_herb_knots", "truffle_burrata_knots" -> PizzabiCatalog.DARK_SR_KNOTS_URL
                      "artisanal_ricotta_calzone" -> PizzabiCatalog.DARK_SR_CALZONE_URL
                      else -> PizzabiCatalog.resolveMenuItemImage(item, true)
                    }
                PizzabiNetworkImage(
                  imageUrl = resolvedResultUrl,
                  fallbackResId = item.imageResId,
                  contentDescription = item.name,
                  contentScale = ContentScale.Crop,
                  modifier = Modifier.size(92.dp).clip(RoundedCornerShape(12.dp)),
                )
                Column(
                  modifier = Modifier.weight(1f),
                  verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = colors.surfaceContainer,
                    ) {
                      Text(
                        text = item.badge.label,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = colors.textPrimary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                      )
                    }
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = if (colors.isDark) colors.brass else colors.terracotta,
                        modifier = Modifier.size(13.dp),
                      )
                      Text(
                        text = "${"%.1f".format(item.rating)}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = if (colors.isDark) colors.brass else colors.terracotta,
                      )
                    }
                  }

                  Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )

                  Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodySmall,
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
                      style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                      color = if (colors.isDark) colors.brass else colors.textPrimary,
                    )
                    if (cartItem == null) {
                      Surface(
                        onClick = { onQuickAdd(item) },
                        shape = RoundedCornerShape(10.dp),
                        color = colors.terracotta,
                      ) {
                        Text(
                          text = "Add",
                          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                          color = colors.onTerracotta,
                          modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                        )
                      }
                    } else {
                      Surface(
                        shape = RoundedCornerShape(50),
                        color = colors.surfaceContainer,
                      ) {
                        Row(
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalArrangement = Arrangement.spacedBy(6.dp),
                          modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                        ) {
                          Box(
                            modifier =
                              Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(colors.surface)
                                .clickable { onUpdateCartQuantity(cartItem.id, -1) },
                            contentAlignment = Alignment.Center,
                          ) {
                            Icon(
                              imageVector = Icons.Filled.Remove,
                              contentDescription = "Decrease quantity",
                              tint = colors.textPrimary,
                              modifier = Modifier.size(14.dp),
                            )
                          }
                          Text(
                            text = cartItem.quantity.toString(),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = colors.textPrimary,
                          )
                          Box(
                            modifier =
                              Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(if (colors.isDark) colors.terracotta else colors.brandOlive)
                                .clickable { onUpdateCartQuantity(cartItem.id, 1) },
                            contentAlignment = Alignment.Center,
                          ) {
                            Icon(
                              imageVector = Icons.Filled.Add,
                              contentDescription = "Increase quantity",
                              tint = colors.onTerracotta,
                              modifier = Modifier.size(14.dp),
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

  if (showFilterSheet) {
    ModalBottomSheet(
      onDismissRequest = { showFilterSheet = false },
      sheetState = sheetState,
      containerColor = colors.surface,
      contentColor = colors.textPrimary,
    ) {
      Column(
        modifier =
          Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(bottom = 26.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "Filter Menu",
            style = MaterialTheme.typography.headlineSmall,
            color = colors.textPrimary,
          )
          TextButton(
            onClick = onResetFilters,
            modifier = Modifier.testTag("filter_menu_reset_btn"),
          ) {
            Text("Reset", color = colors.terracotta, fontWeight = FontWeight.Bold)
          }
        }

        // 1. Dietary
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "Dietary",
            style = MaterialTheme.typography.titleSmall,
            color = colors.textPrimary,
          )
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            FilterPillChip(
              label = "Vegetarian",
              selected = uiState.filterVegetarianOnly,
              onClick = onToggleVegetarian,
              testTag = "filter_dietary_veg",
            )
            FilterPillChip(
              label = "Vegan",
              selected = uiState.discovery.filterVeganOnly,
              onClick = onToggleVegan,
              testTag = "filter_dietary_vegan",
            )
            FilterPillChip(
              label = "Gluten-Free Crust",
              selected = uiState.discovery.filterGlutenFreeOnly,
              onClick = onToggleGlutenFree,
              testTag = "filter_dietary_gf",
            )
          }
        }

        // 2. Price Range
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Price Range",
              style = MaterialTheme.typography.titleSmall,
              color = colors.textPrimary,
            )
            Text(
              text = "$10 – $${uiState.discovery.maxPriceFilter.roundToInt()}",
              style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
              color = colors.brandOliveText,
            )
          }
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = colors.surfaceContainer,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
              Slider(
                value = uiState.discovery.maxPriceFilter,
                onValueChange = onMaxPriceChange,
                valueRange = 10f..30f,
                colors =
                  SliderDefaults.colors(
                    thumbColor = if (colors.isDark) colors.terracotta else colors.brandOlive,
                    activeTrackColor = if (colors.isDark) colors.terracotta else colors.brandOlive,
                    inactiveTrackColor = colors.surface,
                  ),
                modifier = Modifier.testTag("filter_price_slider"),
              )
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text("$10", style = MaterialTheme.typography.labelSmall, color = colors.textSecondary)
                Text("$20", style = MaterialTheme.typography.labelSmall, color = colors.textSecondary)
                Text("$30", style = MaterialTheme.typography.labelSmall, color = colors.textSecondary)
              }
            }
          }
        }

        // 3. Rating
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "Rating",
            style = MaterialTheme.typography.titleSmall,
            color = colors.textPrimary,
          )
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val is45 = uiState.discovery.minRatingFilter == 4.5
            val is40 = uiState.discovery.minRatingFilter == 4.0
            RatingFilterChip(
              label = "4.5+",
              selected = is45,
              onClick = { onSelectMinRating(if (is45) null else 4.5) },
              testTag = "filter_rating_45",
            )
            RatingFilterChip(
              label = "4.0+",
              selected = is40,
              onClick = { onSelectMinRating(if (is40) null else 4.0) },
              testTag = "filter_rating_40",
            )
          }
        }

        // 4. Availability
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "Availability",
            style = MaterialTheme.typography.titleSmall,
            color = colors.textPrimary,
          )
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = colors.surfaceContainer,
            modifier =
              Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable(onClick = onToggleInStockSlot)
                .testTag("filter_availability_toggle"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f),
              ) {
                Icon(
                  imageVector = Icons.Filled.Schedule,
                  contentDescription = null,
                  tint = colors.brandOliveText,
                  modifier = Modifier.size(20.dp),
                )
                Text(
                  text = "In Stock for 7:45 PM Slot",
                  style = MaterialTheme.typography.bodyMedium,
                  color = colors.textPrimary,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
              }
              Switch(
                checked = uiState.discovery.inStockSlotOnly,
                onCheckedChange = { onToggleInStockSlot() },
                colors =
                  SwitchDefaults.colors(
                    checkedThumbColor = if (colors.isDark) colors.onTerracotta else Color.White,
                    checkedTrackColor = if (colors.isDark) colors.terracotta else colors.brandOlive,
                  ),
              )
            }
          }
        }

        Button(
          onClick = { showFilterSheet = false },
          shape = RoundedCornerShape(14.dp),
          colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
          modifier = Modifier.fillMaxWidth().height(50.dp).testTag("apply_filter_menu_btn"),
        ) {
          Text(
            text = "Apply Filters (${results.size} Items)",
            color = colors.onTerracotta,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@Composable
private fun FilterPillChip(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  testTag: String,
) {
  val colors = MaterialTheme.pizzabiColors
  val selectedBg = if (colors.isDark) colors.sageSoft else colors.brandOlive
  val selectedFg = if (colors.isDark) colors.sage else Color.White
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(50),
    color = if (selected) selectedBg else colors.surfaceContainer,
    modifier = Modifier.testTag(testTag),
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodyMedium,
      color = if (selected) selectedFg else colors.textPrimary,
      modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
    )
  }
}

@Composable
private fun RatingFilterChip(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  testTag: String,
) {
  val colors = MaterialTheme.pizzabiColors
  val selectedBg = if (colors.isDark) colors.sageSoft else colors.brandOlive
  val selectedFg = if (colors.isDark) colors.sage else Color.White
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(50),
    color = if (selected) selectedBg else colors.surfaceContainer,
    modifier = Modifier.testTag(testTag),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Text(
        text = label,
        style = MaterialTheme.typography.bodyMedium,
        color = if (selected) selectedFg else colors.textPrimary,
      )
      Icon(
        imageVector = Icons.Filled.Star,
        contentDescription = null,
        tint = if (selected) colors.brass else colors.terracotta,
        modifier = Modifier.size(15.dp),
      )
    }
  }
}
