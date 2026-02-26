package com.example.lab2mobile.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.lab2mobile.R

data class Artwork(
    @DrawableRes val imageResId: Int,
    @StringRes val titleResId: Int,
    @StringRes val artistResId: Int,
    @StringRes val yearResId: Int,
    @StringRes val descriptionResId: Int,
    @StringRes val contentDescriptionResId: Int
)

fun getArtworkCollection(): List<Artwork> {
    return listOf(
        Artwork(
            imageResId = R.drawable.art1,
            titleResId = R.string.artwork_1_title,
            artistResId = R.string.artwork_1_artist,
            yearResId = R.string.artwork_1_year,
            descriptionResId = R.string.artwork_1_description,
            contentDescriptionResId = R.string.artwork_1_cd
        ),
        Artwork(
            imageResId = R.drawable.art2,
            titleResId = R.string.artwork_2_title,
            artistResId = R.string.artwork_2_artist,
            yearResId = R.string.artwork_2_year,
            descriptionResId = R.string.artwork_2_description,
            contentDescriptionResId = R.string.artwork_2_cd
        ),
        Artwork(
            imageResId = R.drawable.art3,
            titleResId = R.string.artwork_3_title,
            artistResId = R.string.artwork_3_artist,
            yearResId = R.string.artwork_3_year,
            descriptionResId = R.string.artwork_3_description,
            contentDescriptionResId = R.string.artwork_3_cd
        ),
        Artwork(
            imageResId = R.drawable.art4,
            titleResId = R.string.artwork_4_title,
            artistResId = R.string.artwork_4_artist,
            yearResId = R.string.artwork_4_year,
            descriptionResId = R.string.artwork_4_description,
            contentDescriptionResId = R.string.artwork_4_cd
        ),
        Artwork(
            imageResId = R.drawable.art5,
            titleResId = R.string.artwork_5_title,
            artistResId = R.string.artwork_5_artist,
            yearResId = R.string.artwork_5_year,
            descriptionResId = R.string.artwork_5_description,
            contentDescriptionResId = R.string.artwork_5_cd
        ),
        Artwork(
            imageResId = R.drawable.art6,
            titleResId = R.string.artwork_6_title,
            artistResId = R.string.artwork_6_artist,
            yearResId = R.string.artwork_6_year,
            descriptionResId = R.string.artwork_6_description,
            contentDescriptionResId = R.string.artwork_6_cd
        ),
        Artwork(
            imageResId = R.drawable.art7,
            titleResId = R.string.artwork_7_title,
            artistResId = R.string.artwork_7_artist,
            yearResId = R.string.artwork_7_year,
            descriptionResId = R.string.artwork_7_description,
            contentDescriptionResId = R.string.artwork_7_cd
        )
    )
}