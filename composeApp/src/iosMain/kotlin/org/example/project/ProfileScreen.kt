package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ─────────────────────────────────────────────────────────────────────
//  DATA
// ─────────────────────────────────────────────────────────────────────
private data class MenuSection(val title: String, val items: List<MenuItem>)
private data class MenuItem(val emoji: String, val label: String, val value: String = "", val color: Color = Color(0xFF7F5AF0))

private data class StatItem(val label: String, val value: String, val emoji: String)

// ─────────────────────────────────────────────────────────────────────
//  SCREEN
// ─────────────────────────────────────────────────────────────────────
@Composable
actual fun ProfileScreen() {

    val gradientBrush = Brush.linearGradient(
        listOf(Color(0xFF7F5AF0), Color(0xFFFF6B6B))
    )

    val stats = listOf(
        StatItem("Orders",   "24",    "📦"),
        StatItem("Wishlist", "12",    "❤️"),
        StatItem("Reviews",  "8",     "⭐"),
        StatItem("Points",   "1,240", "🏆"),
    )

    val menuSections = listOf(
        MenuSection(
            "Account",
            listOf(
                MenuItem("👤", "Edit Profile",        color = Color(0xFF7F5AF0)),
                MenuItem("📍", "Saved Addresses",     color = Color(0xFFFF8E53)),
                MenuItem("💳", "Payment Methods",     color = Color(0xFF6BCB77)),
                MenuItem("🔔", "Notifications",       color = Color(0xFF4ECDC4)),
            )
        ),
        MenuSection(
            "Orders",
            listOf(
                MenuItem("📦", "My Orders",           color = Color(0xFFFF6B6B)),
                MenuItem("↩️", "Returns & Refunds",   color = Color(0xFFFF8E53)),
                MenuItem("⭐", "My Reviews",           color = Color(0xFFFFD700)),
                MenuItem("🎟️", "Coupons & Vouchers",  color = Color(0xFF4ECDC4)),
            )
        ),
        MenuSection(
            "Preferences",
            listOf(
                MenuItem("🌙", "Dark Mode",           color = Color(0xFF7F5AF0)),
                MenuItem("🌐", "Language",  "English", color = Color(0xFF6BCB77)),
                MenuItem("💰", "Currency",  "USD",     color = Color(0xFFFF8E53)),
                MenuItem("🔒", "Privacy & Security",  color = Color(0xFFE94560)),
            )
        ),
        MenuSection(
            "Support",
            listOf(
                MenuItem("💬", "Help Center",         color = Color(0xFF4ECDC4)),
                MenuItem("📋", "Terms & Conditions",  color = Color(0xFF888888)),
                MenuItem("ℹ️",  "About ShopEasy",     color = Color(0xFF888888)),
            )
        ),
    )

    var darkModeEnabled   by remember { mutableStateOf(true)  }
    var notifEnabled      by remember { mutableStateOf(true)  }

    // ── UI ────────────────────────────────────────────────────────────
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F0F))
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 40.dp)
        ) {

            // ── HERO HEADER ───────────────────────────────────────────
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp)
                ) {
                    // Gradient background
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color(0xFF1C1040), Color(0xFF0F0F0F))
                                )
                            )
                    )

                    // Decorative circles
                    Box(
                        modifier = Modifier
                            .size(200.dp)
                            .offset((-40).dp, (-40).dp)
                            .clip(CircleShape)
                            .background(Color(0xFF7F5AF0).copy(alpha = 0.08f))
                    )
                    Box(
                        modifier = Modifier
                            .size(150.dp)
                            .align(Alignment.TopEnd)
                            .offset(40.dp, (-20).dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFF6B6B).copy(alpha = 0.06f))
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 52.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Avatar
                        Box(contentAlignment = Alignment.BottomEnd) {
                            Box(
                                modifier = Modifier
                                    .size(90.dp)
                                    .clip(CircleShape)
                                    .background(gradientBrush),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("👤", fontSize = 40.sp)
                            }
                            // Edit badge
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF1A1A1A))
                                    .padding(2.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF7F5AF0)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("✏️", fontSize = 12.sp)
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        Text(
                            "Alex Johnson",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "alex.johnson@email.com",
                            color = Color.White.copy(alpha = 0.45f),
                            fontSize = 13.sp
                        )

                        // Member badge
//                        Box(
//                            modifier = Modifier
//                                .clip(RoundedCornerShape(20.dp))
//                                .background(
//                                    Brush.horizontalGradient(
//                                        listOf(
//                                            Color(0xFFFFD700).copy(alpha = 0.2f),
//                                            Color(0xFFFF8E53).copy(alpha = 0.2f)
//                                        )
//                                    )
//                                )
//                                .padding(horizontal = 14.dp, vertical = 6.dp)
//                        ) {
//                            Row(verticalAlignment = Alignment.CenterVertically) {
//                                Text("👑", fontSize = 12.sp)
//                                Spacer(Modifier.width(5.dp))
//                                Text(
//                                    "Gold Member",
//                                    color = Color(0xFFFFD700),
//                                    fontSize = 12.sp,
//                                    fontWeight = FontWeight.Bold
//                                )
//                            }
//                        }
                    }
                }
            }

            // ── STATS ROW ─────────────────────────────────────────────
//            item {
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(horizontal = 20.dp)
//                        .clip(RoundedCornerShape(22.dp))
//                        .background(Color(0xFF1A1A1A))
//                        .padding(vertical = 20.dp, horizontal = 8.dp)
//                ) {
//                    Row(
//                        modifier = Modifier.fillMaxWidth(),
//                        horizontalArrangement = Arrangement.SpaceEvenly
//                    ) {
//                        stats.forEachIndexed { index, stat ->
//                            // Divider between items
//                            if (index > 0) {
//                                Box(
//                                    modifier = Modifier
//                                        .width(1.dp)
//                                        .height(40.dp)
//                                        .background(Color.White.copy(alpha = 0.07f))
//                                )
//                            }
//                            Column(
//                                horizontalAlignment = Alignment.CenterHorizontally,
//                                verticalArrangement = Arrangement.Center
//                            ) {
//                                Text(stat.emoji, fontSize = 18.sp)
//                                Spacer(Modifier.height(4.dp))
//                                Text(
//                                    stat.value,
//                                    color = Color.White,
//                                    fontSize = 18.sp,
//                                    fontWeight = FontWeight.ExtraBold
//                                )
//                                Text(
//                                    stat.label,
//                                    color = Color.White.copy(alpha = 0.4f),
//                                    fontSize = 11.sp
//                                )
//                            }
//                        }
//                    }
//                }
//                Spacer(Modifier.height(20.dp))
//            }

            // ── LOYALTY CARD ──────────────────────────────────────────
//            item {
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(horizontal = 20.dp)
//                        .clip(RoundedCornerShape(22.dp))
//                        .background(
//                            Brush.linearGradient(
//                                listOf(Color(0xFF1C1040), Color(0xFF2D1060))
//                            )
//                        )
//                        .padding(20.dp)
//                ) {
//                    Column {
//                        Row(
//                            modifier = Modifier.fillMaxWidth(),
//                            horizontalArrangement = Arrangement.SpaceBetween,
//                            verticalAlignment = Alignment.CenterVertically
//                        ) {
//                            Column {
//                                Text(
//                                    "Loyalty Points",
//                                    color = Color.White.copy(alpha = 0.6f),
//                                    fontSize = 12.sp
//                                )
//                                Spacer(Modifier.height(2.dp))
//                                Row(verticalAlignment = Alignment.Bottom) {
//                                    Text(
//                                        "1,240",
//                                        color = Color.White,
//                                        fontSize = 32.sp,
//                                        fontWeight = FontWeight.ExtraBold
//                                    )
//                                    Spacer(Modifier.width(6.dp))
//                                    Text(
//                                        "pts",
//                                        color = Color(0xFF7F5AF0),
//                                        fontSize = 16.sp,
//                                        fontWeight = FontWeight.Bold,
//                                        modifier = Modifier.padding(bottom = 4.dp)
//                                    )
//                                }
//                            }
//                            Box(
//                                modifier = Modifier
//                                    .size(52.dp)
//                                    .clip(CircleShape)
//                                    .background(Color(0xFF7F5AF0).copy(alpha = 0.2f)),
//                                contentAlignment = Alignment.Center
//                            ) {
//                                Text("🏆", fontSize = 24.sp)
//                            }
//                        }
//
//                        Spacer(Modifier.height(16.dp))
//
//                        // Progress to next tier
//                        Row(
//                            modifier = Modifier.fillMaxWidth(),
//                            horizontalArrangement = Arrangement.SpaceBetween
//                        ) {
//                            Text(
//                                "760 pts to Platinum",
//                                color = Color.White.copy(alpha = 0.45f),
//                                fontSize = 11.sp
//                            )
//                            Text(
//                                "62%",
//                                color = Color(0xFF7F5AF0),
//                                fontSize = 11.sp,
//                                fontWeight = FontWeight.Bold
//                            )
//                        }
//                        Spacer(Modifier.height(6.dp))
//                        Box(
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .height(6.dp)
//                                .clip(RoundedCornerShape(3.dp))
//                                .background(Color.White.copy(alpha = 0.08f))
//                        ) {
//                            Box(
//                                modifier = Modifier
//                                    .fillMaxWidth(0.62f)
//                                    .fillMaxHeight()
//                                    .clip(RoundedCornerShape(3.dp))
//                                    .background(gradientBrush)
//                            )
//                        }
//
//                        Spacer(Modifier.height(14.dp))
//
//                        Box(
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .clip(RoundedCornerShape(12.dp))
//                                .background(Color.White.copy(alpha = 0.06f))
//                                .clickable { }
//                                .padding(vertical = 10.dp),
//                            contentAlignment = Alignment.Center
//                        ) {
//                            Text(
//                                "Redeem Points →",
//                                color = Color(0xFF7F5AF0),
//                                fontWeight = FontWeight.Bold,
//                                fontSize = 13.sp
//                            )
//                        }
//                    }
//                }
//                Spacer(Modifier.height(24.dp))
//            }

            // ── MENU SECTIONS ─────────────────────────────────────────
            menuSections.forEach { section ->
                item {
                    Text(
                        section.title,
                        color = Color.White.copy(alpha = 0.4f),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 24.dp)
                    )
                    Spacer(Modifier.height(10.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color(0xFF1A1A1A))
                    ) {
                        Column {
                            section.items.forEachIndexed { index, item ->
                                // Special toggles
                                val isToggle = item.label == "Dark Mode" ||
                                        item.label == "Notifications"
                                val isToggleOn = when (item.label) {
                                    "Dark Mode"     -> darkModeEnabled
                                    "Notifications" -> notifEnabled
                                    else            -> false
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            when (item.label) {
                                                "Dark Mode"     -> darkModeEnabled = !darkModeEnabled
                                                "Notifications" -> notifEnabled    = !notifEnabled
                                            }
                                        }
                                        .padding(horizontal = 18.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Icon box
                                    Box(
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(item.color.copy(alpha = 0.12f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(item.emoji, fontSize = 18.sp)
                                    }

                                    Spacer(Modifier.width(14.dp))

                                    Text(
                                        item.label,
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.weight(1f)
                                    )

                                    // Right side
                                    when {
                                        isToggle -> {
                                            // Toggle switch
                                            Box(
                                                modifier = Modifier
                                                    .width(48.dp)
                                                    .height(26.dp)
                                                    .clip(CircleShape)
                                                    .background(
                                                        if (isToggleOn) gradientBrush
                                                        else SolidColor(Color(0xFF2A2A2A))
                                                    )
                                                    .padding(3.dp),
                                                contentAlignment = if (isToggleOn)
                                                    Alignment.CenterEnd else Alignment.CenterStart
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(20.dp)
                                                        .clip(CircleShape)
                                                        .background(Color.White)
                                                )
                                            }
                                        }
                                        item.value.isNotEmpty() -> {
                                            Text(
                                                item.value,
                                                color = Color.White.copy(alpha = 0.35f),
                                                fontSize = 13.sp
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                "›",
                                                color = Color.White.copy(alpha = 0.2f),
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Light
                                            )
                                        }
                                        else -> {
                                            Text(
                                                "›",
                                                color = Color.White.copy(alpha = 0.2f),
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Light
                                            )
                                        }
                                    }
                                }

                                // Divider between items (not after last)
                                if (index < section.items.lastIndex) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(1.dp)
                                            .padding(start = 70.dp)
                                            .background(Color.White.copy(alpha = 0.05f))
                                    )
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                }
            }

            // ── SIGN OUT ──────────────────────────────────────────────
            item {
                Spacer(Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0xFFFF6B6B).copy(alpha = 0.1f))
                        .clickable { }
                        .padding(vertical = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🚪", fontSize = 18.sp)
                        Spacer(Modifier.width(10.dp))
                        Text(
                            "Sign Out",
                            color = Color(0xFFFF6B6B),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                Text(
                    "ShopEasy v2.4.1",
                    color = Color.White.copy(alpha = 0.18f),
                    fontSize = 11.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────
//  HELPER — SolidColor shorthand for background()
// ─────────────────────────────────────────────────────────────────────
private fun SolidColor(color: Color): Brush = Brush.linearGradient(listOf(color, color))