package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
actual fun OtpScreen(onVerifyClick: () -> Unit) {

    // 4 boxes → index range 0..3
    var otpValues by remember { mutableStateOf(List(4) { "" }) }
    val focusRequesters = remember { List(4) { FocusRequester() } }

    val accentColor  = Color(0xFFE94560)
    val isComplete   = otpValues.all { it.isNotEmpty() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF1A1A2E),
                        Color(0xFF16213E),
                        Color(0xFF0F3460)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ── Icon ─────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text("🔐", fontSize = 36.sp)
            }

            Spacer(Modifier.height(24.dp))

            // ── Title ─────────────────────────────────────────────────
            Text(
                "Verification Code",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(Modifier.height(8.dp))

            Text(
                "We sent a 4-digit code to",
                color = Color.White.copy(alpha = 0.5f),
                fontSize = 14.sp
            )
            Text(
                "your@email.com",
                color = accentColor,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(44.dp))

            // ── OTP Boxes ─────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(
                    space = 12.dp,
                    alignment = Alignment.CenterHorizontally
                )
            ) {
                otpValues.forEachIndexed { index, value ->
                    OutlinedTextField(
                        value = value,
                        onValueChange = { newVal ->
                            // Accept only single digit
                            if (newVal.length <= 1 && newVal.all { it.isDigit() }) {
                                val updated = otpValues.toMutableList()
                                updated[index] = newVal
                                otpValues = updated
                                // Auto-advance — fixed: max index is 3 (not 5)
                                if (newVal.isNotEmpty() && index < 3) {
                                    focusRequesters[index + 1].requestFocus()
                                }
                            }
                        },
                        modifier = Modifier
                            .size(64.dp)                        // bigger tap area
                            .focusRequester(focusRequesters[index]),
                        shape = RoundedCornerShape(14.dp),
                        textStyle = LocalTextStyle.current.copy(
                            textAlign = TextAlign.Center,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            // border
                            focusedBorderColor   = accentColor,
                            unfocusedBorderColor = if (value.isNotEmpty())
                                accentColor.copy(alpha = 0.6f)
                            else
                                Color.White.copy(alpha = 0.2f),
                            // container fill
                            focusedContainerColor   = accentColor.copy(alpha = 0.12f),
                            unfocusedContainerColor = Color.White.copy(alpha = 0.05f),
                            // cursor
                            cursorColor = accentColor
                        ),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.NumberPassword
                        ),
                        singleLine = true
                    )
                }
            }

            Spacer(Modifier.height(48.dp))

            // ── Verify Button ─────────────────────────────────────────
            // FIX: button always rendered; gradient shown when enabled,
            //      dimmed overlay when disabled — never invisible.
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        if (isComplete)
                            Brush.horizontalGradient(
                                listOf(Color(0xFFE94560), Color(0xFFFF6B6B))
                            )
                        else
                            Brush.horizontalGradient(
                                listOf(
                                    Color(0xFFE94560).copy(alpha = 0.35f),
                                    Color(0xFFFF6B6B).copy(alpha = 0.35f)
                                )
                            )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = onVerifyClick,
                    enabled = isComplete,
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor      = Color.Transparent,
                        disabledContainerColor = Color.Transparent,
                        contentColor        = Color.White,
                        disabledContentColor   = Color.White.copy(alpha = 0.5f)
                    ),
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp, 0.dp)
                ) {
                    Text(
                        text       = if (isComplete) "Verify Code ✓" else "Enter All Digits",
                        fontWeight = FontWeight.Bold,
                        fontSize   = 16.sp
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // ── Resend Row ────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Didn't receive code? ",
                    color = Color.White.copy(alpha = 0.5f),
                    fontSize = 14.sp
                )
                Text(
                    "Resend",
                    color = accentColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}