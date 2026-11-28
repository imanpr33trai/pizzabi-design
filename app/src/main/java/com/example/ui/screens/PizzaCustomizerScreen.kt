package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PizzabiCatalog
import com.example.model.CrustOption
import com.example.model.ExtraTopping
import com.example.model.MenuItem
import com.example.model.PizzaSize
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors

@Composable
fun PizzaCustomizerScreen(
  pizza: MenuItem,
  isDarkTheme: Boolean,
  isFavorite: Boolean,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onToggleFavorite: () -> Unit,
  onAddToCart: (PizzaSize, CrustOption, List<ExtraTopping>, Int, Double, String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors

  var selectedSize by remember(pizza.id) { mutableStateOf(PizzaSize.MEDIUM_12) }
  var selectedCrust by remember(pizza.id) { mutableStateOf(CrustOption.NEAPOLITAN) }
  val selectedToppingIds =
    remember(pizza.id) {
      mutableStateListOf<String>().apply {
        if (pizza.defaultHotHoneyChecked) add("hot_honey")
      }
    }
  var instructions by remember(pizza.id) { mutableStateOf("") }
  var quantity by remember(pizza.id) { mutableIntStateOf(1) }
  var rotationDeg by remember { mutableFloatStateOf(0f) }

  val targetScale =
    when (selectedSize) {
      PizzaSize.PERSONAL_10 -> 0.88f
      PizzaSize.MEDIUM_12 -> 1.0f
      PizzaSize.LARGE_14 -> 1.06f
    }
  val animatedScale by
    animateFloatAsState(
      targetValue = targetScale,
      animationSpec = spring(dampingRatio = 0.65f, stiffness = 400f),
      label = "pizza_size_scale",
    )

  val sizePrice =
    when (selectedSize) {
      PizzaSize.PERSONAL_10 -> pizza.personalPrice
      PizzaSize.MEDIUM_12 -> pizza.mediumPrice
      PizzaSize.LARGE_14 -> pizza.largePrice
    }
  val chosenToppings = PizzabiCatalog.extraToppings.filter { it.id in selectedToppingIds }
  val unitPrice = sizePrice + selectedCrust.extraCost + chosenToppings.sumOf { it.price }
  val totalPrice = unitPrice * quantity

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "Pizza Customizer",
        isDarkTheme = isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )
    },
    bottomBar = {
      Surface(
        color = colors.surface.copy(alpha = 0.97f),
        shadowElevation = 10.dp,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column {
          HorizontalDivider(color = colors.borderSubtle)
          Row(
            modifier =
              Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            // Quantity Stepper on Warm Neutral Surface
            Surface(
              shape = RoundedCornerShape(50),
              color = colors.surfaceContainer,
              border = BorderStroke(1.dp, colors.borderSubtle),
              modifier = Modifier.height(50.dp),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                IconButton(
                  onClick = { if (quantity > 1) quantity-- },
                  modifier = Modifier.size(38.dp).testTag("customizer_qty_minus"),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Remove,
                    contentDescription = "Decrease quantity",
                    tint = colors.textPrimary,
                    modifier = Modifier.size(18.dp),
                  )
                }
                Text(
                  text = "$quantity",
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                  modifier = Modifier.width(22.dp),
                  textAlign = TextAlign.Center,
                )
                IconButton(
                  onClick = { if (quantity < 10) quantity++ },
                  modifier = Modifier.size(38.dp).testTag("customizer_qty_plus"),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Increase quantity",
                    tint = colors.textPrimary,
                    modifier = Modifier.size(18.dp),
                  )
                }
              }
            }

            // Terracotta Add to Cart Primary Action
            Button(
              onClick = {
                onAddToCart(
                  selectedSize,
                  selectedCrust,
                  chosenToppings,
                  quantity,
                  unitPrice,
                  instructions,
                )
              },
              shape = RoundedCornerShape(50),
              colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
              contentPadding = PaddingValues(horizontal = 18.dp),
              modifier = Modifier.weight(1f).height(50.dp).testTag("customizer_add_to_cart"),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.ShoppingBag,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp),
                  )
                  Text(
                    text = "Add to Cart",
                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                    color = Color.White,
                  )
                }
                Text(
                  text = "$${"%.2f".format(totalPrice)}",
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                  color = Color.White,
                )
              }
            }
          }
        }
      }
    },
  ) { innerPadding ->
    Box(
      modifier = Modifier.fillMaxSize().padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      Column(
        modifier =
          Modifier
            .fillMaxSize()
            .widthIn(max = 640.dp)
            .verticalScroll(rememberScrollState()),
      ) {
        // 1. Immersive Product Showcase Container
        Box(
          modifier =
            Modifier
              .fillMaxWidth()
              .background(colors.surfaceContainer.copy(alpha = 0.72f))
              .padding(top = 14.dp, bottom = 20.dp)
        ) {
          // Ambient Hearth Glow
          Box(
            modifier =
              Modifier
                .align(Alignment.TopCenter)
                .size(230.dp)
                .clip(CircleShape)
                .background(
                  Brush.radialGradient(
                    colors = listOf(colors.brass.copy(alpha = 0.16f), Color.Transparent)
                  )
                )
          )

          Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Surface(
                shape = RoundedCornerShape(50),
                color = colors.brassSoft,
                border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.35f)),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = null,
                    tint = colors.brass,
                    modifier = Modifier.size(15.dp),
                  )
                  Text(
                    text = "Chef's Choice",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = if (colors.isDark) colors.brass else colors.textPrimary,
                  )
                }
              }

              Surface(
                onClick = onToggleFavorite,
                shape = CircleShape,
                color = colors.surface.copy(alpha = 0.95f),
                border = BorderStroke(1.dp, colors.borderSubtle),
                shadowElevation = 2.dp,
                modifier = Modifier.size(38.dp).testTag("customizer_fav_button"),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector =
                      if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Save to favorites",
                    tint = if (isFavorite) colors.terracotta else colors.textSecondary,
                    modifier = Modifier.size(19.dp),
                  )
                }
              }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // 360 Drag-to-rotate Pizza Visual
            Box(
              modifier =
                Modifier
                  .size(260.dp)
                  .pointerInput(Unit) {
                    detectHorizontalDragGestures { _, dragAmount ->
                      rotationDeg += dragAmount * 0.45f
                    }
                  },
              contentAlignment = Alignment.Center,
            ) {
              Box(
                modifier =
                  Modifier
                    .size(246.dp)
                    .scale(animatedScale)
                    .shadow(16.dp, CircleShape)
                    .clip(CircleShape)
                    .background(colors.surfaceContainer)
                    .rotate(rotationDeg),
                contentAlignment = Alignment.Center,
              ) {
                PizzabiNetworkImage(
                  imageUrl = pizza.imageUrl,
                  fallbackResId = pizza.imageResId,
                  contentDescription = pizza.name,
                  modifier = Modifier.fillMaxSize().clip(CircleShape),
                )
              }

              Surface(
                shape = RoundedCornerShape(50),
                color = colors.textPrimary.copy(alpha = 0.86f),
                shadowElevation = 4.dp,
                modifier = Modifier.align(Alignment.BottomEnd).padding(end = 6.dp, bottom = 4.dp),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Autorenew,
                    contentDescription = null,
                    tint = colors.background,
                    modifier = Modifier.size(14.dp),
                  )
                  Text(
                    text = "Artisanal View (Drag to rotate)",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.2.sp),
                    color = colors.background,
                  )
                }
              }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Prep & Artisanal Badges Row
            Row(
              modifier = Modifier.padding(horizontal = 16.dp),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Surface(
                shape = RoundedCornerShape(50),
                color = colors.sageSoft,
                border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.35f)),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(if (pizza.isSpicy) colors.terracotta else colors.sage)
                  )
                  Text(
                    text = if (pizza.isSpicy) "Spicy Kick" else "Artisan Fresh",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.sage,
                  )
                }
              }

              InfoMiniChip(icon = Icons.Filled.Timer, label = pizza.prepTime)
              InfoMiniChip(
                icon = Icons.Filled.LocalFireDepartment,
                label = "${pizza.calories} kcal",
              )
            }
          }
        }

        HorizontalDivider(color = colors.borderSubtle)

        // 2. Customization Workspace
        Column(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 18.dp),
          verticalArrangement = Arrangement.spacedBy(22.dp),
        ) {
          // Header Block
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = pizza.name,
              style = MaterialTheme.typography.headlineMedium,
              color = colors.textPrimary,
            )
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Filled.Star,
                  contentDescription = null,
                  tint = colors.brass,
                  modifier = Modifier.size(17.dp),
                )
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                  text = "${pizza.rating}",
                  style = MaterialTheme.typography.labelLarge,
                  color = colors.brass,
                )
              }
              Text("•", color = colors.textSecondary.copy(alpha = 0.5f))
              Text(
                text = "${pizza.reviewCount} verified reviews",
                style =
                  MaterialTheme.typography.bodyMedium.copy(
                    textDecoration = TextDecoration.Underline
                  ),
                color = colors.textSecondary,
              )
              Text("•", color = colors.textSecondary.copy(alpha = 0.5f))
              Text(
                text = "From $${"%.2f".format(pizza.priceFromLabel)}",
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                color = colors.terracotta,
              )
            }
            Text(
              text = pizza.description,
              style = MaterialTheme.typography.bodyLarge.copy(fontSize = 14.sp),
              color = colors.textSecondary,
            )
          }

          // Section 1: Choose Size
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text("1. Choose Size", style = MaterialTheme.typography.titleMedium)
              Text(
                text = "REQUIRED",
                style = MaterialTheme.typography.labelSmall,
                color = colors.terracotta,
              )
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              PizzaSize.entries.forEach { size ->
                val isSelected = size == selectedSize
                val price =
                  when (size) {
                    PizzaSize.PERSONAL_10 -> pizza.personalPrice
                    PizzaSize.MEDIUM_12 -> pizza.mediumPrice
                    PizzaSize.LARGE_14 -> pizza.largePrice
                  }
                Surface(
                  onClick = { selectedSize = size },
                  shape = RoundedCornerShape(14.dp),
                  color =
                    if (isSelected) {
                      if (colors.isDark) colors.surfaceContainer else Color(0xFFF2F6F3)
                    } else {
                      colors.surface
                    },
                  border =
                    BorderStroke(
                      width = if (isSelected) 2.dp else 1.dp,
                      color = if (isSelected) colors.brandOliveText else colors.borderSubtle,
                    ),
                  modifier = Modifier.weight(1f).testTag("size_card_${size.name}"),
                ) {
                  Column(
                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                  ) {
                    Box(
                      modifier =
                        Modifier
                          .size(28.dp)
                          .clip(CircleShape)
                          .background(
                            if (isSelected) colors.brandOlive else colors.surfaceContainer
                          ),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector =
                          if (isSelected) Icons.Filled.Check
                          else Icons.Filled.RadioButtonUnchecked,
                        contentDescription = null,
                        tint = if (isSelected) Color.White else colors.textSecondary,
                        modifier = Modifier.size(16.dp),
                      )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                      text = size.label,
                      style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.5.sp),
                      color = colors.textPrimary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                      text = size.slices,
                      style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                      color = colors.textSecondary,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                      text = "$${"%.2f".format(price)}",
                      style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                      color = colors.textPrimary,
                    )
                  }
                }
              }
            }
          }

          // Section 2: Artisan Crust
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text("2. Artisan Crust", style = MaterialTheme.typography.titleMedium)
              Text(
                text = "REQUIRED",
                style = MaterialTheme.typography.labelSmall,
                color = colors.terracotta,
              )
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              CrustOption.entries.forEach { crust ->
                val isSelected = crust == selectedCrust
                Surface(
                  onClick = { selectedCrust = crust },
                  shape = RoundedCornerShape(14.dp),
                  color = colors.surface,
                  border =
                    BorderStroke(
                      width = if (isSelected) 1.5.dp else 1.dp,
                      color = if (isSelected) colors.brandOliveText else colors.borderSubtle,
                    ),
                  modifier = Modifier.fillMaxWidth().testTag("crust_card_${crust.id}"),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      modifier = Modifier.weight(1f),
                    ) {
                      RadioButton(
                        selected = isSelected,
                        onClick = { selectedCrust = crust },
                        colors =
                          RadioButtonDefaults.colors(
                            selectedColor = colors.brandOliveText,
                            unselectedColor = colors.textSecondary,
                          ),
                      )
                      Spacer(modifier = Modifier.width(6.dp))
                      Column {
                        Text(
                          text = crust.title,
                          style = MaterialTheme.typography.titleSmall,
                          color = colors.textPrimary,
                        )
                        Text(
                          text = crust.subtitle,
                          style = MaterialTheme.typography.bodySmall,
                          color = colors.textSecondary,
                        )
                      }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                      text =
                        if (crust.extraCost == 0.0) "Included"
                        else "+ $${"%.2f".format(crust.extraCost)}",
                      style =
                        MaterialTheme.typography.labelLarge.copy(
                          fontWeight =
                            if (crust.extraCost == 0.0) FontWeight.Medium else FontWeight.SemiBold
                        ),
                      color =
                        if (crust.extraCost == 0.0) colors.textSecondary else colors.terracotta,
                    )
                  }
                }
              }
            }
          }

          // Section 3: Add Extra Toppings
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text("3. Add Extra Toppings", style = MaterialTheme.typography.titleMedium)
              Text(
                text = "Optional",
                style = MaterialTheme.typography.labelMedium,
                color = colors.textSecondary,
              )
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              PizzabiCatalog.extraToppings.forEach { topping ->
                val checked = topping.id in selectedToppingIds
                Surface(
                  onClick = {
                    if (checked) selectedToppingIds.remove(topping.id)
                    else selectedToppingIds.add(topping.id)
                  },
                  shape = RoundedCornerShape(14.dp),
                  color = colors.surface,
                  border =
                    BorderStroke(
                      width = if (checked) 1.5.dp else 1.dp,
                      color = if (checked) colors.brandOliveText else colors.borderSubtle,
                    ),
                  modifier = Modifier.fillMaxWidth().testTag("topping_${topping.id}"),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      modifier = Modifier.weight(1f),
                    ) {
                      Checkbox(
                        checked = checked,
                        onCheckedChange = { isChecked ->
                          if (isChecked) {
                            if (topping.id !in selectedToppingIds) selectedToppingIds.add(topping.id)
                          } else {
                            selectedToppingIds.remove(topping.id)
                          }
                        },
                        colors =
                          CheckboxDefaults.colors(
                            checkedColor = colors.brandOlive,
                            checkmarkColor = Color.White,
                          ),
                      )
                      Text(
                        text = topping.name,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = colors.textPrimary,
                      )
                    }
                    Text(
                      text =
                        if (topping.price == 0.0) "Free" else "+$${"%.2f".format(topping.price)}",
                      style = MaterialTheme.typography.labelLarge,
                      color = if (topping.price == 0.0) colors.sage else colors.terracotta,
                      modifier = Modifier.padding(end = 6.dp),
                    )
                  }
                }
              }
            }
          }

          // Section 4: Special Cooking Instructions
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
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
                  imageVector = Icons.Filled.Description,
                  contentDescription = null,
                  tint = colors.textSecondary,
                  modifier = Modifier.size(18.dp),
                )
                Text(
                  text = "Special Cooking Instructions",
                  style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp),
                  color = colors.textPrimary,
                )
              }
              Text(
                text = "${instructions.length}/120",
                style = MaterialTheme.typography.labelMedium,
                color = colors.textSecondary,
              )
            }

            OutlinedTextField(
              value = instructions,
              onValueChange = { if (it.length <= 120) instructions = it },
              placeholder = {
                Text(
                  text = "Well done crust, honey on side, cut into square slices…",
                  style = MaterialTheme.typography.bodyMedium,
                  color = colors.textSecondary.copy(alpha = 0.65f),
                )
              },
              minLines = 2,
              maxLines = 3,
              shape = RoundedCornerShape(14.dp),
              colors =
                OutlinedTextFieldDefaults.colors(
                  focusedContainerColor = colors.surfaceContainer.copy(alpha = 0.7f),
                  unfocusedContainerColor = colors.surfaceContainer.copy(alpha = 0.7f),
                  focusedBorderColor = colors.brandOliveText,
                  unfocusedBorderColor = colors.borderSubtle,
                ),
              modifier = Modifier.fillMaxWidth().testTag("customizer_instructions_input"),
            )
          }

          Spacer(modifier = Modifier.height(8.dp))
        }
      }
    }
  }
}

@Composable
private fun InfoMiniChip(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  label: String,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(50),
    color = colors.surface,
    border = BorderStroke(1.dp, colors.borderSubtle),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = colors.textSecondary,
        modifier = Modifier.size(13.dp),
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = colors.textSecondary,
      )
    }
  }
}
