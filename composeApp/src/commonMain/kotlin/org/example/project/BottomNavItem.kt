package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class BottomNavItem(
    val label: String,
    val emoji: String,
    val route: String
)

val bottomNavItems = listOf(
    BottomNavItem("Home",    "🏠", "home"),
    BottomNavItem("Search",  "🔍", "search"),
    BottomNavItem("Cart",    "🛒", "cart"),
    BottomNavItem("Wishlist","❤️", "wishlist"),
    BottomNavItem("Profile", "👤", "profile"),
)


// ─────────────────────────────────────────────
// 2.  SCREENS  (one per tab)
// ─────────────────────────────────────────────
@Composable
fun HomeTabScreen() = PlaceholderScreen("🏠", "Home", Color(0xFF7F5AF0))

@Composable
fun SearchTabScreen() = PlaceholderScreen("🔍", "Search", Color(0xFFFF6B6B))

@Composable
fun CartTabScreen() = PlaceholderScreen("🛒", "Cart", Color(0xFF2CB67D))

@Composable
fun WishlistTabScreen() = PlaceholderScreen("❤️", "Wishlist", Color(0xFFFF8E53))

@Composable
fun ProfileTabScreen() = PlaceholderScreen("👤", "Profile", Color(0xFF4ECDC4))

@Composable
private fun PlaceholderScreen(emoji: String, title: String, color: Color) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F0F)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text(emoji, fontSize = 44.sp)
            }
            Spacer(Modifier.height(20.dp))
            Text(title, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold,
                color = Color.White)
            Spacer(Modifier.height(8.dp))
            Text("$title screen content goes here",
                color = Color.White.copy(alpha = 0.4f), fontSize = 14.sp)
        }
    }
}

// ─────────────────────────────────────────────
// 3.  CUSTOM BOTTOM NAV BAR
// ─────────────────────────────────────────────
@Composable
fun BottomNavBar(
    items: List<BottomNavItem>,
    selectedRoute: String,
    onItemClick: (String) -> Unit
) {
    val accentBrush = Brush.horizontalGradient(
        listOf(Color(0xFF7F5AF0), Color(0xFFFF6B6B))
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1A1A1A))
    ) {
        // Top divider line
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.White.copy(alpha = 0.07f))
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                val isSelected = item.route == selectedRoute
                NavBarItem(
                    item = item,
                    isSelected = isSelected,
                    accentBrush = accentBrush,
                    onClick = { onItemClick(item.route) }
                )
            }
        }
    }
}

@Composable
private fun NavBarItem(
    item: BottomNavItem,
    isSelected: Boolean,
    accentBrush: Brush,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Icon container
        Box(
            modifier = Modifier
                .size(if (isSelected) 44.dp else 38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(
                    if (isSelected) accentBrush
                    else Brush.linearGradient(
                        listOf(Color.Transparent, Color.Transparent)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = item.emoji,
                fontSize = if (isSelected) 22.sp else 20.sp
            )
        }

        Spacer(Modifier.height(4.dp))

        // Label
        Text(
            text = item.label,
            fontSize = 10.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) Color.White else Color.White.copy(alpha = 0.35f)
        )

        // Active dot indicator
        Spacer(Modifier.height(3.dp))
        Box(
            modifier = Modifier
                .size(4.dp)
                .clip(CircleShape)
                .background(
                    if (isSelected) Color(0xFF7F5AF0)
                    else Color.Transparent
                )
        )
    }
}