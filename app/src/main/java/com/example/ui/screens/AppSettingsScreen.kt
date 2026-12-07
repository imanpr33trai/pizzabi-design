package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PizzabiCatalog
import com.example.model.AppSettingsState
import com.example.model.ThemeAppearanceMode
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.DeepOliveBrand
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun AppSettingsScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onSelectAppearance: (ThemeAppearanceMode) -> Unit,
  onUpdateSettings: ((AppSettingsState) -> AppSettingsState) -> Unit,
  onPurgeCache: () -> Unit,
  onShowToast: (String) -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val settings = uiState.appSettings
  var showDeleteAccountDialog by remember { mutableStateOf(false) }

  Scaffold(
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "App Settings & Appearance",
        isDarkTheme = uiState.isDarkTheme,
        onBackClick = onBackClick,
        onToggleTheme = onToggleTheme,
        onProfileClick = onProfileClick,
      )
    },
  ) { innerPadding ->
    Box(
      modifier = Modifier.fillMaxSize().padding(innerPadding).navigationBarsPadding(),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier = Modifier.fillMaxSize().widthIn(max = 640.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        // Custom Kitchen Feel V2.4 Synced Banner
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = if (colors.isDark) colors.surface else DeepOliveBrand,
            border = if (colors.isDark) BorderStroke(1.dp, colors.borderSubtle) else null,
            shadowElevation = 3.dp,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "CUSTOM KITCHEN FEEL",
                  style = MaterialTheme.typography.labelSmall,
                  color = colors.brass,
                )
                Text(
                  text = "Pizzabi Studio Engine V2.4",
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                  color = if (colors.isDark) colors.textPrimary else Color.White,
                )
                Text(
                  text = "Preferences synced across devices & live oven tracker",
                  style = MaterialTheme.typography.bodySmall,
                  color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
                )
              }
              Surface(
                shape = RoundedCornerShape(50),
                color = if (colors.isDark) colors.sageSoft else colors.sage,
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = null,
                    tint = if (colors.isDark) colors.sage else Color.White,
                    modifier = Modifier.size(13.dp),
                  )
                  Text(
                    text = "SYNCED",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (colors.isDark) colors.sage else Color.White,
                  )
                }
              }
            }
          }
        }

        // Visual Appearance 3-Card Picker
        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
              text = "Visual Appearance",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
              color = colors.textPrimary,
            )
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              AppearanceModeCard(
                mode = ThemeAppearanceMode.WARM_IVORY,
                icon = Icons.Filled.LightMode,
                previewBg = Color(0xFFF7F3EA),
                previewAccent = Color(0xFF263A30),
                selected = settings.themeAppearance == ThemeAppearanceMode.WARM_IVORY,
                onClick = { onSelectAppearance(ThemeAppearanceMode.WARM_IVORY) },
                modifier = Modifier.weight(1f),
              )
              AppearanceModeCard(
                mode = ThemeAppearanceMode.NOCTURNAL,
                icon = Icons.Filled.DarkMode,
                previewBg = Color(0xFF09100C),
                previewAccent = Color(0xFFD57757),
                selected = settings.themeAppearance == ThemeAppearanceMode.NOCTURNAL,
                onClick = { onSelectAppearance(ThemeAppearanceMode.NOCTURNAL) },
                modifier = Modifier.weight(1f),
              )
              AppearanceModeCard(
                mode = ThemeAppearanceMode.OS_MATCH,
                icon = Icons.Filled.PhoneAndroid,
                previewBg = colors.surfaceContainer,
                previewAccent = colors.brass,
                selected = settings.themeAppearance == ThemeAppearanceMode.OS_MATCH,
                onClick = { onSelectAppearance(ThemeAppearanceMode.OS_MATCH) },
                modifier = Modifier.weight(1f),
              )
            }
          }
        }

        // Kitchen & Delivery Alerts
        item {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = "Kitchen & Delivery Alerts",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
              color = colors.textPrimary,
            )
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
            ) {
              Column {
                SettingsSwitchRow(
                  icon = Icons.Filled.Notifications,
                  title = "Order & Oven Tracker",
                  subtitle = "Real-time 850°F brick oven milestones",
                  checked = settings.orderOvenTrackerAlerts,
                  testTag = "setting_oven_alerts",
                  onCheckedChange = { checked ->
                    onUpdateSettings { it.copy(orderOvenTrackerAlerts = checked) }
                  },
                )
                HorizontalDivider(color = colors.borderSubtle)
                SettingsSwitchRow(
                  icon = Icons.Filled.Tune,
                  title = "Courier Proximity Ping",
                  subtitle = "Alert when Vespa courier is 300m away",
                  checked = settings.courierProximityPing,
                  testTag = "setting_courier_ping",
                  onCheckedChange = { checked ->
                    onUpdateSettings { it.copy(courierProximityPing = checked) }
                  },
                )
                HorizontalDivider(color = colors.borderSubtle)
                SettingsSwitchRow(
                  icon = Icons.Filled.Notifications,
                  title = "Hearth Drops & Seasonal Promos",
                  subtitle = "Black truffle harvests & limited-run doughs",
                  checked = settings.hearthDropsPromos,
                  testTag = "setting_hearth_drops",
                  onCheckedChange = { checked ->
                    onUpdateSettings { it.copy(hearthDropsPromos = checked) }
                  },
                )
                HorizontalDivider(color = colors.borderSubtle)
                SettingsSwitchRow(
                  icon = Icons.Filled.Notifications,
                  title = "Secret Menu & WhatsApp Concierge",
                  subtitle = "Direct chef drops on Friday evenings",
                  checked = settings.secretMenuWhatsapp,
                  testTag = "setting_whatsapp_drops",
                  onCheckedChange = { checked ->
                    onUpdateSettings { it.copy(secretMenuWhatsapp = checked) }
                  },
                )
              }
            }
          }
        }

        // Hearth Cam Preview Banner
        item {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column {
              Box(modifier = Modifier.fillMaxWidth().height(145.dp)) {
                PizzabiNetworkImage(
                  imageUrl =
                    if (colors.isDark) PizzabiCatalog.DARK_HEARTH_CAM_URL
                    else PizzabiCatalog.HEARTH_CAM_PREVIEW_URL,
                  fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
                  contentDescription = "Hearth Cam Live Preview",
                  modifier = Modifier.fillMaxSize(),
                )
                Surface(
                  shape = RoundedCornerShape(50),
                  color =
                    if (colors.isDark) colors.surfaceLowest.copy(alpha = 0.85f)
                    else colors.terracotta,
                  modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Videocam,
                      contentDescription = null,
                      tint = if (colors.isDark) colors.terracottaAccent else Color.White,
                      modifier = Modifier.size(14.dp),
                    )
                    Text(
                      text = "HEARTH CAM PREVIEW • 850°F",
                      style = MaterialTheme.typography.labelSmall,
                      color = if (colors.isDark) colors.textPrimary else Color.White,
                    )
                  }
                }
              }
              SettingsSwitchRow(
                icon = Icons.Filled.Videocam,
                title = "Auto-Stream Oven Feed",
                subtitle = "Show live brick-oven preview during Bake stage",
                checked = settings.liveHearthCamEnabled,
                testTag = "setting_hearth_cam",
                onCheckedChange = { checked ->
                  onUpdateSettings { it.copy(liveHearthCamEnabled = checked) }
                },
              )
            }
          }
        }

        // App Experience & Data
        item {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = "App Experience & Data",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
              color = colors.textPrimary,
            )
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
            ) {
              Column {
                SettingsSwitchRow(
                  icon = Icons.Filled.Tune,
                  title = "Artisanal Tactile Haptics",
                  subtitle = "Subtle vibration feedback on crust & stepper taps",
                  checked = settings.hapticsEnabled,
                  testTag = "setting_haptics",
                  onCheckedChange = { checked ->
                    onUpdateSettings { it.copy(hapticsEnabled = checked) }
                  },
                )
                HorizontalDivider(color = colors.borderSubtle)
                SettingsSwitchRow(
                  icon = Icons.Filled.Tune,
                  title = "Ultra-HD Food Photography",
                  subtitle = "Stream crisp studio pizza closeups over Wi-Fi/5G",
                  checked = settings.highResPhotos,
                  testTag = "setting_high_res",
                  onCheckedChange = { checked ->
                    onUpdateSettings { it.copy(highResPhotos = checked) }
                  },
                )
                HorizontalDivider(color = colors.borderSubtle)
                Row(
                  modifier =
                    Modifier
                      .fillMaxWidth()
                      .clickable {
                        val next =
                          if (settings.defaultOrderTab == "Active Orders") "Past Orders"
                          else "Active Orders"
                        onUpdateSettings { it.copy(defaultOrderTab = next) }
                        onShowToast("Default Orders tab: $next")
                      }
                      .padding(horizontal = 16.dp, vertical = 14.dp)
                      .testTag("setting_default_order_tab"),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Column {
                    Text("Default Orders View", style = MaterialTheme.typography.titleSmall)
                    Text(
                      "Landing tab when opening Orders Hub",
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                  Surface(shape = RoundedCornerShape(50), color = colors.brandOliveSoft) {
                    Text(
                      text = settings.defaultOrderTab,
                      style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                      color = colors.brandOliveText,
                      modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                  }
                }
              }
            }
          }
        }

        // Security & Privacy
        item {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
              text = "Security & Privacy",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
              color = colors.textPrimary,
            )
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.surface,
              border = BorderStroke(1.dp, colors.borderSubtle),
            ) {
              Column {
                SettingsSwitchRow(
                  icon = Icons.Filled.Fingerprint,
                  title = "Biometric Fast Checkout",
                  subtitle = "Verify Face/Fingerprint before Razorpay charge",
                  checked = settings.biometricCheckout,
                  testTag = "setting_biometric",
                  onCheckedChange = { checked ->
                    onUpdateSettings { it.copy(biometricCheckout = checked) }
                  },
                )
                HorizontalDivider(color = colors.borderSubtle)
                Row(
                  modifier =
                    Modifier
                      .fillMaxWidth()
                      .clickable(onClick = onPurgeCache)
                      .padding(horizontal = 16.dp, vertical = 14.dp)
                      .testTag("setting_purge_cache"),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.DeleteSweep,
                      contentDescription = null,
                      tint = colors.brandOliveText,
                    )
                    Column {
                      Text("Purge Image Cache", style = MaterialTheme.typography.titleSmall)
                      Text(
                        text = "Currently using ${settings.cacheSizeLabel}",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                      )
                    }
                  }
                  Text(
                    text = "Clear",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = colors.terracotta,
                  )
                }
                HorizontalDivider(color = colors.borderSubtle)
                Row(
                  modifier =
                    Modifier
                      .fillMaxWidth()
                      .clickable { showDeleteAccountDialog = true }
                      .padding(horizontal = 16.dp, vertical = 14.dp)
                      .testTag("setting_delete_account"),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Warning,
                      contentDescription = null,
                      tint = colors.terracotta,
                    )
                    Column {
                      Text(
                        "Delete Account & Vault Data",
                        style = MaterialTheme.typography.titleSmall,
                        color = colors.terracotta,
                      )
                      Text(
                        "Permanently erase loyalty embers & saved cards",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                      )
                    }
                  }
                }
              }
            }
          }
        }

        // Legal & Footer
        item {
          Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
          ) {
            TextButton(onClick = { onShowToast("Opened Pizzabi Terms of Hearth Service") }) {
              Text("Terms of Service", color = colors.textSecondary)
            }
            TextButton(onClick = { onShowToast("Opened Privacy & PCI Vault Policy") }) {
              Text("Privacy Policy", color = colors.textSecondary)
            }
          }
        }
      }
    }
  }

  if (showDeleteAccountDialog) {
    AlertDialog(
      onDismissRequest = { showDeleteAccountDialog = false },
      title = { Text("Delete Pizzabi Account?") },
      text = {
        Text(
          "This will permanently erase your 1,420 Hearth Embers, Gold Tier status, and Razorpay vaulted handles. Active orders must complete first."
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            showDeleteAccountDialog = false
            onShowToast("Account deletion request paused — active order #PZB-89241 in oven")
          }
        ) {
          Text("Request Deletion", color = colors.terracotta, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showDeleteAccountDialog = false }) { Text("Keep Account") }
      },
    )
  }
}

@Composable
private fun AppearanceModeCard(
  mode: ThemeAppearanceMode,
  icon: ImageVector,
  previewBg: Color,
  previewAccent: Color,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = if (selected) colors.brandOliveSoft else colors.surface,
    border =
      BorderStroke(
        width = if (selected) 1.5.dp else 1.dp,
        color = if (selected) colors.brandOliveText else colors.borderSubtle,
      ),
    modifier =
      modifier
        .clip(RoundedCornerShape(16.dp))
        .clickable(onClick = onClick)
        .testTag("appearance_${mode.name}"),
  ) {
    Column(
      modifier = Modifier.padding(12.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = previewBg,
        border = BorderStroke(1.dp, colors.borderSubtle),
        modifier = Modifier.fillMaxWidth().height(42.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = previewAccent,
            modifier = Modifier.size(20.dp),
          )
        }
      }
      Text(
        text = mode.label,
        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
        color = colors.textPrimary,
      )
      Text(
        text = mode.subtitle,
        style = MaterialTheme.typography.labelSmall,
        color = colors.textSecondary,
      )
    }
  }
}

@Composable
private fun SettingsSwitchRow(
  icon: ImageVector,
  title: String,
  subtitle: String,
  checked: Boolean,
  testTag: String,
  onCheckedChange: (Boolean) -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  Row(
    modifier =
      Modifier
        .fillMaxWidth()
        .clickable { onCheckedChange(!checked) }
        .padding(horizontal = 16.dp, vertical = 12.dp)
        .testTag(testTag),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier.weight(1f),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = colors.brandOliveText,
        modifier = Modifier.size(20.dp),
      )
      Column {
        Text(title, style = MaterialTheme.typography.titleSmall, color = colors.textPrimary)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
      }
    }
    Switch(
      checked = checked,
      onCheckedChange = onCheckedChange,
      colors =
        SwitchDefaults.colors(
          checkedThumbColor = if (colors.isDark) colors.onTerracotta else Color.White,
          checkedTrackColor = if (colors.isDark) colors.terracotta else colors.brandOlive,
        ),
    )
  }
}
