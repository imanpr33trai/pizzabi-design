package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.model.CrustBakePreference
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PersonalInfoDietaryScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onSaveProfile: (
    fullName: String,
    mobileNumber: String,
    email: String,
    dietaryTags: Set<String>,
    crustBakePreference: CrustBakePreference,
    ecoCutleryOnly: Boolean,
  ) -> Unit,
  onShowToast: (String) -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val account = uiState.account

  var fullName by remember(account.fullName) { mutableStateOf(account.fullName) }
  var mobile by remember(account.mobileNumber) { mutableStateOf(account.mobileNumber) }
  var email by remember(account.email) { mutableStateOf(account.email) }
  var dietaryTags by remember(account.dietaryTags) { mutableStateOf(account.dietaryTags) }
  var crustBake by remember(account.crustBakePreference) {
    mutableStateOf(account.crustBakePreference)
  }
  var ecoCutlery by remember(account.ecoCutleryOnly) { mutableStateOf(account.ecoCutleryOnly) }

  val allDietaryPills =
    listOf(
      "Vegetarian",
      "Vegan",
      "Gluten-Sensitive",
      "Nut Allergy",
      "Dairy-Free Cheese",
      "No Mushrooms",
    )

  Scaffold(
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "Personal & Dietary",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )
    },
    bottomBar = {
      Surface(
        color = colors.surface.copy(alpha = 0.97f),
        shadowElevation = 8.dp,
        border = BorderStroke(1.dp, colors.borderSubtle),
      ) {
        Box(
          modifier =
            Modifier
              .fillMaxWidth()
              .navigationBarsPadding()
              .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
          Button(
            onClick = {
              onSaveProfile(fullName, mobile, email, dietaryTags, crustBake, ecoCutlery)
            },
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("personal_save_cta"),
          ) {
            Text(
              text = "Save Profile Changes",
              color = colors.onTerracotta,
              fontWeight = FontWeight.Bold,
            )
          }
        }
      }
    },
  ) { innerPadding ->
    Box(
      modifier = Modifier.fillMaxSize().padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier = Modifier.fillMaxSize().widthIn(max = 640.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        // Profile Avatar & Tier Card
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              PizzabiNetworkImage(
                imageUrl =
                  if (colors.isDark) PizzabiCatalog.DARK_PERSONAL_INFO_AVATAR_URL
                  else PizzabiCatalog.PROFILE_AVATAR_URL,
                fallbackResId = R.drawable.pizzabi_launcher_fg_1795872892895,
                contentDescription = fullName,
                modifier =
                  Modifier
                    .size(68.dp)
                    .clip(CircleShape)
                    .border(2.dp, colors.brass.copy(alpha = 0.6f), CircleShape),
              )
              Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                  text = fullName,
                  style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
                Text(
                  text = account.tierSubtitle,
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                )
                OutlinedButton(
                  onClick = { onShowToast("Photo updated from studio gallery") },
                  shape = RoundedCornerShape(50),
                  border = BorderStroke(1.dp, colors.borderSubtle),
                  contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                  modifier = Modifier.padding(top = 4.dp).testTag("personal_change_photo"),
                ) {
                  Icon(
                    imageVector = Icons.Filled.CameraAlt,
                    contentDescription = null,
                    tint = colors.brandOliveText,
                    modifier = Modifier.size(14.dp),
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text("Change Photo", color = colors.brandOliveText, style = MaterialTheme.typography.labelMedium)
                }
              }
            }
          }
        }

        // Editable Contact Details
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Text(
                text = "Contact & Identity",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = colors.textPrimary,
              )

              OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it },
                label = { Text("Full Name") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().testTag("personal_name_input"),
              )

              OutlinedTextField(
                value = mobile,
                onValueChange = { mobile = it },
                label = { Text("Mobile Number") },
                trailingIcon = {
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.sageSoft,
                    modifier = Modifier.padding(end = 8.dp),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Verified,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(12.dp),
                      )
                      Text("Verified", style = MaterialTheme.typography.labelSmall, color = colors.sage)
                    }
                  }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().testTag("personal_mobile_input"),
              )

              OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address") },
                trailingIcon = {
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.sageSoft,
                    modifier = Modifier.padding(end = 8.dp),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Verified,
                        contentDescription = null,
                        tint = colors.sage,
                        modifier = Modifier.size(12.dp),
                      )
                      Text("Verified", style = MaterialTheme.typography.labelSmall, color = colors.sage)
                    }
                  }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().testTag("personal_email_input"),
              )

              // Birthday Treat Banner
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (colors.isDark) colors.surfaceContainer else colors.brassSoft,
                border = BorderStroke(1.dp, colors.brass.copy(alpha = if (colors.isDark) 0.3f else 0.45f)),
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier = Modifier.padding(12.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Cake,
                    contentDescription = null,
                    tint = if (colors.isDark) colors.brass else colors.terracotta,
                    modifier = Modifier.size(20.dp),
                  )
                  Column {
                    Text(
                      text = "Birthday Treat • ${account.birthdayDate}",
                      style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                      color = colors.textPrimary,
                    )
                    Text(
                      text = "Complimentary wood-fired Margherita awaits during your birthday week!",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                }
              }
            }
          }
        }

        // Dietary & Allergen Profile
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Text(
                text = "Dietary & Allergen Profile",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = colors.textPrimary,
              )
              Text(
                text = "Automatically highlighted for our Pizzaiolos on every order ticket.",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
              )
              FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                allDietaryPills.forEach { tag ->
                  val selected = tag in dietaryTags
                  val pillBg =
                    when {
                      !selected && colors.isDark -> colors.surfaceLow
                      !selected -> colors.surfaceContainer
                      colors.isDark && (tag.contains("Allergy", ignoreCase = true) || tag.contains("No ", ignoreCase = true)) ->
                        colors.terracotta
                      colors.isDark && (tag.contains("Gluten", ignoreCase = true) || tag.contains("Dairy", ignoreCase = true)) ->
                        colors.surfaceElevated
                      colors.isDark -> colors.sageSoft
                      else -> colors.brandOlive
                    }
                  val pillFg =
                    when {
                      !selected -> if (colors.isDark) colors.textSecondary else colors.textPrimary
                      colors.isDark && (tag.contains("Allergy", ignoreCase = true) || tag.contains("No ", ignoreCase = true)) ->
                        colors.onTerracotta
                      colors.isDark && (tag.contains("Gluten", ignoreCase = true) || tag.contains("Dairy", ignoreCase = true)) ->
                        colors.brass
                      colors.isDark -> colors.sage
                      else -> Color.White
                    }
                  val pillBorder =
                    when {
                      !selected -> colors.borderSubtle
                      colors.isDark -> pillFg.copy(alpha = 0.4f)
                      else -> colors.brandOlive
                    }
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = pillBg,
                    border = BorderStroke(1.dp, pillBorder),
                    modifier =
                      Modifier
                        .clickable {
                          dietaryTags = if (selected) dietaryTags - tag else dietaryTags + tag
                        }
                        .testTag("dietary_pill_$tag"),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                      if (selected) {
                        Icon(
                          imageVector = Icons.Filled.Check,
                          contentDescription = null,
                          tint = pillFg,
                          modifier = Modifier.size(14.dp),
                        )
                      }
                      Text(
                        text = tag,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = pillFg,
                      )
                    }
                  }
                }
              }
            }
          }
        }

        // Crust & Hearth Baking Radio Cards
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.LocalFireDepartment,
                  contentDescription = null,
                  tint = colors.terracotta,
                )
                Text(
                  text = "Crust & Hearth Baking",
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
              }

              CrustBakePreference.entries.forEach { pref ->
                val selected = crustBake == pref
                Surface(
                  shape = RoundedCornerShape(14.dp),
                  color = if (selected) colors.brandOliveSoft else colors.surfaceContainer,
                  border =
                    BorderStroke(
                      width = if (selected) 1.5.dp else 1.dp,
                      color = if (selected) colors.brandOliveText else colors.borderSubtle,
                    ),
                  modifier =
                    Modifier
                      .fillMaxWidth()
                      .clip(RoundedCornerShape(14.dp))
                      .clickable { crustBake = pref }
                      .testTag("crust_pref_${pref.name}"),
                ) {
                  Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    RadioButton(
                      selected = selected,
                      onClick = { crustBake = pref },
                      colors = RadioButtonDefaults.colors(selectedColor = colors.brandOliveText),
                    )
                    Column(modifier = Modifier.weight(1f)) {
                      Text(
                        text = pref.label,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = colors.textPrimary,
                      )
                      Text(
                        text = pref.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                      )
                    }
                  }
                }
              }

              // Eco Cutlery Toggle
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = colors.sageSoft,
                modifier = Modifier.fillMaxWidth(),
              ) {
                Row(
                  modifier =
                    Modifier
                      .fillMaxWidth()
                      .clickable { ecoCutlery = !ecoCutlery }
                      .padding(horizontal = 12.dp, vertical = 10.dp)
                      .testTag("personal_eco_cutlery_toggle"),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Eco,
                      contentDescription = null,
                      tint = colors.sage,
                    )
                    Column {
                      Text(
                        text = "No single-use cutlery or napkins",
                        style = MaterialTheme.typography.titleSmall,
                        color = colors.textPrimary,
                      )
                      Text(
                        text = "Save plastic & paper on every box",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                      )
                    }
                  }
                  Switch(
                    checked = ecoCutlery,
                    onCheckedChange = { ecoCutlery = it },
                    colors =
                      SwitchDefaults.colors(
                        checkedThumbColor = if (colors.isDark) Color(0xFF263421) else Color.White,
                        checkedTrackColor = colors.sage,
                      ),
                  )
                }
              }
            }
          }
        }

        item { Spacer(modifier = Modifier.height(10.dp)) }
      }
    }
  }
}
