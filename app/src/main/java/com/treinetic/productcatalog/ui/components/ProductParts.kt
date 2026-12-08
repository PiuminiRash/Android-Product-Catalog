package com.treinetic.productcatalog.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.treinetic.productcatalog.R
import java.util.Locale

/** Product photo. The placeholder icon stays visible while loading or if the image fails. */
@Composable
fun ProductImage(url: String, iconSize: Dp, modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        ProductImagePlaceholder(iconSize = iconSize, modifier = Modifier.matchParentSize())
        AsyncImage(
            model = url,
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Fit,
        )
    }
}

/** Price on the left, rating on the right. The rating moves to a new line if both do not fit. */
@Composable
fun PriceAndRating(
    price: Double,
    rating: Double,
    priceStyle: TextStyle,
    modifier: Modifier = Modifier,
    priceColor: Color = MaterialTheme.colorScheme.primary,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = formatPrice(price),
            modifier = Modifier.align(Alignment.CenterVertically),
            style = priceStyle,
            color = priceColor,
        )
        ProductRating(rating, modifier = Modifier.align(Alignment.CenterVertically))
    }
}

@Composable
private fun ProductImagePlaceholder(iconSize: Dp, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_shopping_bag),
            contentDescription = null,
            modifier = Modifier.size(iconSize),
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

@Composable
fun ProductRating(rating: Double, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_star),
            contentDescription = stringResource(R.string.rating),
            modifier = Modifier.size(16.dp),
            tint = MaterialTheme.colorScheme.tertiary,
        )
        Text(
            text = String.format(Locale.US, "%.1f", rating),
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

private fun formatPrice(price: Double): String = String.format(Locale.US, "$%.2f", price)
