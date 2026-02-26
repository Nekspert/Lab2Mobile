package com.example.lab2mobile.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2mobile.R
import com.example.lab2mobile.data.Artwork

@Composable
fun ArtworkDescriptor(
    artwork: Artwork,
    modifier: Modifier = Modifier,
    fontScale: Float = 1f,
    centerText: Boolean = false
) {
    val titleSize =
        (dimensionResource(id = R.dimen.artwork_title_text_size).value * fontScale).sp
    val authorSize =
        (dimensionResource(id = R.dimen.artwork_author_text_size).value * fontScale).sp
    val yearSize = (dimensionResource(id = R.dimen.artwork_year_text_size).value * fontScale).sp
    val smallPadding = dimensionResource(id = R.dimen.padding_small)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = smallPadding, end = smallPadding),
        horizontalAlignment = if (centerText) Alignment.CenterHorizontally else Alignment.Start
    ) {
        Text(
            text = stringResource(id = artwork.titleResId),
            fontSize = titleSize,
            color = colorResource(id = R.color.purple_700),
            style = MaterialTheme.typography.titleLarge,
            textAlign = if (centerText) TextAlign.Center else TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(id = artwork.artistResId),
            fontSize = authorSize,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = if (centerText) TextAlign.Center else TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = stringResource(id = artwork.yearResId),
            fontSize = yearSize,
            style = MaterialTheme.typography.bodySmall,
            textAlign = if (centerText) TextAlign.Center else TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_small)))
        runCatching {
            Text(
                text = stringResource(id = artwork.descriptionResId),
                style = MaterialTheme.typography.bodySmall,
                textAlign = if (centerText) TextAlign.Center else TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
