package com.example.lifeticks.ui.common

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateUtils {
	private val formatter: DateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE
    private val displayFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd-MMMM-yyyy", Locale.getDefault())

	fun today(): LocalDate = LocalDate.now()
	fun toKey(date: LocalDate): String = date.format(formatter)
    fun formatDisplay(date: LocalDate): String = date.format(displayFormatter)

	fun startOfWeek(date: LocalDate): LocalDate = date.minusDays(((date.dayOfWeek.value + 6) % 7).toLong())
	fun endOfWeek(date: LocalDate): LocalDate = startOfWeek(date).plusDays(6)

	fun startOfMonth(date: LocalDate): LocalDate = date.withDayOfMonth(1)
	fun endOfMonth(date: LocalDate): LocalDate = date.withDayOfMonth(date.lengthOfMonth())

	fun startOfYear(date: LocalDate): LocalDate = date.withDayOfYear(1)
	fun endOfYear(date: LocalDate): LocalDate = date.withDayOfYear(date.lengthOfYear())
}

