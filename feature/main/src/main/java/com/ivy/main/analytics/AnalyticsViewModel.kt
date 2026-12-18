package com.ivy.main.analytics

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ivy.data.model.Expense
import com.ivy.data.model.Income
import com.ivy.data.repository.CategoryRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.wallet.domain.deprecated.logic.currency.ExchangeRatesLogic
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale
import javax.inject.Inject

enum class AnalyticsRange(val label: String, val days: Int) {
    WEEK("7 days", 7),
    MONTH("30 days", 30),
    QUARTER("90 days", 90),
    YEAR("12 months", 365),
}

data class CategorySpend(
    val name: String,
    val color: Color,
    val amount: Double,
    val share: Float,
)

data class ChartBar(
    val label: String,
    val amount: Double,
)

data class AnalyticsState(
    val loading: Boolean = true,
    val range: AnalyticsRange = AnalyticsRange.MONTH,
    val currency: String = "",
    val spent: Double = 0.0,
    val income: Double = 0.0,
    val averagePerDay: Double = 0.0,
    val expenseCount: Int = 0,
    val categories: List<CategorySpend> = emptyList(),
    val bars: List<ChartBar> = emptyList(),
    val biggestTitle: String? = null,
    val biggestAmount: Double = 0.0,
)

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val transactionRepository: TransactionRepository,
    private val categoryRepository: CategoryRepository,
    private val currencyRepository: CurrencyRepository,
    private val exchangeRatesLogic: ExchangeRatesLogic,
) : ViewModel() {

    var state by mutableStateOf(AnalyticsState())
        private set

    fun load(range: AnalyticsRange = state.range) {
        state = state.copy(range = range, loading = true)
        viewModelScope.launch {
            val result = withContext(Dispatchers.Default) { compute(range) }
            state = result
        }
    }

    @Suppress("LongMethod", "CyclomaticComplexMethod")
    private suspend fun compute(range: AnalyticsRange): AnalyticsState {
        val base = currencyRepository.getBaseCurrency().code
        val zone = ZoneId.systemDefault()
        val today = LocalDate.now(zone)
        val firstDay = if (range == AnalyticsRange.YEAR) {
            today.withDayOfMonth(1).minusMonths(11)
        } else {
            today.minusDays(range.days - 1L)
        }
        val start = firstDay.atStartOfDay(zone).toInstant()
        val end = today.plusDays(1).atStartOfDay(zone).toInstant()

        val transactions = transactionRepository.findAllBetween(start, end).filter { it.settled }
        val categories = categoryRepository.findAll().associateBy { it.id }

        val bucketCount = when (range) {
            AnalyticsRange.WEEK -> 7
            AnalyticsRange.MONTH -> 30
            AnalyticsRange.QUARTER -> 13
            AnalyticsRange.YEAR -> 12
        }
        val buckets = DoubleArray(bucketCount)
        val perCategory = LinkedHashMap<String, Pair<Color, Double>>()
        var spent = 0.0
        var income = 0.0
        var expenseCount = 0
        var biggestTitle: String? = null
        var biggestAmount = 0.0

        for (trn in transactions) {
            when (trn) {
                is Expense -> {
                    val amount = exchangeRatesLogic.amountBaseCurrency(
                        amount = trn.value.amount.value,
                        amountCurrency = trn.value.asset.code,
                        baseCurrency = base
                    )
                    spent += amount
                    expenseCount++

                    val date = trn.time.atZone(zone).toLocalDate()
                    val index = when (range) {
                        AnalyticsRange.WEEK, AnalyticsRange.MONTH ->
                            ChronoUnit.DAYS.between(firstDay, date).toInt()

                        AnalyticsRange.QUARTER ->
                            (ChronoUnit.DAYS.between(firstDay, date) / 7).toInt()

                        AnalyticsRange.YEAR ->
                            (date.year - firstDay.year) * 12 + (date.monthValue - firstDay.monthValue)
                    }
                    if (index in buckets.indices) buckets[index] += amount

                    val category = trn.category?.let { categories[it] }
                    val name = category?.name?.value ?: "Uncategorized"
                    val color = category?.let { Color(it.color.value) } ?: Color(0xFF939199)
                    val previous = perCategory[name]
                    perCategory[name] = color to ((previous?.second ?: 0.0) + amount)

                    if (amount > biggestAmount) {
                        biggestAmount = amount
                        biggestTitle = trn.title?.value ?: name
                    }
                }

                is Income -> {
                    income += exchangeRatesLogic.amountBaseCurrency(
                        amount = trn.value.amount.value,
                        amountCurrency = trn.value.asset.code,
                        baseCurrency = base
                    )
                }

                else -> Unit // transfers are not spending
            }
        }

        val sorted = perCategory.entries.sortedByDescending { it.value.second }
        val top = sorted.take(MAX_CATEGORIES)
        val other = sorted.drop(MAX_CATEGORIES).sumOf { it.value.second }
        val categoryRows = buildList {
            top.forEach {
                add(
                    CategorySpend(
                        name = it.key,
                        color = it.value.first,
                        amount = it.value.second,
                        share = if (spent > 0) (it.value.second / spent).toFloat() else 0f
                    )
                )
            }
            if (other > 0) {
                add(
                    CategorySpend(
                        name = "Other",
                        color = Color(0xFF74747A),
                        amount = other,
                        share = if (spent > 0) (other / spent).toFloat() else 0f
                    )
                )
            }
        }

        val labelFormat = DateTimeFormatter.ofPattern("d MMM", Locale.getDefault())
        val monthFormat = DateTimeFormatter.ofPattern("MMM", Locale.getDefault())
        val bars = buckets.mapIndexed { i, amount ->
            val label = when (range) {
                AnalyticsRange.WEEK, AnalyticsRange.MONTH -> firstDay.plusDays(i.toLong()).format(labelFormat)
                AnalyticsRange.QUARTER -> firstDay.plusDays(i * 7L).format(labelFormat)
                AnalyticsRange.YEAR -> firstDay.plusMonths(i.toLong()).format(monthFormat)
            }
            ChartBar(label = label, amount = amount)
        }

        val daysCovered = (ChronoUnit.DAYS.between(firstDay, today) + 1).coerceAtLeast(1)

        return AnalyticsState(
            loading = false,
            range = range,
            currency = base,
            spent = spent,
            income = income,
            averagePerDay = spent / daysCovered,
            expenseCount = expenseCount,
            categories = categoryRows,
            bars = bars,
            biggestTitle = biggestTitle,
            biggestAmount = biggestAmount,
        )
    }

    private companion object {
        const val MAX_CATEGORIES = 6
    }
}
