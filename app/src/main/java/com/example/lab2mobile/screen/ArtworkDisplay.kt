package com.example.lab2mobile.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.lab2mobile.R
import com.example.lab2mobile.data.Artwork


@Composable
fun ArtworkDisplay(
    artwork: Artwork,
    modifier: Modifier = Modifier,

    imageWidthParam: Dp? = null,
    imageHeightParam: Dp? = null
) {
    val defaultImageWidth = dimensionResource(id = R.dimen.artwork_image_width)
    val defaultImageHeight = dimensionResource(id = R.dimen.artwork_image_height)
    val imageWidth = imageWidthParam ?: defaultImageWidth
    val imageHeight = imageHeightParam ?: defaultImageHeight

    val padding = dimensionResource(id = R.dimen.padding_small)
    val corner = dimensionResource(R.dimen.padding_small)
    val borderColor = colorResource(id = R.color.purple_500)

    Box(
        modifier = modifier
            .padding(padding),
        contentAlignment = Alignment.CenterStart
    ) {
        Image(
            painter = painterResource(id = artwork.imageResId),
            contentDescription = stringResource(id = artwork.contentDescriptionResId),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .width(imageWidth)
                .height(imageHeight)
                .clip(RoundedCornerShape(corner))
                .border(BorderStroke(2.dp, borderColor), shape = RoundedCornerShape(corner))
        )
    }
}
