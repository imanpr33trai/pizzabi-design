package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PizzabiCatalog
import com.example.ui.components.PizzabiNetworkImage
import com.example.ui.components.PizzabiStackTopBar
import com.example.ui.theme.DeepOliveBrand
import com.example.ui.theme.pizzabiColors
import com.example.viewmodel.PizzabiUiState

@Composable
fun HearthRewardsScreen(
  uiState: PizzabiUiState,
  onBackClick: () -> Unit,
  onToggleTheme: () -> Unit,
  onProfileClick: () -> Unit,
  onClaimPerk: (String) -> Unit,
  onRedeemReward: (String) -> Unit,
  onBrowseMenu: () -> Unit,
) {
  val colors = MaterialTheme.pizzabiColors
  val loyalty = uiState.loyalty
  var showQrPassDialog by remember { mutableStateOf(false) }

  Scaffold(
    containerColor = colors.background,
    topBar = {
      PizzabiStackTopBar(
        title = "Hearth Rewards & Club",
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
            onClick = onBrowseMenu,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = colors.terracotta),
            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("rewards_browse_menu_cta"),
          ) {
            Icon(
              imageVector = Icons.Filled.RestaurantMenu,
              contentDescription = null,
              tint = colors.onTerracotta,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Browse Wood-Fired Menu to Earn Points",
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
        // Gold Tier Digital Membership Pass
        item {
          Surface(
            shape = RoundedCornerShape(24.dp),
            color = if (colors.isDark) colors.surfaceContainer else DeepOliveBrand,
            shadowElevation = 5.dp,
            border =
              BorderStroke(
                1.dp,
                colors.brass.copy(alpha = if (colors.isDark) 0.35f else 0.55f),
              ),
            modifier = Modifier.fillMaxWidth().testTag("rewards_pass_card"),
          ) {
            Box(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .then(
                    if (colors.isDark) {
                      Modifier.background(
                        Brush.linearGradient(
                          colors = listOf(colors.surfaceContainer, colors.surface, colors.surfaceLowest)
                        )
                      )
                    } else Modifier
                  )
            ) {
              Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.brass.copy(alpha = if (colors.isDark) 0.16f else 0.22f),
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Filled.WorkspacePremium,
                        contentDescription = null,
                        tint = colors.brass,
                        modifier = Modifier.size(14.dp),
                      )
                      Text(
                        text = "${loyalty.tierName.uppercase()} • ${loyalty.levelLabel}",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.brass,
                      )
                    }
                  }
                  OutlinedButton(
                    onClick = { showQrPassDialog = true },
                    shape = RoundedCornerShape(50),
                    colors =
                      ButtonDefaults.outlinedButtonColors(
                        containerColor = if (colors.isDark) colors.surfaceElevated else Color.Transparent
                      ),
                    border = BorderStroke(1.dp, colors.brass.copy(alpha = 0.65f)),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier.testTag("rewards_scan_oven_btn"),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.QrCode2,
                      contentDescription = null,
                      tint = colors.brass,
                      modifier = Modifier.size(15.dp),
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                      "Scan at Oven",
                      color = if (colors.isDark) colors.textPrimary else Color.White,
                      style = MaterialTheme.typography.labelMedium,
                    )
                  }
                }

                Row(
                  verticalAlignment = Alignment.Bottom,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Text(
                    text = "${loyalty.points}",
                    style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = if (colors.isDark) colors.brass else Color.White,
                  )
                  Text(
                    text = "Hearth Embers",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (colors.isDark) colors.textPrimary else colors.brass,
                    modifier = Modifier.padding(bottom = 5.dp),
                  )
                }

                LinearProgressIndicator(
                  progress = { loyalty.tierProgress },
                  color = colors.brass,
                  trackColor =
                    if (colors.isDark) colors.surfaceLowest else Color.White.copy(alpha = 0.16f),
                  modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)),
                )

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text(
                    text = "${loyalty.pointsToNextTier} Embers to ${loyalty.nextTierName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (colors.isDark) colors.textSecondary else Color(0xFFD8D4C8),
                  )
                  Text(
                    text = loyalty.memberQrId,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.brass,
                  )
                }
              }
            }
          }
        }

        // Tier Milestones Stepper
        item {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Text(
                text = "Tier Milestones",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = colors.textPrimary,
              )
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                TierMilestoneChip("Silver", "0–499", completed = true, active = false)
                TierMilestoneChip("Gold", "500–1,499", completed = true, active = true)
                TierMilestoneChip("Maestro", "1,500+", completed = false, active = false)
              }
            }
          }
        }

        // Available Hearth Perks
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
                text = "Available Hearth Perks",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = colors.textPrimary,
              )

              loyalty.perks.forEachIndexed { idx, perk ->
                if (idx > 0) HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.65f))
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Box(
                    modifier =
                      Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(if (perk.isClaimed) colors.sageSoft else colors.brassSoft),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector =
                        if (perk.isClaimed) Icons.Filled.CheckCircle else Icons.Filled.CardGiftcard,
                      contentDescription = null,
                      tint = if (perk.isClaimed) colors.sage else colors.terracotta,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = perk.title,
                      style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                      color = colors.textPrimary,
                    )
                    Text(
                      text = perk.subtitle,
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                  Button(
                    onClick = { onClaimPerk(perk.id) },
                    shape = RoundedCornerShape(50),
                    colors =
                      ButtonDefaults.buttonColors(
                        containerColor =
                          when {
                            perk.isClaimed && colors.isDark -> colors.sageSoft
                            perk.isClaimed -> colors.sage
                            else -> colors.terracotta
                          }
                      ),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    modifier = Modifier.testTag("claim_perk_${perk.id}"),
                  ) {
                    Text(
                      text = if (perk.isClaimed) "Active" else "Redeem",
                      color =
                        when {
                          perk.isClaimed && colors.isDark -> colors.sage
                          perk.isClaimed -> Color.White
                          else -> colors.onTerracotta
                        },
                      fontWeight = FontWeight.Bold,
                      fontSize = 12.sp,
                    )
                  }
                }
              }
            }
          }
        }

        // Bake House Rewards 2-Column Grid
        item {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "Bake House Rewards",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = colors.textPrimary,
              )
              Text(
                text = "${loyalty.points} Embers avail.",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = colors.terracotta,
              )
            }

            val rows = PizzabiCatalog.bakeHouseRewards.chunked(2)
            rows.forEach { rowItems ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                rowItems.forEach { reward ->
                  val redeemed = reward.id in loyalty.redeemedRewardIds
                  val canAfford = loyalty.points >= reward.pointsCost
                  Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.borderSubtle),
                    modifier = Modifier.weight(1f),
                  ) {
                    Column(
                      modifier = Modifier.padding(10.dp),
                      verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                      Box(
                        modifier =
                          Modifier
                            .fillMaxWidth()
                            .height(104.dp)
                            .clip(RoundedCornerShape(12.dp))
                      ) {
                        val resolvedRewardImage =
                          if (!colors.isDark) reward.imageUrl
                          else
                            when (reward.id) {
                              "reward_margherita" -> PizzabiCatalog.DARK_REWARD_MARGHERITA_URL
                              "reward_knots" -> PizzabiCatalog.DARK_REWARD_KNOTS_URL
                              "reward_tiramisu" -> PizzabiCatalog.DARK_REWARD_TIRAMISU_URL
                              "reward_evoo" -> PizzabiCatalog.DARK_REWARD_EVOO_URL
                              else -> reward.imageUrl
                            }
                        PizzabiNetworkImage(
                          imageUrl = resolvedRewardImage,
                          fallbackResId = reward.fallbackResId,
                          contentDescription = reward.title,
                          modifier = Modifier.fillMaxSize(),
                        )
                        Surface(
                          shape = RoundedCornerShape(50),
                          color =
                            if (colors.isDark) colors.surfaceLowest.copy(alpha = 0.9f)
                            else DeepOliveBrand.copy(alpha = 0.9f),
                          modifier = Modifier.align(Alignment.TopEnd).padding(6.dp),
                        ) {
                          Text(
                            text = "${reward.pointsCost} pts",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.brass,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                          )
                        }
                      }
                      Text(
                        text = reward.title,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                      )
                      Text(
                        text = reward.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                      )
                      Button(
                        onClick = { onRedeemReward(reward.id) },
                        shape = RoundedCornerShape(50),
                        colors =
                          ButtonDefaults.buttonColors(
                            containerColor =
                              when {
                                redeemed && colors.isDark -> colors.sageSoft
                                redeemed -> colors.sage
                                canAfford -> colors.terracotta
                                else -> colors.surfaceContainer
                              }
                          ),
                        modifier =
                          Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                            .testTag("redeem_reward_${reward.id}"),
                      ) {
                        Text(
                          text =
                            when {
                              redeemed -> "Redeemed"
                              canAfford -> "Claim Reward"
                              else -> "Need ${reward.pointsCost - loyalty.points}"
                            },
                          color =
                            when {
                              redeemed && colors.isDark -> colors.sage
                              redeemed -> Color.White
                              canAfford -> colors.onTerracotta
                              else -> colors.textSecondary
                            },
                          fontWeight = FontWeight.Bold,
                          fontSize = 12.sp,
                        )
                      }
                    }
                  }
                }
              }
            }
          }
        }

        // How to Stash Points Guide
        item {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = if (colors.isDark) colors.surfaceContainer else colors.brassSoft,
            border = BorderStroke(1.dp, colors.brass.copy(alpha = if (colors.isDark) 0.3f else 0.45f)),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              verticalAlignment = Alignment.Top,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.AutoAwesome,
                contentDescription = null,
                tint = if (colors.isDark) colors.brass else colors.terracotta,
              )
              Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                  text = "How to Stash Hearth Embers",
                  style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                  color = colors.textPrimary,
                )
                Text(
                  text = "• 10 Embers per $1 spent on wood-fired orders\n• +25 Embers for rating your delivered bake\n• 2x Embers on Friday Evening Hearth Drops",
                  style = MaterialTheme.typography.bodySmall,
                  color = colors.textSecondary,
                )
              }
            }
          }
        }

        // Recent Activity Log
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
                text = "Recent Ember Activity",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = colors.textPrimary,
              )
              loyalty.activity.forEachIndexed { idx, act ->
                if (idx > 0) HorizontalDivider(color = colors.borderSubtle.copy(alpha = 0.65f))
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = act.title,
                      style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                      color = colors.textPrimary,
                    )
                    Text(
                      text = act.dateLabel,
                      style = MaterialTheme.typography.bodySmall,
                      color = colors.textSecondary,
                    )
                  }
                  Text(
                    text = if (act.pointsDelta >= 0) "+${act.pointsDelta} pts" else "${act.pointsDelta} pts",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (act.pointsDelta >= 0) colors.sage else colors.terracotta,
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

  if (showQrPassDialog) {
    AlertDialog(
      onDismissRequest = { showQrPassDialog = false },
      title = { Text("In-Store Oven Counter Pass") },
      text = {
        Column(
          modifier = Modifier.fillMaxWidth(),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = if (colors.isDark) colors.surfaceLowest else colors.surfaceContainer,
            border = BorderStroke(1.dp, colors.borderSubtle),
            modifier = Modifier.size(132.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Filled.QrCode2,
                contentDescription = "Member QR Pass",
                tint = if (colors.isDark) colors.textPrimary else DeepOliveBrand,
                modifier = Modifier.size(96.dp),
              )
            }
          }
          Text(
            text = loyalty.memberQrId,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          )
          Text(
            text = "Show this pass at any Pizzabi brick-oven counter to earn 10 Embers/$1 & unlock priority hearth pickup.",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            color = colors.textSecondary,
          )
        }
      },
      confirmButton = {
        TextButton(onClick = { showQrPassDialog = false }) { Text("Done") }
      },
    )
  }
}

@Composable
private fun TierMilestoneChip(
  title: String,
  range: String,
  completed: Boolean,
  active: Boolean,
) {
  val colors = MaterialTheme.pizzabiColors
  Surface(
    shape = RoundedCornerShape(14.dp),
    color =
      when {
        active -> colors.brassSoft
        completed -> colors.sageSoft
        else -> colors.surfaceContainer
      },
    border =
      BorderStroke(
        width = if (active) 1.5.dp else 1.dp,
        color =
          when {
            active -> colors.brass
            completed -> colors.sage.copy(alpha = 0.45f)
            else -> colors.borderSubtle
          },
      ),
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        Icon(
          imageVector =
            if (active) Icons.Filled.LocalFireDepartment else Icons.Filled.CheckCircle,
          contentDescription = null,
          tint =
            when {
              active -> colors.terracotta
              completed -> colors.sage
              else -> colors.textSecondary
            },
          modifier = Modifier.size(14.dp),
        )
        Text(
          text = title,
          style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
          color = colors.textPrimary,
        )
      }
      Text(
        text = "$range pts",
        style = MaterialTheme.typography.labelSmall,
        color = colors.textSecondary,
      )
    }
  }
}

