package com.example.lab7.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab7.R
import com.example.lab7.ui.theme.Lab7Theme
import com.example.lab7.ui.theme.ShopInk

@Composable
fun ShopScreen() {
    var page by rememberSaveable { mutableStateOf("catalog") }
    var productBack by rememberSaveable { mutableStateOf("catalog") }
    var quantity by rememberSaveable { mutableIntStateOf(1) }

    fun openProduct() {
        productBack = page
        page = "product"
    }

    BackHandler(enabled = page != "catalog") {
        page = if (page == "product") productBack else "catalog"
    }

    Box(
        modifier = Modifier.fillMaxSize().background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        BoxWithConstraints(Modifier.widthIn(max = 460.dp).fillMaxHeight().fillMaxWidth()) {
            val density = LocalDensity.current
            val scale = maxWidth.value / 375f
            CompositionLocalProvider(
                LocalDensity provides Density(density.density * scale, density.fontScale)
            ) {
                Box(
                    Modifier.fillMaxSize()
                        .clip(RoundedCornerShape(28.dp))
                        .background(Color.White)
                ) {
                    when (page) {
                        "catalog" -> CatalogScreen(quantity, ::openProduct) { page = "cart" }
                        "product" -> ProductScreen(
                            onCatalog = { page = "catalog" },
                            onCart = { page = "cart" },
                            onAdd = {
                                quantity++
                                page = "cart"
                            }
                        )
                        "cart" -> CartScreen(
                            quantity = quantity,
                            onQuantityChange = { quantity = it },
                            onProduct = ::openProduct,
                            onCatalog = { page = "catalog" }
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun Photo(
    resource: Int,
    modifier: Modifier,
    description: String? = null,
    scale: ContentScale = ContentScale.FillBounds
) {
    Image(painterResource(resource), description, modifier, contentScale = scale)
}

@Composable
internal fun ShopText(
    text: String,
    size: Int,
    color: Color,
    modifier: Modifier = Modifier,
    centered: Boolean = false
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = size.sp,
        lineHeight = (size + 1).sp,
        textAlign = if (centered) TextAlign.Center else TextAlign.Start
    )
}

@Composable
internal fun ShopHeader(
    logoColor: Color,
    onCatalog: () -> Unit,
    onOtherPage: () -> Unit,
    otherLabel: String
) {
    var menuOpen by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 24.dp, end = 12.dp, top = 7.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ShopText("THE\nSILL", 11, logoColor, Modifier.offset(y = 4.dp))
        Box {
            IconButton(onClick = { menuOpen = true }) {
                Icon(
                    painterResource(R.drawable.ic_menu),
                    contentDescription = "Menu",
                    tint = Color.White,
                    modifier = Modifier.size(21.dp)
                )
            }
            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                DropdownMenuItem(
                    text = { ShopText("Best sellers", 12, ShopInk) },
                    onClick = {
                        menuOpen = false
                        onCatalog()
                    }
                )
                DropdownMenuItem(
                    text = { ShopText(otherLabel, 12, ShopInk) },
                    onClick = {
                        menuOpen = false
                        onOtherPage()
                    }
                )
            }
        }
    }
}

@Preview(widthDp = 375, heightDp = 812)
@Composable
private fun ShopPreview() {
    Lab7Theme {
        ShopScreen()
    }
}
