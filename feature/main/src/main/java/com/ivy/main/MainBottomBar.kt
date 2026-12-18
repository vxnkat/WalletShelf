package com.ivy.main

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.ivy.design.l0_system.UI
import com.ivy.design.l0_system.style
import com.ivy.legacy.data.model.MainTab
import com.ivy.legacy.utils.clickableNoIndication
import com.ivy.legacy.utils.rememberInteractionSource
import com.ivy.ui.R
import com.ivy.wallet.ui.theme.Blue
import com.ivy.wallet.ui.theme.Green
import com.ivy.wallet.ui.theme.Ivy
import com.ivy.wallet.ui.theme.OnLime
import com.ivy.wallet.ui.theme.Red
import com.ivy.wallet.ui.theme.modal.AddModalBackHandling
import java.util.UUID

/** Height of the navigation bar, without the system gesture area. */
val NAV_BAR_HEIGHT = 64.dp

/** The compact "+" button. */
val FAB_BUTTON_SIZE = 52.dp

/** Lime on a light background is hard to read, so the light theme uses a deeper olive. */
@Composable
internal fun brandColor(): Color = if (UI.colors.isLight) Color(0xFF4F6B00) else Ivy

@Deprecated("Old design system. Use `:ivy-design` and Material3")
@Composable
fun BoxWithConstraintsScope.BottomBar(
    tab: MainTab,
    moreOpen: Boolean,
    selectTab: (MainTab) -> Unit,
    onOpenMore: () -> Unit,

    onAddIncome: () -> Unit,
    onAddExpense: () -> Unit,
    onAddTransfer: () -> Unit,

    showAddAccountModal: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    val modalId = remember { UUID.randomUUID() }
    AddModalBackHandling(
        modalId = modalId,
        visible = expanded
    ) {
        expanded = false
    }

    // opening the More sheet closes the action menu
    LaunchedEffect(moreOpen) {
        if (moreOpen) expanded = false
    }

    // Dim the screen behind the action menu. Tap anywhere to close it.
    val scrimAlpha by animateFloatAsState(
        targetValue = if (expanded) 0.9f else 0f,
        animationSpec = tween(180),
        label = "scrim"
    )
    if (scrimAlpha > 0.01f) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .zIndex(100f)
                .background(UI.colors.pure.copy(alpha = scrimAlpha))
                .clickableNoIndication(rememberInteractionSource()) {
                    expanded = false
                }
        )
    }

    NavBar(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .zIndex(50f),
        tab = tab,
        moreOpen = moreOpen,
        selectTab = {
            expanded = false
            selectTab(it)
        },
        onOpenMore = {
            expanded = false
            onOpenMore()
        }
    )

    // "+" button and its action menu, bottom-right above the navigation bar
    Column(
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .zIndex(200f)
            .navigationBarsPadding()
            .padding(end = 16.dp, bottom = NAV_BAR_HEIGHT + 16.dp),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        AnimatedVisibility(
            visible = expanded,
            enter = fadeIn(tween(160)) +
                    slideInVertically(tween(220)) { it / 4 } +
                    scaleIn(tween(220), initialScale = 0.92f),
            exit = fadeOut(tween(120)) +
                    slideOutVertically(tween(160)) { it / 4 } +
                    scaleOut(tween(160), targetScale = 0.92f)
        ) {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (tab == MainTab.ACCOUNTS) {
                    ActionItem(
                        label = stringResource(R.string.fab_add_account),
                        icon = R.drawable.ic_accounts,
                        color = Ivy,
                        testTag = "fab_action_account"
                    ) {
                        expanded = false
                        showAddAccountModal()
                    }
                }
                ActionItem(
                    label = stringResource(R.string.fab_add_income),
                    icon = R.drawable.ic_income,
                    color = Green,
                    testTag = "fab_action_income"
                ) {
                    expanded = false
                    onAddIncome()
                }
                ActionItem(
                    label = stringResource(R.string.fab_add_expense),
                    icon = R.drawable.ic_expense,
                    color = Red,
                    testTag = "fab_action_expense"
                ) {
                    expanded = false
                    onAddExpense()
                }
                ActionItem(
                    label = stringResource(R.string.fab_account_transfer),
                    icon = R.drawable.ic_transfer,
                    color = Blue,
                    testTag = "fab_action_transfer"
                ) {
                    expanded = false
                    onAddTransfer()
                }
            }
        }

        val rotation by animateFloatAsState(
            targetValue = if (expanded) 45f else 0f,
            animationSpec = tween(220),
            label = "fabRotation"
        )
        Box(
            modifier = Modifier
                .size(FAB_BUTTON_SIZE)
                .shadow(
                    elevation = if (expanded) 0.dp else 8.dp,
                    shape = CircleShape,
                    ambientColor = Ivy,
                    spotColor = Ivy
                )
                .clip(CircleShape)
                .background(Ivy)
                .clickable { expanded = !expanded }
                .testTag("fab_add"),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier
                    .size(26.dp)
                    .rotate(rotation),
                painter = painterResource(R.drawable.ic_add),
                contentDescription = stringResource(R.string.fab_add_content_description),
                tint = OnLime
            )
        }
    }
}

@Composable
private fun ActionItem(
    label: String,
    @DrawableRes icon: Int,
    color: Color,
    testTag: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(28.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier
                .clip(RoundedCornerShape(14.dp))
                .background(UI.colors.medium)
                .border(1.dp, UI.colors.pureInverse.copy(alpha = 0.08f), RoundedCornerShape(14.dp))
                .padding(horizontal = 14.dp, vertical = 8.dp),
            text = label,
            style = UI.typo.b2.style(
                color = UI.colors.pureInverse,
                fontWeight = FontWeight.SemiBold
            )
        )
        Spacer(Modifier.width(12.dp))
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier.size(22.dp),
                painter = painterResource(icon),
                contentDescription = null,
                tint = OnLime
            )
        }
    }
}

@Composable
private fun NavBar(
    modifier: Modifier,
    tab: MainTab,
    moreOpen: Boolean,
    selectTab: (MainTab) -> Unit,
    onOpenMore: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(UI.colors.medium)
            .navigationBarsPadding()
            // swallow taps so they never reach the screen under the bar
            .clickableNoIndication(rememberInteractionSource()) { }
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(UI.colors.pureInverse.copy(alpha = 0.07f))
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(NAV_BAR_HEIGHT)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavItem(
                icon = R.drawable.ic_home,
                label = stringResource(R.string.home),
                selected = tab == MainTab.HOME && !moreOpen,
                testTag = "home"
            ) { selectTab(MainTab.HOME) }

            NavItem(
                icon = R.drawable.ic_analytics,
                label = stringResource(R.string.analytics),
                selected = tab == MainTab.ANALYTICS && !moreOpen,
                testTag = "analytics"
            ) { selectTab(MainTab.ANALYTICS) }

            NavItem(
                icon = R.drawable.ic_accounts,
                label = stringResource(R.string.accounts),
                selected = tab == MainTab.ACCOUNTS && !moreOpen,
                testTag = "accounts"
            ) { selectTab(MainTab.ACCOUNTS) }

            NavItem(
                icon = R.drawable.ws_gear,
                label = stringResource(R.string.more),
                selected = moreOpen,
                testTag = "more"
            ) { onOpenMore() }
        }
    }
}

@Composable
private fun RowScope.NavItem(
    @DrawableRes icon: Int,
    label: String,
    selected: Boolean,
    testTag: String,
    onClick: () -> Unit,
) {
    val brand = brandColor()
    val tint by animateColorAsState(
        targetValue = if (selected) brand else UI.colors.gray,
        animationSpec = tween(220),
        label = "tint"
    )
    val pill by animateColorAsState(
        targetValue = if (selected) brand.copy(alpha = 0.16f) else Color.Transparent,
        animationSpec = tween(220),
        label = "pill"
    )
    val pillWidth by animateDpAsState(
        targetValue = if (selected) 60.dp else 40.dp,
        animationSpec = tween(220),
        label = "pillWidth"
    )

    Column(
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .width(pillWidth)
                .height(30.dp)
                .clip(CircleShape)
                .background(pill),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier.size(22.dp),
                painter = painterResource(icon),
                contentDescription = label,
                tint = tint
            )
        }
        Spacer(Modifier.height(2.dp))
        Text(
            text = label,
            maxLines = 1,
            style = UI.typo.c.style(
                color = tint,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            )
        )
    }
}
