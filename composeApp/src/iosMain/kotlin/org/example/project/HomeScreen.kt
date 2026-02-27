package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
actual fun HomeScreen() {

    data class Product(
        val name: String,
        val price: String,
        val originalPrice: String,
        val emoji: String,
        val tag: String,
        val rating: String,
        val tagColor: Color
    )

    val products = listOf(
        Product("iPhone 15 Pro",    "$999",   "$1,199", "📱", "Best Seller", "4.9 ⭐", Color(0xFFFF6B6B)),
        Product("Nike Air Max",     "$189",   "$249",   "👟", "Trending",    "4.7 ⭐", Color(0xFF6BCB77)),
        Product("MacBook Pro M3",   "$2,499", "$2,799", "💻", "New",         "4.9 ⭐", Color(0xFF7F5AF0)),
        Product("Apple Watch Ultra","$799",   "$999",   "⌚", "Hot Deal",    "4.8 ⭐", Color(0xFFFF8E53)),
        Product("Premium T-Shirt",  "$49",    "$79",    "👕", "Sale",        "4.5 ⭐", Color(0xFF4ECDC4)),
    )

    var cartCount   by remember { mutableStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    val addedItems  = remember { mutableStateListOf<String>() }

    val gradientBrush = Brush.linearGradient(listOf(Color(0xFF7F5AF0), Color(0xFFFF6B6B)))

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F0F))
    ) {

        Column(modifier = Modifier.fillMaxSize()) {

            // ── HEADER ──────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF1A1A1A), Color(0xFF0F0F0F))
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
                                "Hello, Alex 👋",
                                color = Color.White.copy(alpha = 0.5f),
                                fontSize = 13.sp
                            )
                            Text(
                                "ShopEasy",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        }

                        // Cart icon with badge
                        Box(contentAlignment = Alignment.TopEnd) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF1E1E1E)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🛒", fontSize = 20.sp)
                            }
                            if (cartCount > 0) {
                                Box(
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFFF6B6B)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        "$cartCount",
                                        color = Color.White,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    // Search bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFF1E1E1E))
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("🔍", fontSize = 16.sp)
                        Spacer(Modifier.width(10.dp))
                        BasicTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier.weight(1f),
                            textStyle = TextStyle(color = Color.White, fontSize = 14.sp),
                            cursorBrush = SolidColor(Color.White),
                            decorationBox = { innerTextField ->
                                if (searchQuery.isEmpty()) {
                                    Text(
                                        "Search products...",
                                        color = Color.White.copy(alpha = 0.3f),
                                        fontSize = 14.sp
                                    )
                                }
                                innerTextField()
                            },
                            singleLine = true
                        )
                    }
                }
            }

            // ── SCROLLABLE CONTENT ───────────────────────────────────
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp)
            ) {

                // Banner
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(gradientBrush)
                            .padding(24.dp)
                    ) {
                        Column(modifier = Modifier.align(Alignment.CenterStart)) {
                            Text(
                                "Summer Sale 🔥",
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Up to 40% off on all items",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 13.sp
                            )
                            Spacer(Modifier.height(10.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color.White.copy(alpha = 0.2f))
                                    .padding(horizontal = 14.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    "Shop Now →",
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Text(
                            "🛍️",
                            fontSize = 64.sp,
                            modifier = Modifier.align(Alignment.CenterEnd)
                        )
                    }
                    Spacer(Modifier.height(24.dp))
                }

                // Section title
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Top Picks",
                            fontSize = 20.sp,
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
                    Spacer(Modifier.height(16.dp))
                }

                // ── PRODUCT CARDS ─────────────────────────────────────
                items(
                    products.filter {
                        searchQuery.isEmpty() ||
                                it.name.contains(searchQuery, ignoreCase = true)
                    }
                ) { product ->

                    val isAdded = product.name in addedItems

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 14.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(Color(0xFF1A1A1A))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            // Emoji image box
                            Box(
                                modifier = Modifier
                                    .size(80.dp)
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(Color(0xFF252525)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(product.emoji, fontSize = 36.sp)
                            }

                            Spacer(Modifier.width(16.dp))

                            // Product info
                            Column(modifier = Modifier.weight(1f)) {

                                // Tag pill
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(product.tagColor.copy(alpha = 0.15f))
                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                ) {
                                    Text(
                                        product.tag,
                                        color = product.tagColor,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Spacer(Modifier.height(6.dp))

                                Text(
                                    product.name,
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(Modifier.height(4.dp))

                                Text(
                                    product.rating,
                                    color = Color.White.copy(alpha = 0.4f),
                                    fontSize = 12.sp
                                )

                                Spacer(Modifier.height(8.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        product.price,
                                        color = Color.White,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        product.originalPrice,
                                        color = Color.White.copy(alpha = 0.3f),
                                        fontSize = 13.sp,
                                        textDecoration = TextDecoration.LineThrough
                                    )
                                }
                            }

                            Spacer(Modifier.width(12.dp))

                            // ── ADD TO CART BUTTON (FIXED) ─────────────
                            val cartBrush: Brush = if (isAdded)
                                SolidColor(Color(0xFF2CB67D))
                            else
                                Brush.linearGradient(
                                    listOf(Color(0xFF7F5AF0), Color(0xFFFF6B6B))
                                )

                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(cartBrush)
                                    .clickable {
                                        if (isAdded) {
                                            addedItems.remove(product.name)
                                            cartCount--
                                        } else {
                                            addedItems.add(product.name)
                                            cartCount++
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (isAdded) "✓" else "+",
                                    color = Color.White,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                item { Spacer(Modifier.height(100.dp)) }
            }
        }

        // ── FLOATING CHECKOUT BAR ────────────────────────────────────
        if (cartCount > 0) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 24.dp, vertical = 24.dp)
                    .fillMaxWidth()
                    .height(62.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(gradientBrush)
                    .clickable { },
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.25f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "$cartCount",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Text(
                        "Proceed to Checkout",
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp
                    )
                    Text(
                        "→",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}