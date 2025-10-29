package com.example.wellness.data

import com.example.wellness.R
import com.example.wellness.model.Tip

object TipsRepository {
    val tips = listOf(
        Tip(
            dayTitleRes = R.string.day1_title,
            descriptionRes = R.string.day1_desc,
            imageRes = R.drawable.image1
        ),
        Tip(
            dayTitleRes = R.string.day2_title,
            descriptionRes = R.string.day2_desc,
            imageRes = R.drawable.image2
        ),
        Tip(
            dayTitleRes = R.string.day3_title,
            descriptionRes = R.string.day3_desc,
            imageRes = R.drawable.image3
        )
    )
}