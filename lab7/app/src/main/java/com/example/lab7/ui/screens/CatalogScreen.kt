package com.example.lab7.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.lab7.R
import com.example.lab7.ui.theme.ShopGold
import com.example.lab7.ui.theme.ShopInk
import com.example.lab7.ui.theme.ShopMuted

@Composable
internal fun CatalogScreen(quantity: Int, onProduct: () -> Unit, onCart: () -> Unit) {
    Box(Modifier.fillMaxSize()) {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 99.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(42.dp))
            ShopText("BEST SELLERS", 14, ShopMuted)
            Spacer(Modifier.height(30.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(19.dp)) {
                for (label in listOf("FEATURES", "VARIETY", "SIZE")) {
                    ShopText("$label ⌄", 10, Color(0xFFA8A8AB))
                }
            }
            Spacer(Modifier.height(28.dp))

            Row(
                Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Column(Modifier.weight(1f)) {
                    PlantCard(R.drawable.parlor, "Parlor\nPalm", 224, true, onProduct)
                    Spacer(Modifier.height(22.dp))
                    GiftCard(onProduct)
                }
                Column(Modifier.weight(1f)) {
                    PlantCard(R.drawable.snake, "Large Snake\nLaurentii", 160, false, onProduct)
                    Spacer(Modifier.height(22.dp))
                    PlantCard(R.drawable.pothos, "Marble Queen\nPothos", 131, true, onProduct)
                    Spacer(Modifier.height(23.dp))
                    PlantCard(R.drawable.echeveria, "Echeveria", 131, false, onProduct)
                }
            }
        }

        Row(
            modifier = Modifier.align(Alignment.BottomEnd).fillMaxWidth()
                .padding(start = 82.dp).height(74.dp)
                .clip(RoundedCornerShape(topStart = 40.dp))
                .background(ShopMuted)
                .clickable(role = Role.Button, onClick = onCart)
                .padding(start = 43.dp, end = 49.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(painterResource(R.drawable.ic_bag), null, Modifier.size(21.dp), tint = ShopGold)
            ShopText("CART", 11, Color.White)
            Box(Modifier.weight(1f).height(1.dp).background(Color(0xFF8A8178)))
            ShopText(quantity.toString(), 11, Color.White)
        }
    }
}

@Composable
private fun PlantCard(
    photo: Int,
    title: String,
    height: Int,
    initiallyFavorite: Boolean,
    onProduct: () -> Unit
) {
    var favorite by rememberSaveable { mutableStateOf(initiallyFavorite) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier.fillMaxWidth().height(height.dp).clip(RoundedCornerShape(31.dp))
        ) {
            Photo(
                photo,
                Modifier.fillMaxSize().clickable(role = Role.Button, onClick = onProduct),
                title.replace('\n', ' ')
            )
            IconButton(
                onClick = { favorite = !favorite },
                modifier = Modifier.align(Alignment.TopEnd).padding(end = 8.dp).size(48.dp)
            ) {
                Icon(
                    painterResource(R.drawable.ic_heart),
                    contentDescription = if (favorite) "Remove from favorites" else "Add to favorites",
                    modifier = Modifier.size(21.dp),
                    tint = if (favorite) ShopMuted else Color(0xFFB4ACA3)
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        ShopText(title, 12, ShopInk, centered = true)
    }
}

@Composable
private fun GiftCard(onProduct: () -> Unit) {
    Box(
        Modifier.fillMaxWidth().height(286.dp).clip(RoundedCornerShape(31.dp))
            .clickable(role = Role.Button, onClick = onProduct)
    ) {
        Photo(R.drawable.gifts, Modifier.fillMaxSize())
        ShopText("A Gift\nThey\nActually\nWant", 14, Color.White, Modifier.padding(22.dp, 32.dp))
        Box(
            Modifier.align(Alignment.BottomStart).padding(start = 22.dp, bottom = 31.dp)
                .size(62.dp).border(2.dp, Color.White, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(painterResource(R.drawable.ic_play), null, Modifier.size(18.dp), tint = Color.White)
        }
        ShopText(
            "SHOP GIFTS", 11, Color.White,
            Modifier.align(Alignment.BottomEnd).offset(x = 24.dp, y = (-80).dp).rotate(-90f)
        )
    }
}
