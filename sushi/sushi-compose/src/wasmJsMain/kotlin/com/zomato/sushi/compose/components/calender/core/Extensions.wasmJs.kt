package com.zomato.sushi.compose.components.calender.core

import androidx.compose.ui.text.intl.Locale
import kotlinx.datetime.DayOfWeek

// No locale week data on this target yet: ISO-8601's first day (Android reads the locale's calendar).
actual fun firstDayOfWeekFromLocale(locale: Locale): DayOfWeek = DayOfWeek.MONDAY
