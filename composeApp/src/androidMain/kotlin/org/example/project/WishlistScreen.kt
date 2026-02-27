package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ─────────────────────────────────────────────────────────────────────
//  KMP-SAFE FORMATTER
// ─────────────────────────────────────────────────────────────────────
private fun Double.formatPrice(): String {
    val rounded = (this * 100).toLong()
    val dollars = rounded / 100
    val cents   = rounded % 100
    return "\$$dollars.${cents.toString().padStart(2, '0')}"
}

// ─────────────────────────────────────────────────────────────────────
//  DATA MODEL
// ─────────────────────────────────────────────────────────────────────
private data class WishlistItem(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val originalPrice: Double,
    val emoji: String,
    val accentColor: Color,
    val rating: String,
    val inStock: Boolean = true
)

// ─────────────────────────────────────────────────────────────────────
//  SCREEN
// ─────────────────────────────────────────────────────────────────────
@Composable
actual fun WishlistScreen() {

    val gradientBrush = Brush.horizontalGradient(
        listOf(Color(0xFF7F5AF0), Color(0xFFFF6B6B))
    )

    var wishlistItems by remember {
        mutableStateOf(
            listOf(
                WishlistItem(1,  "iPhone 15 Pro",      "Phones",     999.0,  1199.0, "📱", Color(0xFFFF6B6B), "4.9 ⭐", true),
                WishlistItem(2,  "MacBook Pro M3",     "Laptops",   2499.0,  2799.0, "💻", Color(0xFF7F5AF0), "4.9 ⭐", true),
                WishlistItem(3,  "Nike Air Max",       "Shoes",      189.0,   249.0, "👟", Color(0xFF6BCB77), "4.7 ⭐", true),
                WishlistItem(4,  "Apple Watch Ultra",  "Watches",    799.0,   999.0, "⌚", Color(0xFFFF8E53), "4.8 ⭐", false),
                WishlistItem(5,  "AirPods Pro",        "Headphones", 249.0,   329.0, "🎧", Color(0xFF4ECDC4), "4.8 ⭐", true),
                WishlistItem(6,  "Sony WH-1000XM5",   "Headphones", 349.0,   429.0, "🎧", Color(0xFF4ECDC4), "4.9 ⭐", false),
                WishlistItem(7,  "Premium Hoodie",     "Clothing",    89.0,   129.0, "👕", Color(0xFFE94560), "4.5 ⭐", true),
                WishlistItem(8,  "Dell XPS 15",        "Laptops",   1799.0,  1999.0, "💻", Color(0xFF7F5AF0), "4.6 ⭐", true),
            )
        )
    }

    val categories = listOf("All", "Phones", "Laptops", "Shoes", "Watches", "Headphones", "Clothing")
    var selectedCategory by remember { mutableStateOf("All") }
    var cartItems        by remember { mutableStateOf(setOf<Int>()) }

    val filtered = if (selectedCategory == "All") wishlistItems
    else wishlistItems.filter { it.category == selectedCategory }

    val totalValue  = wishlistItems.sumOf { it.price }
    val totalSaving = wishlistItems.sumOf { it.originalPrice - it.price }

    // ── UI ────────────────────────────────────────────────────────────
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F0F))
    ) {
        if (wishlistItems.isEmpty()) {

            // ── EMPTY STATE ──────────────────────────────────────────
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF1E1E1E)),
                        contentAlignment = Alignment.Center
                    ) { Text("❤️", fontSize = 52.sp) }

                    Spacer(Modifier.height(24.dp))
                    Text(
                        "Your wishlist is empty",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Save items you love and\ncome back to them anytime.",
                        color = Color.White.copy(alpha = 0.35f),
                        fontSize = 14.sp,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    Spacer(Modifier.height(32.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(gradientBrush)
                            .clickable { }
                            .padding(horizontal = 32.dp, vertical = 14.dp)
                    ) {
                        Text(
                            "Explore Products →",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
            }

        } else {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 40.dp)
            ) {

                // ── HEADER ───────────────────────────────────────────
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color(0xFF1C1C1C), Color(0xFF0F0F0F))
                                )
                            )
                            .padding(horizontal = 24.dp)
                            .padding(top = 52.dp, bottom = 20.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        "My Wishlist",
                                        fontSize = 32.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color.White
                                    )
                                    Text(
                                        "${wishlistItems.size} saved item${if (wishlistItems.size != 1) "s" else ""}",
                                        color = Color.White.copy(alpha = 0.35f),
                                        fontSize = 14.sp
                                    )
                                }

                                // Heart icon
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFE94560).copy(alpha = 0.15f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("❤️", fontSize = 22.sp)
                                }
                            }
                        }
                    }
                }

                // ── SUMMARY CARDS ─────────────────────────────────────
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Total Value card
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(18.dp))
                                .background(Color(0xFF1A1A1A))
                                .padding(16.dp)
                        ) {
                            Column {
                                Text("💎", fontSize = 20.sp)
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    totalValue.formatPrice(),
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    "Total Value",
                                    color = Color.White.copy(alpha = 0.4f),
                                    fontSize = 11.sp
                                )
                            }
                        }

                        // Total Saving card
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(18.dp))
                                .background(Color(0xFF2CB67D).copy(alpha = 0.12f))
                                .padding(16.dp)
                        ) {
                            Column {
                                Text("🏷️", fontSize = 20.sp)
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    totalSaving.formatPrice(),
                                    color = Color(0xFF2CB67D),
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    "You Save",
                                    color = Color(0xFF2CB67D).copy(alpha = 0.6f),
                                    fontSize = 11.sp
                                )
                            }
                        }

                        // Items count card
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(18.dp))
                                .background(Color(0xFF7F5AF0).copy(alpha = 0.12f))
                                .padding(16.dp)
                        ) {
                            Column {
                                Text("📦", fontSize = 20.sp)
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    "${wishlistItems.count { it.inStock }}/${wishlistItems.size}",
                                    color = Color(0xFF7F5AF0),
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    "In Stock",
                                    color = Color(0xFF7F5AF0).copy(alpha = 0.6f),
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                }

                // ── ADD ALL TO CART BANNER ────────────────────────────
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(gradientBrush)
                            .clickable { cartItems = wishlistItems.map { it.id }.toSet() }
                            .padding(horizontal = 20.dp, vertical = 14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    "Add All to Cart",
                                    color = Color.White,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp
                                )
                                Text(
                                    "${wishlistItems.count { it.inStock }} items available",
                                    color = Color.White.copy(alpha = 0.7f),
                                    fontSize = 12.sp
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color.White.copy(alpha = 0.2f))
                                    .padding(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    "🛒  Add All",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                }

                // ── CATEGORY FILTER ───────────────────────────────────
                item {
                    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Saved Items",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                            Text(
                                "Sort ⚙️",
                                fontSize = 13.sp,
                                color = Color(0xFF7F5AF0),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(Modifier.height(12.dp))

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(categories) { cat ->
                                val isSelected = cat == selectedCategory
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(20.dp))
                                        .background(
                                            if (isSelected) gradientBrush
                                            else Brush.linearGradient(
                                                listOf(Color(0xFF1E1E1E), Color(0xFF1E1E1E))
                                            )
                                        )
                                        .clickable { selectedCategory = cat }
                                        .padding(horizontal = 16.dp, vertical = 9.dp)
                                ) {
                                    Text(
                                        cat,
                                        color = if (isSelected) Color.White
                                        else Color.White.copy(alpha = 0.45f),
                                        fontSize = 13.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold
                                        else FontWeight.Normal
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.height(14.dp))
                    }
                }

                // ── WISHLIST ITEMS ────────────────────────────────────
                items(filtered, key = { it.id }) { item ->
                    val isInCart   = item.id in cartItems

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 6.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .background(Color(0xFF1A1A1A))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // ── Product image ─────────────────────────
                            Box(
                                modifier = Modifier
                                    .size(86.dp)
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(item.accentColor.copy(alpha = 0.1f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(item.emoji, fontSize = 38.sp)

                                // Out of stock overlay
                                if (!item.inStock) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .clip(RoundedCornerShape(18.dp))
                                            .background(Color.Black.copy(alpha = 0.55f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            "Out of\nStock",
                                            color = Color.White,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.width(14.dp))

                            // ── Info ──────────────────────────────────
                            Column(modifier = Modifier.weight(1f)) {
                                // Category tag
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(item.accentColor.copy(alpha = 0.12f))
                                        .padding(horizontal = 7.dp, vertical = 3.dp)
                                ) {
                                    Text(
                                        item.category,
                                        color = item.accentColor,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }

                                Spacer(Modifier.height(5.dp))

                                Text(
                                    item.name,
                                    color = if (item.inStock) Color.White
                                    else Color.White.copy(alpha = 0.4f),
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Spacer(Modifier.height(3.dp))

                                Text(
                                    item.rating,
                                    color = Color.White.copy(alpha = 0.35f),
                                    fontSize = 11.sp
                                )

                                Spacer(Modifier.height(6.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        item.price.formatPrice(),
                                        color = Color.White,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        item.originalPrice.formatPrice(),
                                        color = Color.White.copy(alpha = 0.28f),
                                        fontSize = 12.sp,
                                        textDecoration = TextDecoration.LineThrough
                                    )

                                    Spacer(Modifier.width(6.dp))

                                    // Discount badge
                                    val discountPct = (((item.originalPrice - item.price) /
                                            item.originalPrice) * 100).toInt()
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(Color(0xFF2CB67D).copy(alpha = 0.15f))
                                            .padding(horizontal = 5.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            "-$discountPct%",
                                            color = Color(0xFF2CB67D),
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.width(10.dp))

                            // ── Right actions ─────────────────────────
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                // Remove from wishlist
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFE94560).copy(alpha = 0.12f))
                                        .clickable {
                                            wishlistItems = wishlistItems.filter { it.id != item.id }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("🗑", fontSize = 14.sp)
                                }

                                // Add to cart / added indicator
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            if (!item.inStock)
                                                Brush.linearGradient(
                                                    listOf(Color(0xFF2A2A2A), Color(0xFF2A2A2A))
                                                )
                                            else if (isInCart)
                                                Brush.linearGradient(
                                                    listOf(Color(0xFF2CB67D), Color(0xFF2CB67D))
                                                )
                                            else gradientBrush
                                        )
                                        .clickable {
                                            if (item.inStock) {
                                                cartItems = if (isInCart)
                                                    cartItems - item.id
                                                else
                                                    cartItems + item.id
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        when {
                                            !item.inStock -> "✕"
                                            isInCart      -> "✓"
                                            else          -> "🛒"
                                        },
                                        fontSize = if (!item.inStock || isInCart) 16.sp else 14.sp,
                                        color = if (!item.inStock)
                                            Color.White.copy(alpha = 0.3f)
                                        else Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // ── RECENTLY VIEWED ───────────────────────────────────
                item {
                    Spacer(Modifier.height(24.dp))
                    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "You Might Also Like",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                            Text(
                                "See all →",
                                fontSize = 13.sp,
                                color = Color(0xFF7F5AF0),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(Modifier.height(12.dp))

                        val suggestions = listOf(
                            Triple("Samsung S24", "📱", Color(0xFFFF6B6B)),
                            Triple("iPad Pro",    "📟", Color(0xFF7F5AF0)),
                            Triple("PS5",         "🎮", Color(0xFF4ECDC4)),
                            Triple("Kindle",      "📚", Color(0xFFFF8E53)),
                        )

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(suggestions) { (name, emoji, color) ->
                                Box(
                                    modifier = Modifier
                                        .width(110.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(Color(0xFF1A1A1A))
                                        .clickable { }
                                        .padding(12.dp)
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Box(
                                            modifier = Modifier
                                                .size(56.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(color.copy(alpha = 0.1f)),
                                            contentAlignment = Alignment.Center
                                        ) { Text(emoji, fontSize = 26.sp) }
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            name,
                                            color = Color.White,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Box(
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clip(CircleShape)
                                                .background(color.copy(alpha = 0.15f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                "+",
                                                color = color,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(32.dp))
                }
            }
        }
    }
}