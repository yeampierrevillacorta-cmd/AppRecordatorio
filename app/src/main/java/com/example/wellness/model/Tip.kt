package com.example.wellness.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes


data class Tip(
    @StringRes val dayTitleRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val imageRes: Int
)