package com.example.myevent.generic.utils

import com.example.myevent.R

fun getDaysResource(days: Int): Int {
    return when {
        days % 10 == 1 && days % 100 != 11 -> R.string.day_one
        days % 10 in 2..4 && days % 100 !in 12..14 -> R.string.day_few
        else -> R.string.day_many
    }
}