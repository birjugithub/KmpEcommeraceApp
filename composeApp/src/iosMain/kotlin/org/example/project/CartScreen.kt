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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ─────────────────────────────────────────────────────────────────────
//  ✅ KMP-SAFE FORMATTERS — replaces String.format() (JVM-only)
// ─────────────────────────────────────────────────────────────────────
private fun Double.formatPrice(): String {
    val rounded = (this * 100).toLong()
    val dollars = rounded / 100
    val cents   = rounded % 100
    return "\$$dollars.${cents.toString().padStart(2, '0')}"
}

private fun Double.formatWhole(): String = "\$${this.toLong()}"

// ─────────────────────────────────────────────────────────────────────
//  DATA MODEL
// ─────────────────────────────────────────────────────────────────────
private data class CartItem(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val originalPrice: Double,
    val emoji: String,
    val accentColor: Color,
    val quantity: Int = 1
)

// ─────────────────────────────────────────────────────────────────────
//  SCREEN
// ─────────────────────────────────────────────────────────────────────
@Composable
actual fun CartScreen() {

    var cartItems by remember {
        mutableStateOf(
            listOf(
                CartItem(1, "iPhone 15 Pro",     "Phones",     999.0,  1199.0, "📱", Color(0xFFFF6B6B)),
                CartItem(2, "Nike Air Max",       "Shoes",      189.0,   249.0, "👟", Color(0xFF6BCB77)),
                CartItem(3, "AirPods Pro",        "Headphones", 249.0,   329.0, "🎧", Color(0xFF4ECDC4)),
                CartItem(4, "Apple Watch Ultra",  "Watches",    799.0,   999.0, "⌚", Color(0xFFFF8E53)),
                CartItem(5, "Premium Hoodie",     "Clothing",    89.0,   129.0, "👕", Color(0xFFE94560)),
            )
        )
    }

    var promoCode    by remember { mutableStateOf("") }
    var promoApplied by remember { mutableStateOf(false) }

    val gradientBrush = Brush.horizontalGradient(
        listOf(Color(0xFF7F5AF0), Color(0xFFFF6B6B))
    )

    // ── Calculations ─────────────────────────────────────────────────
    val subtotal              = cartItems.sumOf { it.price * it.quantity }
    val discount              = if (promoApplied) subtotal * 0.10 else 0.0
    val delivery              = if (subtotal > 500) 0.0 else 9.99
    val total                 = subtotal - discount + delivery
    val savings               = cartItems.sumOf { (it.originalPrice - it.price) * it.quantity }
    val freeDeliveryThreshold = 500.0
    val remaining             = (freeDeliveryThreshold - subtotal).coerceAtLeast(0.0)
    val progress              = (subtotal / freeDeliveryThreshold).coerceIn(0.0, 1.0)

    fun increment(id: Int) {
        cartItems = cartItems.map {
            if (it.id == id) it.copy(quantity = it.quantity + 1) else it
        }
    }

    fun decrement(id: Int) {
        cartItems = cartItems.mapNotNull {
            when {
                it.id != id     -> it
                it.quantity > 1 -> it.copy(quantity = it.quantity - 1)
                else            -> null
            }
        }
    }

    fun remove(id: Int) {
        cartItems = cartItems.filter { it.id != id }
    }

    // ── ROOT ─────────────────────────────────────────────────────────
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F0F))
    ) {

        if (cartItems.isEmpty()) {

            // ── EMPTY STATE ──────────────────────────────────────────
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF1E1E1E)),
                        contentAlignment = Alignment.Center
                    ) { Text("🛒", fontSize = 52.sp) }

                    Spacer(Modifier.height(24.dp))
                    Text(
                        "Your cart is empty",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Looks like you haven't added\nanything yet.",
                        color = Color.White.copy(alpha = 0.35f),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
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
                            "Start Shopping →",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
            }

        } else {

            Column(modifier = Modifier.fillMaxSize()) {

                // ── HEADER ───────────────────────────────────────────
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
                                    "My Cart",
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                                Text(
                                    "${cartItems.size} item${if (cartItems.size != 1) "s" else ""}",
                                    color = Color.White.copy(alpha = 0.35f),
                                    fontSize = 14.sp
                                )
                            }

                            // ✅ FIXED: was "${"$"}${"%.0f $savings"}" — wrong syntax + format()
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFF2CB67D).copy(alpha = 0.15f))
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    "Save ${savings.formatWhole()}",
                                    color = Color(0xFF2CB67D),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        // Free delivery progress bar
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                // ✅ FIXED: was "%.0f".format(...) — JVM only
                                if (subtotal >= freeDeliveryThreshold) "🎉 Free delivery unlocked!"
                                else "Add ${remaining.formatWhole()} for free delivery",
                                color = Color.White.copy(alpha = 0.5f),
                                fontSize = 12.sp
                            )
                            Text(
                                "${(progress * 100).toInt()}%",
                                color = Color(0xFF7F5AF0),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(Color(0xFF1E1E1E))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(progress.toFloat())
                                    .fillMaxHeight()
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(gradientBrush)
                            )
                        }
                    }
                }

                // ── SCROLLABLE BODY ───────────────────────────────────
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // ── CART ITEMS ────────────────────────────────────
                    items(cartItems, key = { it.id }) { item ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color(0xFF1A1A1A))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Emoji image
                                Box(
                                    modifier = Modifier
                                        .size(76.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(item.accentColor.copy(alpha = 0.1f)),
                                    contentAlignment = Alignment.Center
                                ) { Text(item.emoji, fontSize = 34.sp) }

                                Spacer(Modifier.width(14.dp))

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
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    Spacer(Modifier.height(4.dp))

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        // ✅ FIXED: was "%.0f".format(item.price) — JVM only
                                        Text(
                                            item.price.formatPrice(),
                                            color = Color.White,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        Spacer(Modifier.width(8.dp))
                                        // ✅ FIXED: was "%.0f".format(item.originalPrice)
                                        Text(
                                            item.originalPrice.formatPrice(),
                                            color = Color.White.copy(alpha = 0.3f),
                                            fontSize = 12.sp,
                                            textDecoration = TextDecoration.LineThrough
                                        )
                                    }
                                }

                                Spacer(Modifier.width(10.dp))

                                // Right side — qty + remove
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    // Remove button
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(Color(0xFFFF6B6B).copy(alpha = 0.12f))
                                            .clickable { remove(item.id) },
                                        contentAlignment = Alignment.Center
                                    ) { Text("🗑", fontSize = 13.sp) }

                                    // Quantity stepper
                                    Row(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(Color(0xFF252525)),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(32.dp)
                                                .clickable { decrement(item.id) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                "−",
                                                color = Color.White.copy(alpha = 0.7f),
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Text(
                                            "${item.quantity}",
                                            color = Color.White,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.padding(horizontal = 4.dp)
                                        )
                                        Box(
                                            modifier = Modifier
                                                .size(32.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(gradientBrush)
                                                .clickable { increment(item.id) },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                "+",
                                                color = Color.White,
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // ── PROMO CODE ────────────────────────────────────
                    item {
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Promo Code",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(Color(0xFF1E1E1E))
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("🎟️", fontSize = 16.sp)
                                Spacer(Modifier.width(10.dp))
                                Box(modifier = Modifier.weight(1f)) {
                                    if (promoCode.isEmpty()) {
                                        Text(
                                            "Enter promo code",
                                            color = Color.White.copy(alpha = 0.22f),
                                            fontSize = 14.sp
                                        )
                                    }
                                    BasicTextField(
                                        value = promoCode,
                                        onValueChange = {
                                            promoCode = it
                                            promoApplied = false
                                        },
                                        textStyle = TextStyle(
                                            color = Color.White,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium
                                        ),
                                        cursorBrush = SolidColor(Color(0xFF7F5AF0)),
                                        singleLine = true,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .height(50.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        if (promoApplied)
                                            Brush.horizontalGradient(
                                                listOf(Color(0xFF2CB67D), Color(0xFF2CB67D))
                                            )
                                        else gradientBrush
                                    )
                                    .clickable {
                                        if (promoCode.isNotEmpty()) promoApplied = true
                                    }
                                    .padding(horizontal = 20.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    if (promoApplied) "✓ Applied" else "Apply",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            }
                        }
                        if (promoApplied) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "🎉 10% discount applied!",
                                color = Color(0xFF2CB67D),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    // ── ORDER SUMMARY ─────────────────────────────────
                    item {
                        Spacer(Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color(0xFF1A1A1A))
                                .padding(20.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

                                Text(
                                    "Order Summary",
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                CartDivider()

                                // ✅ FIXED: was ".formate()" typo + ".format()" JVM-only
                                SummaryRow(
                                    label      = "Subtotal",
                                    value      = subtotal.formatPrice(),
                                    valueColor = Color.White.copy(alpha = 0.6f)
                                )
                                if (promoApplied) {
                                    // ✅ FIXED: was "%.2f".format(discount)
                                    SummaryRow(
                                        label      = "Promo (10%)",
                                        value      = "-${discount.formatPrice()}",
                                        valueColor = Color(0xFF2CB67D)
                                    )
                                }
                                // ✅ FIXED: was "%.2f".format(delivery)
                                SummaryRow(
                                    label      = "Delivery",
                                    value      = if (delivery == 0.0) "FREE 🎉"
                                    else delivery.formatPrice(),
                                    valueColor = if (delivery == 0.0) Color(0xFF2CB67D)
                                    else Color.White.copy(alpha = 0.6f)
                                )
                                // ✅ FIXED: was "%.2f".format(savings + discount)
                                SummaryRow(
                                    label      = "You Save",
                                    value      = (savings + discount).formatPrice(),
                                    valueColor = Color(0xFFFF8E53)
                                )

                                CartDivider()

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        "Total",
                                        color = Color.White,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    // ✅ FIXED: was "%.2f".format(total)
                                    Text(
                                        total.formatPrice(),
                                        color = Color.White,
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }
                        }
                    }

                    item { Spacer(Modifier.height(100.dp)) }
                }
            }

            // ── FLOATING CHECKOUT BUTTON ──────────────────────────────
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 20.dp, vertical = 20.dp)
                    .fillMaxWidth()
                    .height(64.dp)
                    .clip(RoundedCornerShape(22.dp))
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
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color.White.copy(alpha = 0.2f))
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        // ✅ FIXED: was "%.2f".format(total)
                        Text(
                            total.formatPrice(),
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp
                        )
                    }
                    Text(
                        "Proceed to Checkout",
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp
                    )
                    Text("→", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────
//  HELPERS
// ─────────────────────────────────────────────────────────────────────
@Composable
private fun SummaryRow(label: String, value: String, valueColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = Color.White.copy(alpha = 0.45f), fontSize = 14.sp)
        Text(value, color = valueColor, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun CartDivider() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(Color.White.copy(alpha = 0.06f))
    )
}