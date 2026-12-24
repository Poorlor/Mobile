package com.example.lab7.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.lab7.R
import com.example.lab7.ui.theme.ShopGold

internal const val FeaturedPlant = "Faux Calathea\nOrbifolia"

@Composable
internal fun ProductScreen(onCatalog: () -> Unit, onCart: () -> Unit, onAdd: () -> Unit) {
    Box(Modifier.fillMaxSize()) {
        Photo(R.drawable.calathea, Modifier.fillMaxSize(), "Faux Calathea Orbifolia")
        ShopHeader(Color.White, onCatalog, onCart, "Cart")
        ShopText(
            FeaturedPlant, 14, Color.White,
            Modifier.align(Alignment.TopCenter).padding(top = 87.dp),
            centered = true
        )
        ShopText(
            "PLANTER STYLE", 11, Color.White,
            Modifier.align(Alignment.BottomStart).offset(x = (-29).dp, y = (-218).dp)
                .rotate(-90f)
        )
        Box(
            Modifier.align(Alignment.BottomCenter).padding(bottom = 13.dp)
                .height(48.dp).clickable(role = Role.Button, onClick = onAdd)
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            ShopText("$250 — ADD TO CART", 11, ShopGold)
        }
    }
}
