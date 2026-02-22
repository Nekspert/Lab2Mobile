package com.example.lab2mobile.screen

import android.annotation.SuppressLint
import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.lab2mobile.R
import com.example.lab2mobile.data.getArtworkCollection
import kotlin.math.min

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun ArtSpaceScreen(modifier: Modifier = Modifier) {
    val artworks = remember { getArtworkCollection() }
    var index by rememberSaveable { mutableIntStateOf(0) }

    val paddingMedium = dimensionResource(id = R.dimen.padding_medium)
    val paddingSmall = dimensionResource(id = R.dimen.padding_small)
    val defaultImageW = dimensionResource(id = R.dimen.artwork_image_width)
    val defaultImageH = dimensionResource(id = R.dimen.artwork_image_height)

    val current = artworks.getOrNull(index) ?: artworks.first()
    val canPrev = index > 0
    val canNext = index < artworks.lastIndex

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val boxMaxWidth = maxWidth
        val boxMaxHeight = maxHeight

        val configuration = LocalConfiguration.current
        val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

        val isTablet = configuration.smallestScreenWidthDp >= 600

        if (isTablet || !isLandscape) {
            val candidateW: Dp = if (isTablet) boxMaxWidth * 0.6f else boxMaxWidth * 0.9f
            val imageWidthVal = min(candidateW.value, defaultImageW.value).dp
            val candidateH: Dp = if (isTablet) boxMaxHeight * 0.5f else boxMaxHeight * 0.4f
            val imageHeightVal = min(candidateH.value, defaultImageH.value).dp

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(if (isTablet) paddingMedium else paddingSmall)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ArtworkDisplay(
                        artwork = current,
                        modifier = Modifier,
                        imageWidthParam = imageWidthVal,
                        imageHeightParam = imageHeightVal
                    )

                    ArtworkDescriptor(
                        artwork = current,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = if (isTablet) paddingMedium else paddingSmall),
                        fontScale = if (isTablet) 1.15f else 1f,
                        centerText = true
                    )
                }

                Controller(
                    canPrev = canPrev,
                    canNext = canNext,
                    onPrev = { if (canPrev) index-- },
                    onNext = { if (canNext) index++ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = if (isTablet) paddingMedium else paddingSmall),
                    isTablet = isTablet,
                    centered = true,
                    buttonWidth = if (isTablet) 200.dp else 160.dp
                )
            }
        } else {
            val imageWidthCandidate = min(boxMaxWidth.value * 0.45f, defaultImageW.value).dp
            val imageHeightCandidate = min(boxMaxHeight.value * 0.75f, defaultImageH.value).dp

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingSmall)
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(bottom = paddingSmall),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .padding(end = paddingSmall),
                        contentAlignment = Alignment.Center
                    ) {
                        ArtworkDisplay(
                            artwork = current,
                            imageWidthParam = imageWidthCandidate,
                            imageHeightParam = imageHeightCandidate
                        )
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .verticalScroll(rememberScrollState())
                            .padding(start = paddingSmall),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.Start
                    ) {
                        ArtworkDescriptor(
                            artwork = current,
                            modifier = Modifier.fillMaxWidth(),
                            fontScale = 1f,
                            centerText = false
                        )
                    }
                }

                Controller(
                    canPrev = canPrev,
                    canNext = canNext,
                    onPrev = { if (canPrev) index-- },
                    onNext = { if (canNext) index++ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = paddingMedium, vertical = paddingSmall),
                    isTablet = false,
                    centered = true,
                    buttonWidth = 160.dp
                )
            }
        }
    }
}
