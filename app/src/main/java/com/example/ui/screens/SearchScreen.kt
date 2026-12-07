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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PizzabiCatalog
import com.example.model.MenuItem
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

private data class PopularTagData(
  val label: String,
  val icon: ImageVector,
  val highlighted: Boolean = false,
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onQueryChange: (String) -> Unit,
  onSubmitSearch: (String) -> Unit,
  onOpenFilterResults: () -> Unit,
  onRemoveRecentSearch: (String) -> Unit,
  onClearRecentSearches: () -> Unit,
  onQuickAdd: (MenuItem) -> Unit,
  onOpenPizzaCustomizer: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  val popularTags =
    listOf(
      PopularTagData("San Marzano", Icons.Filled.Eco, highlighted = true),
      PopularTagData("72h Sourdough", Icons.Filled.BakeryDining),
      PopularTagData("Burrata", Icons.Filled.AutoAwesome),
      PopularTagData("Tiramisu", Icons.Filled.Coffee),
    )

  val quickCravingIds = listOf("diavola_calabrese", "garlic_herb_knots", "tiramisu_al_forno")
  val quickCravings =
    quickCravingIds.mapNotNull { id -> PizzabiCatalog.menuItems.firstOrNull { it.id == id } }
  val addedState = remember { mutableStateMapOf<String, Boolean>() }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "Search Menu",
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
        verticalArrangement = Arrangement.spacedBy(20.dp),
      ) {
        // 1. Search Input Bar Row
        item {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
              shadowElevation = 2.dp,
              modifier = Modifier.weight(1f).height(52.dp),
            ) {
              Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                IconButton(onClick = onBackClick) {
                  Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Go back",
                    tint = colors.textPrimary,
                    modifier = Modifier.size(20.dp),
                  )
                }
                Icon(
                  imageVector = Icons.Filled.Search,
                  contentDescription = null,
                  tint = colors.brandOliveText,
                  modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                  if (uiState.searchQuery.isEmpty()) {
                    Text(
                      text = "Search pizzas, toppings, or sides...",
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
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions =
                      KeyboardActions(onSearch = { onSubmitSearch(uiState.searchQuery) }),
                    modifier = Modifier.fillMaxWidth().testTag("dedicated_search_input"),
                  )
                }
                if (uiState.searchQuery.isNotEmpty()) {
                  IconButton(
                    onClick = { onQueryChange("") },
                    modifier = Modifier.testTag("dedicated_search_clear"),
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(26.dp)
                          .clip(CircleShape)
                          .background(colors.surfaceContainer),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Clear search",
                        tint = colors.textSecondary,
                        modifier = Modifier.size(15.dp),
                      )
                    }
                  }
                }
              }
            }

            Surface(
              onClick = onOpenFilterResults,
              shape = RoundedCornerShape(16.dp),
              color = if (colors.isDark) colors.terracotta else colors.brandOlive,
              shadowElevation = 2.dp,
              modifier = Modifier.size(52.dp).testTag("search_open_results_filter_btn"),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Filled.Tune,
                  contentDescription = "Open search results and filters",
                  tint = colors.onTerracotta,
                  modifier = Modifier.size(22.dp),
                )
              }
            }
          }
        }

        // 2. Recent Searches
        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "Recent Searches",
                style = MaterialTheme.typography.titleMedium,
                color = colors.textPrimary,
              )
              if (uiState.discovery.recentSearches.isNotEmpty()) {
                TextButton(
                  onClick = onClearRecentSearches,
                  modifier = Modifier.testTag("clear_all_recent_searches"),
                ) {
                  Text(
                    text = "CLEAR ALL",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = colors.terracotta,
                  )
                }
              }
            }

            if (uiState.discovery.recentSearches.isEmpty()) {
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = colors.surfaceContainer,
                border = BorderStroke(1.dp, colors.borderSubtle),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Text(
                  text = "No recent searches. Tap a trending tag below to explore.",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                  modifier = Modifier.padding(16.dp),
                )
              }
            } else {
              FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                uiState.discovery.recentSearches.forEach { term ->
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.surfaceContainer,
                    border = BorderStroke(1.dp, colors.borderSubtle),
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      modifier = Modifier.padding(start = 14.dp, end = 6.dp, top = 4.dp, bottom = 4.dp),
                    ) {
                      Text(
                        text = term,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.textPrimary,
                        modifier =
                          Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSubmitSearch(term) }
                            .padding(vertical = 4.dp, horizontal = 2.dp),
                      )
                      Spacer(modifier = Modifier.width(4.dp))
                      Box(
                        modifier =
                          Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .clickable { onRemoveRecentSearch(term) },
                        contentAlignment = Alignment.Center,
                      ) {
                        Icon(
                          imageVector = Icons.Filled.Close,
                          contentDescription = "Remove $term",
                          tint = colors.textSecondary,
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

        // 3. Popular Right Now
        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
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

            FlowRow(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              popularTags.forEach { tag ->
                val highlightBg =
                  if (colors.isDark) colors.terracotta.copy(alpha = 0.2f) else colors.brandOlive
                val highlightFg = if (colors.isDark) colors.terracottaAccent else Color.White
                Surface(
                  onClick = { onSubmitSearch(tag.label) },
                  shape = RoundedCornerShape(50),
                  color = if (tag.highlighted) highlightBg else colors.surface,
                  border =
                    BorderStroke(
                      1.dp,
                      when {
                        tag.highlighted && colors.isDark -> colors.terracotta.copy(alpha = 0.45f)
                        tag.highlighted -> colors.brandOlive
                        else -> colors.borderSubtle
                      },
                    ),
                  shadowElevation = 1.dp,
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Icon(
                      imageVector = tag.icon,
                      contentDescription = null,
                      tint =
                        when {
                          tag.highlighted -> highlightFg
                          tag.label == "Burrata" -> colors.brandOliveText
                          else -> colors.terracotta
                        },
                      modifier = Modifier.size(15.dp),
                    )
                    Text(
                      text = tag.label,
                      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                      color = if (tag.highlighted) highlightFg else colors.textPrimary,
                    )
                  }
                }
              }
            }
          }
        }

        // 4. Quick Cravings
        item {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Quick Cravings",
              style = MaterialTheme.typography.titleMedium,
              color = colors.textPrimary,
            )
            Text(
              text = "READY IN 15M",
              style = MaterialTheme.typography.labelSmall,
              color = colors.textSecondary,
            )
          }
        }

        items(quickCravings, key = { it.id }) { item ->
          val isAdded = addedState[item.id] == true
          val tagBadge =
            when (item.id) {
              "diavola_calabrese" -> "BEST SELLER"
              "garlic_herb_knots" -> "SHAREABLE"
              else -> "HOUSE MADE"
            }

          Surface(
            onClick = { onOpenPizzaCustomizer(item.id) },
            shape = RoundedCornerShape(18.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            shadowElevation = 1.dp,
            modifier = Modifier.fillMaxWidth().testTag("quick_craving_${item.id}"),
          ) {
            Row(
              modifier = Modifier.padding(10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              PizzabiNetworkImage(
                imageUrl = PizzabiCatalog.resolveMenuItemImage(item, colors.isDark),
                fallbackResId = item.imageResId,
                contentDescription = item.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(80.dp).clip(RoundedCornerShape(14.dp)),
              )
              Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp),
              ) {
                Surface(
                  shape = RoundedCornerShape(50),
                  color = colors.surfaceContainer,
                ) {
                  Text(
                    text = tagBadge,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color =
                      if (tagBadge == "SHAREABLE") colors.textSecondary else colors.brandOliveText,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                  )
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
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
              }
              Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Text(
                  text = "$${"%.0f".format(item.basePrice)}",
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                  color = if (colors.isDark) colors.brass else colors.textPrimary,
                )
                Button(
                  onClick = {
                    onQuickAdd(item)
                    addedState[item.id] = !(addedState[item.id] ?: false)
                  },
                  shape = RoundedCornerShape(12.dp),
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor =
                        when {
                          isAdded && colors.isDark -> colors.sageSoft
                          isAdded -> colors.brandOlive
                          else -> colors.terracotta
                        },
                    ),
                  contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                  modifier = Modifier.height(38.dp),
                ) {
                  if (isAdded) {
                    Icon(
                      imageVector = Icons.Filled.Check,
                      contentDescription = null,
                      tint = if (colors.isDark) colors.sage else Color.White,
                      modifier = Modifier.size(15.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                      "Added",
                      color = if (colors.isDark) colors.sage else Color.White,
                      fontSize = 12.sp,
                      fontWeight = FontWeight.Bold,
                    )
                  } else {
                    Text("+ Add", color = colors.onTerracotta, fontSize = 12.sp, fontWeight = FontWeight.Bold)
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
