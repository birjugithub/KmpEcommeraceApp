package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ─────────────────────────────────────────────────────────────────────
//  DATA MODELS
// ─────────────────────────────────────────────────────────────────────
private data class SearchProduct(
    val name: String,
    val category: String,
    val price: String,
    val emoji: String,
    val rating: String,
    val accentColor: Color
)

private data class SearchCategory(val label: String, val emoji: String)

// ─────────────────────────────────────────────────────────────────────
//  SCREEN
// ─────────────────────────────────────────────────────────────────────
@Composable
actual fun SearchScreen() {

    val categories = listOf(
        SearchCategory("All",        "✨"),
        SearchCategory("Phones",     "📱"),
        SearchCategory("Laptops",    "💻"),
        SearchCategory("Shoes",      "👟"),
        SearchCategory("Watches",    "⌚"),
        SearchCategory("Clothing",   "👕"),
        SearchCategory("Headphones", "🎧"),
    )

    val allProducts = listOf(
        SearchProduct("iPhone 15 Pro",      "Phones",     "$999",   "📱", "4.9 ⭐", Color(0xFFFF6B6B)),
        SearchProduct("MacBook Pro M3",     "Laptops",    "$2,499", "💻", "4.9 ⭐", Color(0xFF7F5AF0)),
        SearchProduct("Nike Air Max",       "Shoes",      "$189",   "👟", "4.7 ⭐", Color(0xFF6BCB77)),
        SearchProduct("Apple Watch Ultra",  "Watches",    "$799",   "⌚", "4.8 ⭐", Color(0xFFFF8E53)),
        SearchProduct("AirPods Pro",        "Headphones", "$249",   "🎧", "4.8 ⭐", Color(0xFF4ECDC4)),
        SearchProduct("Samsung S24 Ultra",  "Phones",     "$849",   "📱", "4.7 ⭐", Color(0xFFFF6B6B)),
        SearchProduct("Dell XPS 15",        "Laptops",    "$1,799", "💻", "4.6 ⭐", Color(0xFF7F5AF0)),
        SearchProduct("Adidas Ultra Boost", "Shoes",      "$179",   "👟", "4.6 ⭐", Color(0xFF6BCB77)),
        SearchProduct("Premium Hoodie",     "Clothing",   "$89",    "👕", "4.5 ⭐", Color(0xFFE94560)),
        SearchProduct("Sony WH-1000XM5",   "Headphones", "$349",   "🎧", "4.9 ⭐", Color(0xFF4ECDC4)),
        SearchProduct("Fossil Gen 6",       "Watches",    "$299",   "⌚", "4.4 ⭐", Color(0xFFFF8E53)),
        SearchProduct("Levi's Jacket",      "Clothing",   "$129",   "🧥", "4.6 ⭐", Color(0xFFE94560)),
    )

    val recentSearches = listOf("iPhone", "Nike", "MacBook", "AirPods")

    var searchQuery      by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val gradientBrush = Brush.horizontalGradient(
        listOf(Color(0xFF7F5AF0), Color(0xFFFF6B6B))
    )

    val filtered = allProducts.filter { p ->
        val q = searchQuery.trim()
        val matchQuery    = q.isEmpty() || p.name.contains(q, true) || p.category.contains(q, true)
        val matchCategory = selectedCategory == "All" || p.category == selectedCategory
        matchQuery && matchCategory
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F0F))
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {

            // ── HEADER + SEARCH BAR ───────────────────────────────────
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
                        .padding(top = 52.dp, bottom = 24.dp)
                ) {
                    Column {
                        // Title
                        Text(
                            "Discover",
                            fontSize = 34.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            "Find what you love 🛍️",
                            color = Color.White.copy(alpha = 0.35f),
                            fontSize = 14.sp
                        )

                        Spacer(Modifier.height(20.dp))

                        // Search bar
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .background(Color(0xFF1E1E1E))
                                .padding(horizontal = 18.dp, vertical = 15.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("🔍", fontSize = 18.sp)
                            Spacer(Modifier.width(12.dp))
                            Box(modifier = Modifier.weight(1f)) {
                                if (searchQuery.isEmpty()) {
                                    Text(
                                        "Search products, brands...",
                                        color = Color.White.copy(alpha = 0.22f),
                                        fontSize = 15.sp
                                    )
                                }
                                BasicTextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    textStyle = TextStyle(
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    cursorBrush = SolidColor(Color(0xFF7F5AF0)),
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            if (searchQuery.isNotEmpty()) {
                                Spacer(Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(Color.White.copy(alpha = 0.08f))
                                        .clickable { searchQuery = "" },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        "✕",
                                        color = Color.White.copy(alpha = 0.5f),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // ── RECENT SEARCHES ───────────────────────────────────────
            if (searchQuery.isEmpty()) {
                item {
                    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                        Text(
                            "Recent",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.6f)
                        )
                        Spacer(Modifier.height(10.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(recentSearches) { recent ->
                                Row(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(22.dp))
                                        .background(Color(0xFF1E1E1E))
                                        .clickable { searchQuery = recent }
                                        .padding(horizontal = 14.dp, vertical = 9.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("🕐", fontSize = 12.sp)
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        recent,
                                        color = Color.White.copy(alpha = 0.65f),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.height(24.dp))
                    }
                }
            }

            // ── CATEGORY CHIPS ────────────────────────────────────────
            item {
                Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                    if (searchQuery.isEmpty()) {
                        Text(
                            "Categories",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.6f)
                        )
                        Spacer(Modifier.height(10.dp))
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(categories) { cat ->
                            val isSelected = cat.label == selectedCategory
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        if (isSelected) gradientBrush
                                        else SolidColor(Color(0xFF1E1E1E))
                                    )
                                    .clickable { selectedCategory = cat.label }
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(cat.emoji, fontSize = 14.sp)
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    cat.label,
                                    color = if (isSelected) Color.White
                                    else Color.White.copy(alpha = 0.45f),
                                    fontSize = 13.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold
                                    else FontWeight.Normal
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                }
            }

            // ── RESULTS HEADER ────────────────────────────────────────
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        if (searchQuery.isEmpty()) "All Products"
                        else "${filtered.size} Result${if (filtered.size != 1) "s" else ""}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFF1E1E1E))
                            .padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("⚙️", fontSize = 13.sp)
                        Spacer(Modifier.width(5.dp))
                        Text(
                            "Filter",
                            fontSize = 12.sp,
                            color = Color(0xFF7F5AF0),
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Spacer(Modifier.height(14.dp))
            }

            // ── EMPTY STATE ───────────────────────────────────────────
            if (filtered.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 64.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF1E1E1E)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🔍", fontSize = 44.sp)
                            }
                            Spacer(Modifier.height(18.dp))
                            Text(
                                "No results found",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                "Try a different keyword or category",
                                color = Color.White.copy(alpha = 0.35f),
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            // ── PRODUCT GRID (2 columns) ──────────────────────────────
            items(filtered.chunked(2)) { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    row.forEach { product ->
                        // ── PRODUCT CARD ─────────────────────────────
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color(0xFF1A1A1A))
                                .clickable { }
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {

                                // Image area
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(120.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(product.accentColor.copy(alpha = 0.1f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(product.emoji, fontSize = 50.sp)

                                    // Wishlist
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(8.dp)
                                            .size(30.dp)
                                            .clip(CircleShape)
                                            .background(Color(0xFF252525)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            "♡",
                                            fontSize = 14.sp,
                                            color = Color.White.copy(alpha = 0.4f)
                                        )
                                    }
                                }

                                Spacer(Modifier.height(10.dp))

                                // Category tag
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(product.accentColor.copy(alpha = 0.12f))
                                        .padding(horizontal = 7.dp, vertical = 3.dp)
                                ) {
                                    Text(
                                        product.category,
                                        color = product.accentColor,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }

                                Spacer(Modifier.height(6.dp))

                                Text(
                                    product.name,
                                    color = Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )

                                Spacer(Modifier.height(3.dp))

                                Text(
                                    product.rating,
                                    color = Color.White.copy(alpha = 0.35f),
                                    fontSize = 11.sp
                                )

                                Spacer(Modifier.height(10.dp))

                                // Price + Add button
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        product.price,
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(gradientBrush),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            "+",
                                            color = Color.White,
                                            fontSize = 22.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                        // ── END PRODUCT CARD ─────────────────────────
                    }

                    // Fill gap if odd number of products
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}