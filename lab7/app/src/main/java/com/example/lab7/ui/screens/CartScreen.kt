package com.example.lab7.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.lab7.R
import com.example.lab7.ui.theme.ShopGold
import com.example.lab7.ui.theme.ShopMuted

@Composable
internal fun CartScreen(
    quantity: Int,
    onQuantityChange: (Int) -> Unit,
    onProduct: () -> Unit,
    onCatalog: () -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Box(Modifier.fillMaxWidth().weight(1f)) {
            Photo(R.drawable.haworthia, Modifier.fillMaxSize(), "Haworthia Zebra in a ceramic planter")
            ShopHeader(ShopMuted, onCatalog, onProduct, "Faux Calathea")
            Column(
                Modifier.align(Alignment.TopCenter).padding(top = 88.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ShopText("Best Haworthia\nZebra", 14, Color.White, centered = true)
                Spacer(Modifier.height(18.dp))
                ShopText(
                    "ARRIVES POTTED IN OUR\nCERAMIC PLANTER",
                    10, Color(0xFFB2A699), centered = true
                )
            }
            Box(
                Modifier.align(Alignment.TopStart).padding(top = 188.dp)
                    .size(80.dp, 33.dp)
                    .clip(RoundedCornerShape(topEnd = 11.dp, bottomEnd = 11.dp))
                    .background(Color(0xFFA0AE63)),
                contentAlignment = Alignment.Center
            ) {
                ShopText("− 10%", 12, Color.White)
            }
            Row(
                Modifier.align(Alignment.BottomCenter).padding(bottom = 29.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (i in 0..3) {
                    val active = i == 2
                    Box(
                        Modifier.size(if (active) 8.dp else 5.dp).background(
                            if (active) ShopMuted else Color(0xFFD8CBBE), CircleShape
                        )
                    )
                }
            }
        }
        Box(
            Modifier.fillMaxWidth().height(307.dp)
                .background(Color(0xFFE7DED7))
                .clip(RoundedCornerShape(topStart = 39.dp, topEnd = 39.dp))
                .background(Color(0xFF59534F))
        ) {
            Box(Modifier.fillMaxWidth().height(232.dp).clip(RoundedCornerShape(34.dp))) {
                Photo(R.drawable.leaf, Modifier.fillMaxSize())
                if (quantity > 0) {
                    Column(
                        Modifier.fillMaxWidth().padding(top = 29.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            Modifier.height(48.dp).clickable(role = Role.Button, onClick = onProduct)
                                .padding(horizontal = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            ShopText(FeaturedPlant, 14, Color.White, centered = true)
                        }
                        Spacer(Modifier.height(15.dp))
                        ShopText("LARGE / PROSPECT / PALE GREY", 12, Color(0xFFA39C96))
                        Spacer(Modifier.height(37.dp))
                        Row(Modifier.offset(x = (-5).dp), verticalAlignment = Alignment.CenterVertically) {
                            Row(
                                Modifier.size(139.dp, 54.dp)
                                    .clip(CircleShape).background(Color(0xFF66605A))
                                    .border(1.dp, Color(0xFF918880), CircleShape),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                QuantityButton("−") { onQuantityChange(quantity - 1) }
                                ShopText(quantity.toString(), 12, Color.White)
                                QuantityButton("+") { onQuantityChange(quantity + 1) }
                            }
                            Box(
                                Modifier.height(48.dp)
                                    .clickable(role = Role.Button) { onQuantityChange(0) }
                                    .padding(start = 22.dp, end = 5.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                ShopText("Remove", 12, ShopGold)
                            }
                        }
                    }
                } else {
                    ShopText(
                        "Your cart is empty", 14, Color.White,
                        Modifier.align(Alignment.Center)
                    )
                }
            }
            Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(75.dp)) {
                ShopText(
                    "SUBTOTAL", 12, Color(0xFFA39C96),
                    Modifier.align(Alignment.CenterStart).padding(start = 70.dp)
                )
                ShopText(
                    "$" + quantity * 250, 16, Color.White,
                    Modifier.align(Alignment.CenterStart).padding(start = 172.dp)
                )
                IconButton(
                    onClick = onCatalog,
                    modifier = Modifier.align(Alignment.CenterEnd).padding(end = 54.dp)
                ) {
                    Icon(
                        painterResource(R.drawable.ic_arrow), "Back to catalog",
                        Modifier.size(18.dp), tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun QuantityButton(label: String, onClick: () -> Unit) {
    Box(
        Modifier.size(42.dp, 48.dp).clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        ShopText(label, 15, ShopGold)
    }
}
