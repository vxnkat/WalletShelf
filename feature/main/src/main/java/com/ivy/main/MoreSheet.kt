package com.ivy.main

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ivy.base.legacy.Theme
import com.ivy.design.l0_system.UI
import com.ivy.design.l0_system.style
import com.ivy.legacy.ivyWalletCtx
import com.ivy.legacy.rootScreen
import com.ivy.navigation.BudgetScreen
import com.ivy.navigation.CategoriesScreen
import com.ivy.navigation.LoansScreen
import com.ivy.navigation.PlannedPaymentsScreen
import com.ivy.navigation.ReportScreen
import com.ivy.navigation.SearchScreen
import com.ivy.navigation.Screen
import com.ivy.navigation.SettingsScreen
import com.ivy.navigation.navigation
import com.ivy.ui.R
import com.ivy.wallet.ui.theme.OnLime

/**
 * The "More" sheet. It replaces the old arrow menu in the top-right corner of Home and
 * holds Settings, Categories, Theme and every other screen that is not a main tab.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoreSheet(
    onDismiss: () -> Unit,
    onSetTheme: (Theme) -> Unit,
) {
    val nav = navigation()
    val rootScreen = rootScreen()
    val theme = ivyWalletCtx().theme
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val goTo = { screen: Screen ->
        onDismiss()
        nav.navigateTo(screen)
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = UI.colors.medium,
        contentColor = UI.colors.pureInverse,
        dragHandle = {
            BottomSheetDefaults.DragHandle(color = UI.colors.gray.copy(alpha = 0.5f))
        }
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 16.dp)
        ) {
            Text(
                text = stringResource(R.string.more),
                style = UI.typo.h2.style(fontWeight = FontWeight.Bold)
            )
            Spacer(Modifier.height(16.dp))

            SearchRow { goTo(SearchScreen) }

            SheetLabel(stringResource(R.string.more_manage))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MoreTile(
                    modifier = Modifier.weight(1f),
                    icon = R.drawable.home_more_menu_settings,
                    label = stringResource(R.string.settings)
                ) { goTo(SettingsScreen) }
                MoreTile(
                    modifier = Modifier.weight(1f),
                    icon = R.drawable.home_more_menu_categories,
                    label = stringResource(R.string.categories)
                ) { goTo(CategoriesScreen) }
                MoreTile(
                    modifier = Modifier.weight(1f),
                    icon = R.drawable.home_more_menu_planned_payments,
                    label = stringResource(R.string.planned_payments)
                ) { goTo(PlannedPaymentsScreen) }
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MoreTile(
                    modifier = Modifier.weight(1f),
                    icon = R.drawable.home_more_menu_budgets,
                    label = stringResource(R.string.budgets)
                ) { goTo(BudgetScreen) }
                MoreTile(
                    modifier = Modifier.weight(1f),
                    icon = R.drawable.home_more_menu_loans,
                    label = stringResource(R.string.loans)
                ) { goTo(LoansScreen) }
                MoreTile(
                    modifier = Modifier.weight(1f),
                    icon = R.drawable.home_more_menu_reports,
                    label = stringResource(R.string.reports)
                ) { goTo(ReportScreen) }
            }

            SheetLabel(stringResource(R.string.more_appearance))
            ThemeSwitch(theme = theme, onSelect = onSetTheme)

            Spacer(Modifier.height(16.dp))
            ShareRow {
                onDismiss()
                rootScreen.shareIvyWallet()
            }
        }
    }
}

@Composable
private fun SheetLabel(text: String) {
    Text(
        modifier = Modifier.padding(top = 22.dp, bottom = 10.dp),
        text = text,
        style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.SemiBold)
    )
}

@Composable
private fun SearchRow(onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(CircleShape)
            .background(UI.colors.pure)
            .border(1.dp, UI.colors.pureInverse.copy(alpha = 0.08f), CircleShape)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            modifier = Modifier.size(20.dp),
            painter = painterResource(R.drawable.ic_search),
            contentDescription = null,
            tint = UI.colors.gray
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = stringResource(R.string.search_transactions),
            style = UI.typo.b2.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
        )
    }
}

@Composable
private fun MoreTile(
    modifier: Modifier,
    @DrawableRes icon: Int,
    label: String,
    onClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(UI.colors.pure)
            .border(1.dp, UI.colors.pureInverse.copy(alpha = 0.06f), RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 6.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            modifier = Modifier.size(26.dp),
            painter = painterResource(icon),
            contentDescription = null,
            tint = brandColor()
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = label,
            maxLines = 2,
            style = UI.typo.c.style(
                color = UI.colors.pureInverse,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )
        )
    }
}

@Composable
private fun ThemeSwitch(
    theme: Theme,
    onSelect: (Theme) -> Unit,
) {
    val options = listOf(
        stringResource(R.string.theme_dark) to Theme.DARK,
        stringResource(R.string.theme_light) to Theme.LIGHT,
        stringResource(R.string.theme_system) to Theme.AUTO,
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(CircleShape)
            .background(UI.colors.pure)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        options.forEach { (label, option) ->
            val selected = when (option) {
                Theme.DARK -> theme == Theme.DARK || theme == Theme.AMOLED_DARK
                else -> theme == option
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(CircleShape)
                    .background(if (selected) brandColor() else Color.Transparent)
                    .clickable { onSelect(option) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    style = UI.typo.b2.style(
                        color = if (selected) {
                            if (UI.colors.isLight) Color.White else OnLime
                        } else {
                            UI.colors.pureInverse
                        },
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                )
            }
        }
    }
}

@Composable
private fun ShareRow(onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(UI.colors.pure)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            modifier = Modifier.size(22.dp),
            painter = painterResource(R.drawable.home_more_menu_share),
            contentDescription = null,
            tint = brandColor()
        )
        Spacer(Modifier.width(14.dp))
        Text(
            text = stringResource(R.string.share_ivy),
            style = UI.typo.b2.style(fontWeight = FontWeight.SemiBold)
        )
    }
}
