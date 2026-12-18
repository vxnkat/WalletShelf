package com.ivy.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ivy.design.l0_system.UI
import com.ivy.design.l0_system.style
import com.ivy.ui.R
import com.ivy.wallet.ui.theme.components.BufferBattery
import com.ivy.wallet.ui.theme.wallet.AmountCurrencyB1

/** Savings goal. It used to hide inside the top-right menu, now it lives on Home. */
@Composable
internal fun SavingsGoalCard(
    buffer: Double,
    balance: Double,
    currency: String,
    onClick: () -> Unit,
) {
    val shape = RoundedCornerShape(24.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .padding(top = 16.dp)
            .clip(shape)
            .background(UI.colors.medium)
            .border(1.dp, UI.colors.pureInverse.copy(alpha = 0.07f), shape)
            .clickable(onClick = onClick)
            .padding(16.dp)
            .testTag("savings_goal_row")
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                modifier = Modifier.weight(1f),
                text = stringResource(R.string.savings_goal),
                style = UI.typo.b2.style(
                    color = UI.colors.pureInverse,
                    fontWeight = FontWeight.SemiBold
                )
            )
            AmountCurrencyB1(
                amount = buffer,
                currency = currency,
                amountFontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(12.dp))

        BufferBattery(
            buffer = buffer,
            currency = currency,
            balance = balance,
        ) {
            onClick()
        }
    }
}
