package com.ivy.main.analytics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ivy.design.l0_system.UI
import com.ivy.design.l0_system.style
import com.ivy.wallet.ui.theme.Ivy
import com.ivy.wallet.ui.theme.OnLime
import java.util.Locale

/** Analytics tab: where the money goes, for the last 7 days, 30 days, 90 days or 12 months. */
@Composable
fun AnalyticsTab() {
    val viewModel: AnalyticsViewModel = viewModel()
    val state = viewModel.state

    LaunchedEffect(Unit) {
        viewModel.load()
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        item {
            Spacer(Modifier.height(20.dp))
            Text(
                modifier = Modifier.padding(horizontal = 24.dp),
                text = "Analytics",
                style = UI.typo.h2.style(fontWeight = FontWeight.ExtraBold)
            )
            Text(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                text = "See where your money goes",
                style = UI.typo.b2.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
            )
            Spacer(Modifier.height(16.dp))
            RangeChips(
                selected = state.range,
                onSelect = { viewModel.load(it) }
            )
            Spacer(Modifier.height(16.dp))
        }

        item {
            SummaryCard(state)
            Spacer(Modifier.height(12.dp))
        }

        if (!state.loading && state.expenseCount == 0) {
            item {
                EmptyCard()
            }
        } else {
            item {
                SpendingChartCard(state)
                Spacer(Modifier.height(12.dp))
            }
            item {
                CategoriesCard(state)
                Spacer(Modifier.height(12.dp))
            }
            if (state.biggestTitle != null) {
                item {
                    BiggestExpenseCard(state)
                }
            }
        }

        item {
            Spacer(Modifier.height(140.dp)) // space for the bottom bar
        }
    }
}

@Composable
private fun RangeChips(
    selected: AnalyticsRange,
    onSelect: (AnalyticsRange) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AnalyticsRange.entries.forEach { range ->
            val isSelected = range == selected
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(CircleShape)
                    .background(if (isSelected) Ivy else UI.colors.medium)
                    .clickable { onSelect(range) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = range.label,
                    style = UI.typo.c.style(
                        color = if (isSelected) OnLime else UI.colors.pureInverse,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    ),
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun Card(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(UI.colors.medium)
            .padding(20.dp)
    ) {
        content()
    }
}

@Composable
private fun SummaryCard(state: AnalyticsState) {
    Card {
        Text(
            text = "Spent",
            style = UI.typo.b2.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = money(state.spent, state.currency),
            style = UI.typo.b1.style(fontWeight = FontWeight.ExtraBold).copy(fontSize = 32.sp)
        )
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth()) {
            StatColumn(
                modifier = Modifier.weight(1f),
                label = "Income",
                value = money(state.income, state.currency)
            )
            StatColumn(
                modifier = Modifier.weight(1f),
                label = "Per day",
                value = money(state.averagePerDay, state.currency)
            )
            StatColumn(
                modifier = Modifier.weight(1f),
                label = "Expenses",
                value = state.expenseCount.toString()
            )
        }
    }
}

@Composable
private fun StatColumn(modifier: Modifier, label: String, value: String) {
    Column(modifier) {
        Text(
            text = label,
            style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = value,
            style = UI.typo.b2.style(fontWeight = FontWeight.Bold),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun SpendingChartCard(state: AnalyticsState) {
    Card {
        Text(
            text = "Spending over time",
            style = UI.typo.b1.style(fontWeight = FontWeight.Bold)
        )
        Spacer(Modifier.height(16.dp))
        BarChart(
            values = state.bars.map { it.amount },
            barColor = Ivy,
            trackColor = UI.colors.pure.copy(alpha = 0.6f)
        )
        Spacer(Modifier.height(8.dp))
        if (state.bars.isNotEmpty()) {
            Row(Modifier.fillMaxWidth()) {
                Text(
                    modifier = Modifier.weight(1f),
                    text = state.bars.first().label,
                    style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
                )
                Text(
                    text = state.bars.last().label,
                    style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
                )
            }
        }
    }
}

@Composable
private fun BarChart(
    values: List<Double>,
    barColor: Color,
    trackColor: Color,
) {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
    ) {
        if (values.isEmpty()) return@Canvas
        val max = values.max().coerceAtLeast(0.000001)
        val gap = if (values.size > 20) 2.dp.toPx() else 6.dp.toPx()
        val barWidth = (size.width - gap * (values.size - 1)) / values.size
        val radius = CornerRadius(minOf(barWidth / 2f, 8.dp.toPx()))
        values.forEachIndexed { index, value ->
            val x = index * (barWidth + gap)
            drawRoundRect(
                color = trackColor,
                topLeft = Offset(x, 0f),
                size = Size(barWidth, size.height),
                cornerRadius = radius
            )
            val barHeight = (value / max).toFloat() * size.height
            if (barHeight > 0f) {
                drawRoundRect(
                    color = barColor,
                    topLeft = Offset(x, size.height - barHeight),
                    size = Size(barWidth, barHeight),
                    cornerRadius = radius
                )
            }
        }
    }
}

@Composable
private fun CategoriesCard(state: AnalyticsState) {
    Card {
        Text(
            text = "Spending by category",
            style = UI.typo.b1.style(fontWeight = FontWeight.Bold)
        )
        Spacer(Modifier.height(16.dp))

        // one stacked bar with every category
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(CircleShape)
                .background(UI.colors.pure.copy(alpha = 0.6f))
        ) {
            state.categories.forEach { category ->
                if (category.share > 0f) {
                    Box(
                        modifier = Modifier
                            .weight(category.share)
                            .height(12.dp)
                            .background(category.color)
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        state.categories.forEach { category ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .clip(CircleShape)
                        .background(category.color)
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    modifier = Modifier.weight(1f),
                    text = category.name,
                    style = UI.typo.b2.style(fontWeight = FontWeight.SemiBold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = money(category.amount, state.currency),
                    style = UI.typo.b2.style(fontWeight = FontWeight.Bold)
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    modifier = Modifier.width(44.dp),
                    text = "${(category.share * 100).toInt()}%",
                    style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Medium),
                    textAlign = TextAlign.End
                )
            }
        }
    }
}

@Composable
private fun BiggestExpenseCard(state: AnalyticsState) {
    Card {
        Text(
            text = "Biggest expense",
            style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
        )
        Spacer(Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                modifier = Modifier.weight(1f),
                text = state.biggestTitle.orEmpty(),
                style = UI.typo.b1.style(fontWeight = FontWeight.Bold),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.width(12.dp))
            Text(
                text = money(state.biggestAmount, state.currency),
                style = UI.typo.b1.style(fontWeight = FontWeight.ExtraBold)
            )
        }
    }
}

@Composable
private fun EmptyCard() {
    Card {
        Text(
            text = "No spending yet",
            style = UI.typo.b1.style(fontWeight = FontWeight.Bold)
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Add an expense with the + button and your charts will appear here.",
            style = UI.typo.b2.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
        )
    }
}

private fun money(amount: Double, currency: String): String {
    val number = String.format(Locale.getDefault(), "%,.2f", amount)
    return if (currency.isBlank()) number else "$number $currency"
}
