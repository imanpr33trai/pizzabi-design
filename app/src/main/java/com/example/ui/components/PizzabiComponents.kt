package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalPizza
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.LocalPizza
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.model.DeliveryAddress
import com.example.model.DietaryBadge
import com.example.model.SortOption
import com.example.ui.theme.pizzabiColors

enum class TopLevelDestination(
  val route: String,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
) {
  HOME("home", "Home", Icons.Filled.LocalPizza, Icons.Outlined.LocalPizza),
  CATEGORIES("categories", "Categories", Icons.Filled.GridView, Icons.Outlined.GridView),
  CART("cart", "Cart", Icons.Filled.ShoppingBag, Icons.Outlined.ShoppingBag),
  ORDERS("orders", "Orders", Icons.Filled.ReceiptLong, Icons.Outlined.ReceiptLong),
  PROFILE("profile", "Profile", Icons.Filled.Person, Icons.Outlined.Person),
}

@Composable
fun PizzabiNetworkImage(
  imageUrl: String,
  @DrawableRes fallbackResId: Int,
  contentDescription: String?,
  modifier: Modifier = Modifier,
  contentScale: ContentScale = ContentScale.Crop,
) {
  val context = LocalContext.current
  AsyncImage(
    model = ImageRequest.Builder(context).data(imageUrl).crossfade(true).build(),
    placeholder = painterResource(id = fallbackResId),
    error = painterResource(id = fallbackResId),
    fallback = painterResource(id = fallbackResId),
    contentDescription = contentDescription,
    contentScale = contentScale,
    modifier = modifier,
  )
}

@Composable
fun PizzabiLogoBadge(modifier: Modifier = Modifier, sizeDp: Int = 32) {
  Box(
    modifier =
      modifier
        .size(sizeDp.dp)
        .clip(CircleShape)
        .background(Color(0xFF2D3F33)),
    contentAlignment = Alignment.Center,
  ) {
    Image(
      painter = painterResource(id = R.drawable.pizzabi_launcher_fg_1795872892895),
      contentDescription = "Pizzabi Logo",
      contentScale = ContentScale.Crop,
      modifier = Modifier.size(sizeDp.dp),
    )
  }
}

@Composable
fun PizzabiProfileAvatar(onClick: () -> Unit, modifier: Modifier = Modifier) {
  val colors = MaterialTheme.pizzabiColors
  Box(
    modifier =
      modifier
        .minimumInteractiveComponentSize()
        .clip(CircleShape)
        .clickable(onClick = onClick)
        .testTag("profile_avatar_button"),
    contentAlignment = Alignment.Center,
  ) {
    Box(
      modifier =
        Modifier
          .size(34.dp)
          .clip(CircleShape)
          .border(1.5.dp, colors.brandOliveText.copy(alpha = 0.35f), CircleShape)
          .background(colors.surfaceContainer),
      contentAlignment = Alignment.Center,
    ) {
      AsyncImage(
        model = PizzabiCatalog.PROFILE_AVATAR_URL,
        contentDescription = "Open user profile",
        contentScale = ContentScale.Crop,
        modifier = Modifier.size(34.dp).clip(CircleShape),
        error = painterResource(id = R.drawable.pizzabi_launcher_fg_1795872892895),
      )
    }
  }
}

@Composable
fun PizzabiHomeTopBar(
  isDarkTheme: Boolean,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    color = colors.background.copy(alpha = 0.96f),
    tonalElevation = 0.dp,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column {
      Row(
        modifier =
          Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(60.dp)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          PizzabiLogoBadge(sizeDp = 32)
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "PIZZABI",
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.ExtraBold),
            color = colors.brandOliveText,
          )
          Spacer(modifier = Modifier.width(8.dp))
          Box(
            modifier =
              Modifier
                .size(4.dp)
                .clip(CircleShape)
                .background(colors.borderSubtle)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "ARTISANAL",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.2.sp),
            color = colors.brass,
          )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(
            onClick = onToggleTheme,
            modifier = Modifier.testTag("theme_toggle_button"),
          ) {
            Icon(
              imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
              contentDescription = "Toggle theme",
              tint = if (isDarkTheme) colors.brass else colors.textSecondary,
            )
          }
          PizzabiProfileAvatar(onClick = onProfileClick)
        }
      }
      HorizontalDivider(color = colors.borderSubtle, thickness = 1.dp)
    }
  }
}

@Composable
fun PizzabiStackTopBar(
  title: String,
  isDarkTheme: Boolean,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    color = colors.background.copy(alpha = 0.96f),
    tonalElevation = 0.dp,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column {
      Row(
        modifier =
          Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(58.dp)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f),
        ) {
          IconButton(
            onClick = onBackClick,
            modifier = Modifier.testTag("back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Go back",
              tint = colors.textPrimary,
            )
          }
          PizzabiLogoBadge(sizeDp = 28)
          Spacer(modifier = Modifier.width(10.dp))
          Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp),
            color = colors.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(
            onClick = onToggleTheme,
            modifier = Modifier.testTag("stack_theme_toggle"),
          ) {
            Icon(
              imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
              contentDescription = "Toggle theme",
              tint = if (isDarkTheme) colors.brass else colors.textSecondary,
            )
          }
          PizzabiProfileAvatar(onClick = onProfileClick)
        }
      }
      HorizontalDivider(color = colors.borderSubtle, thickness = 1.dp)
    }
  }
}

@Composable
fun PizzabiBottomNavigationBar(
  currentRoute: String,
  cartCount: Int,
  onNavigate: (TopLevelDestination) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    color = colors.surface.copy(alpha = 0.97f),
    tonalElevation = 2.dp,
    shadowElevation = 6.dp,
    modifier = modifier.fillMaxWidth(),
  ) {
    Column {
      HorizontalDivider(color = colors.borderSubtle, thickness = 1.dp)
      Row(
        modifier =
          Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .height(68.dp)
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        TopLevelDestination.entries.forEach { dest ->
          val selected = currentRoute == dest.route
          Column(
            modifier =
              Modifier
                .minimumInteractiveComponentSize()
                .clip(RoundedCornerShape(16.dp))
                .clickable { onNavigate(dest) }
                .padding(horizontal = 6.dp, vertical = 4.dp)
                .testTag("nav_tab_${dest.route}"),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
          ) {
            Box(
              modifier =
                Modifier
                  .clip(RoundedCornerShape(50))
                  .background(if (selected) colors.brandOliveSoft else Color.Transparent)
                  .padding(horizontal = 14.dp, vertical = 4.dp),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                contentDescription = dest.label,
                tint = if (selected) colors.brandOliveText else colors.textSecondary,
                modifier = Modifier.size(22.dp),
              )
              if (dest == TopLevelDestination.CART && cartCount > 0) {
                Box(
                  modifier =
                    Modifier
                      .align(Alignment.TopEnd)
                      .offset(x = 8.dp, y = (-3).dp)
                      .size(17.dp)
                      .clip(CircleShape)
                      .background(colors.terracotta),
                  contentAlignment = Alignment.Center,
                ) {
                  Text(
                    text = if (cartCount > 9) "9+" else cartCount.toString(),
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 10.sp,
                  )
                }
              }
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = dest.label,
              style =
                MaterialTheme.typography.labelMedium.copy(
                  fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                  fontSize = 11.sp,
                ),
              color = if (selected) colors.brandOliveText else colors.textSecondary,
              maxLines = 1,
            )
          }
        }
      }
    }
  }
}

@Composable
fun PizzabiNavigationRail(
  currentRoute: String,
  cartCount: Int,
  onNavigate: (TopLevelDestination) -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  NavigationRail(
    containerColor = colors.surface,
    contentColor = colors.textPrimary,
    header = {
      Spacer(modifier = Modifier.height(12.dp))
      PizzabiLogoBadge(sizeDp = 36)
      Spacer(modifier = Modifier.height(8.dp))
    },
  ) {
    TopLevelDestination.entries.forEach { dest ->
      val selected = currentRoute == dest.route
      NavigationRailItem(
        selected = selected,
        onClick = { onNavigate(dest) },
        icon = {
          Box {
            Icon(
              imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
              contentDescription = dest.label,
            )
            if (dest == TopLevelDestination.CART && cartCount > 0) {
              Box(
                modifier =
                  Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 6.dp, y = (-4).dp)
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(colors.terracotta),
                contentAlignment = Alignment.Center,
              ) {
                Text(
                  text = cartCount.toString(),
                  color = Color.White,
                  fontSize = 9.sp,
                  fontWeight = FontWeight.Bold,
                )
              }
            }
          }
        },
        label = { Text(dest.label, fontSize = 11.sp) },
        colors =
          NavigationRailItemDefaults.colors(
            selectedIconColor = colors.brandOliveText,
            selectedTextColor = colors.brandOliveText,
            indicatorColor = colors.brandOliveSoft,
            unselectedIconColor = colors.textSecondary,
            unselectedTextColor = colors.textSecondary,
          ),
      )
    }
  }
}

@Composable
fun DietaryBadgePill(badge: DietaryBadge, modifier: Modifier = Modifier) {
  val colors = MaterialTheme.pizzabiColors
  when (badge) {
    DietaryBadge.VEGETARIAN,
    DietaryBadge.VEGAN_GF -> {
      Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = colors.sageSoft,
        border = BorderStroke(1.dp, colors.sage.copy(alpha = 0.35f)),
        shadowElevation = 2.dp,
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Box(modifier = Modifier.size(7.dp).clip(CircleShape).background(colors.sage))
          Text(
            text = badge.label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = colors.brandOliveText,
          )
        }
      }
    }

    DietaryBadge.BESTSELLER -> {
      Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = colors.brassSoft,
        border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.45f)),
        shadowElevation = 2.dp,
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.LocalFireDepartment,
            contentDescription = null,
            tint = colors.brass,
            modifier = Modifier.size(14.dp),
          )
          Text(
            text = badge.label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = if (colors.isDark) colors.brass else Color(0xFF78350F),
          )
        }
      }
    }

    DietaryBadge.CHEF_SPECIAL,
    DietaryBadge.ARTISAN_SIDE,
    DietaryBadge.CRAFT_DRINK -> {
      Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = colors.surface.copy(alpha = 0.94f),
        border = BorderStroke(1.dp, colors.borderSubtle),
        shadowElevation = 2.dp,
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
          Box(modifier = Modifier.size(7.dp).clip(CircleShape).background(colors.sage))
          Text(
            text = badge.label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = colors.brandOliveText,
          )
        }
      }
    }
  }
}

@Composable
fun PizzabiDelightToast(message: String?, modifier: Modifier = Modifier) {
  val colors = MaterialTheme.pizzabiColors
  AnimatedVisibility(
    visible = message != null,
    enter = fadeIn() + slideInVertically { it / 2 },
    exit = fadeOut() + slideOutVertically { it / 2 },
    modifier = modifier,
  ) {
    if (message != null) {
      Surface(
        shape = RoundedCornerShape(50),
        color = colors.brandOlive,
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f)),
        shadowElevation = 8.dp,
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = null,
            tint = colors.brass,
            modifier = Modifier.size(18.dp),
          )
          Text(
            text = message,
            style = MaterialTheme.typography.labelLarge,
            color = Color.White,
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddressSelectorBottomSheet(
  addresses: List<DeliveryAddress>,
  selectedAddress: DeliveryAddress,
  onSelectAddress: (DeliveryAddress) -> Unit,
  onManageAddresses: (() -> Unit)? = null,
  onDismiss: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  ModalBottomSheet(
    onDismissRequest = onDismiss,
    containerColor = colors.surface,
    contentColor = colors.textPrimary,
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Text(
        text = "Deliver to",
        style = MaterialTheme.typography.headlineSmall,
        color = colors.textPrimary,
      )
      Text(
        text = "Choose where our Vespa courier should bring your wood-fired order.",
        style = MaterialTheme.typography.bodyMedium,
        color = colors.textSecondary,
      )
      addresses.forEach { addr ->
        val isSelected = addr.id == selectedAddress.id
        Surface(
          shape = RoundedCornerShape(16.dp),
          color = if (isSelected) colors.brandOliveSoft else colors.surfaceContainer,
          border =
            BorderStroke(
              width = if (isSelected) 1.5.dp else 1.dp,
              color = if (isSelected) colors.brandOliveText else colors.borderSubtle,
            ),
          modifier =
            Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(16.dp))
              .clickable {
                onSelectAddress(addr)
                onDismiss()
              },
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Box(
              modifier =
                Modifier
                  .size(40.dp)
                  .clip(CircleShape)
                  .background(colors.surface),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.LocationOn,
                contentDescription = null,
                tint = colors.terracotta,
              )
            }
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = addr.label,
                style = MaterialTheme.typography.titleSmall,
                color = colors.textPrimary,
              )
              Text(
                text = addr.street,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = colors.textPrimary,
              )
              Text(
                text = addr.instructions,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
            if (isSelected) {
              Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = "Selected",
                tint = colors.brandOliveText,
              )
            }
          }
        }
      }
      if (onManageAddresses != null) {
        Button(
          onClick = {
            onDismiss()
            onManageAddresses()
          },
          shape = RoundedCornerShape(50),
          colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
          modifier = Modifier.fillMaxWidth().height(48.dp).testTag("manage_addresses_sheet_button"),
        ) {
          Text(
            text = "Manage & Add Addresses",
            color = Color.White,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CulinaryFiltersBottomSheet(
  vegetarianOnly: Boolean,
  spicyOnly: Boolean,
  sortOption: SortOption,
  onToggleVegetarian: () -> Unit,
  onToggleSpicy: () -> Unit,
  onSelectSort: (SortOption) -> Unit,
  onReset: () -> Unit,
  onDismiss: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  ModalBottomSheet(
    onDismissRequest = onDismiss,
    containerColor = colors.surface,
    contentColor = colors.textPrimary,
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text("Culinary Filters", style = MaterialTheme.typography.headlineSmall)
        TextButton(onClick = onReset) {
          Text("Reset All", color = colors.terracotta, fontWeight = FontWeight.Bold)
        }
      }

      Surface(
        shape = RoundedCornerShape(16.dp),
        color = colors.surfaceContainer,
        border = BorderStroke(1.dp, colors.borderSubtle),
      ) {
        Column {
          Row(
            modifier =
              Modifier
                .fillMaxWidth()
                .clickable(onClick = onToggleVegetarian)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column {
              Text("Vegetarian Friendly", style = MaterialTheme.typography.titleSmall)
              Text(
                "San Marzano, Truffle & Plant-forward pies",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
              )
            }
            Switch(
              checked = vegetarianOnly,
              onCheckedChange = { onToggleVegetarian() },
              colors =
                SwitchDefaults.colors(
                  checkedThumbColor = Color.White,
                  checkedTrackColor = colors.brandOlive,
                ),
            )
          }
          HorizontalDivider(color = colors.borderSubtle)
          Row(
            modifier =
              Modifier
                .fillMaxWidth()
                .clickable(onClick = onToggleSpicy)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column {
              Text("Spicy & Bold", style = MaterialTheme.typography.titleSmall)
              Text(
                "Calabrian chilies & hot habanero honey",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
              )
            }
            Switch(
              checked = spicyOnly,
              onCheckedChange = { onToggleSpicy() },
              colors =
                SwitchDefaults.colors(
                  checkedThumbColor = Color.White,
                  checkedTrackColor = colors.terracotta,
                ),
            )
          }
        }
      }

      Text("Sort Menu By", style = MaterialTheme.typography.titleMedium)
      SortOption.entries.forEach { option ->
        Row(
          modifier =
            Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(12.dp))
              .clickable { onSelectSort(option) }
              .padding(horizontal = 8.dp, vertical = 4.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          RadioButton(
            selected = sortOption == option,
            onClick = { onSelectSort(option) },
            colors =
              RadioButtonDefaults.colors(
                selectedColor = colors.brandOliveText,
                unselectedColor = colors.textSecondary,
              ),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(option.label, style = MaterialTheme.typography.bodyLarge)
        }
      }

      Button(
        onClick = onDismiss,
        modifier = Modifier.fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
      ) {
        Text("Apply Filters", color = Color.White, fontWeight = FontWeight.Bold)
      }
    }
  }
}
