package com.ivy.settings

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ivy.base.legacy.Theme
import com.ivy.design.l0_system.UI
import com.ivy.design.l0_system.style
import com.ivy.ui.R
import com.ivy.wallet.ui.theme.Ivy
import com.ivy.wallet.ui.theme.OnLime

/** Lime on a light background is hard to read, so the light theme uses a deeper olive. */
@Composable
internal fun brandText(): Color = if (UI.colors.isLight) Color(0xFF2A52D6) else Ivy

/** The rounded "box" every group of settings sits in (same look as the Cove Up settings boxes). */
@Composable
internal fun Modifier.card(radius: Dp = 22.dp): Modifier {
    val shape = RoundedCornerShape(radius)
    val top = UI.colors.medium
    val bottom = if (UI.colors.isLight) top else lerp(top, UI.colors.pure, 0.45f)
    return this
        .clip(shape)
        .background(Brush.verticalGradient(listOf(top, bottom)), shape)
        .border(1.dp, UI.colors.pureInverse.copy(alpha = 0.08f), shape)
}

@Composable
internal fun SectionLabel(text: String) {
    Text(
        modifier = Modifier.padding(start = 24.dp, top = 22.dp, bottom = 10.dp),
        text = text,
        style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
    )
}

@Composable
internal fun Panel(content: @Composable () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .card(22.dp)
    ) { content() }
}

@Composable
internal fun SettingRow(
    icon: Int,
    title: String,
    value: String? = null,
    divider: Boolean = true,
    tint: Color = UI.colors.pureInverse,
    showChevron: Boolean = true,
    onClick: () -> Unit,
) {
    Column {
        Row(
            Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(painterResource(icon), null, Modifier.size(22.dp), tint = tint)
            Spacer(Modifier.width(14.dp))
            Text(
                modifier = Modifier.weight(1f),
                text = title,
                style = UI.typo.b2.style(color = tint, fontWeight = FontWeight.Medium)
            )
            if (value != null) {
                Text(
                    text = value,
                    style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
                )
                Spacer(Modifier.width(8.dp))
            }
            if (showChevron) {
                Icon(
                    painterResource(R.drawable.ws_chevron), null, Modifier.size(18.dp),
                    tint = UI.colors.gray
                )
            }
        }
        if (divider) {
            HorizontalDivider(
                modifier = Modifier.padding(start = 52.dp),
                color = UI.colors.pureInverse.copy(alpha = 0.08f)
            )
        }
    }
}

@Composable
internal fun SwitchRow(
    icon: Int,
    title: String,
    sub: String? = null,
    checked: Boolean,
    divider: Boolean = true,
    onChange: (Boolean) -> Unit,
) {
    Column {
        Row(
            Modifier
                .fillMaxWidth()
                .clickable { onChange(!checked) }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(painterResource(icon), null, Modifier.size(22.dp), tint = UI.colors.pureInverse)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = UI.typo.b2.style(fontWeight = FontWeight.Medium)
                )
                if (sub != null) {
                    Text(
                        text = sub,
                        style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Normal)
                    )
                }
            }
            Spacer(Modifier.width(8.dp))
            Switch(
                checked = checked,
                onCheckedChange = onChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = OnLime,
                    checkedTrackColor = Ivy,
                    checkedBorderColor = Ivy,
                    uncheckedThumbColor = UI.colors.gray,
                    uncheckedTrackColor = UI.colors.pure,
                    uncheckedBorderColor = UI.colors.gray,
                )
            )
        }
        if (divider) {
            HorizontalDivider(
                modifier = Modifier.padding(start = 52.dp),
                color = UI.colors.pureInverse.copy(alpha = 0.08f)
            )
        }
    }
}

/** The "Offline" pill shown next to the app name. */
@Composable
internal fun OfflineBadge() {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(Ivy.copy(alpha = if (UI.colors.isLight) 0.28f else 0.16f))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painterResource(R.drawable.ws_offline), null, Modifier.size(14.dp),
            tint = brandText()
        )
        Spacer(Modifier.width(5.dp))
        Text(
            text = "Offline",
            style = UI.typo.c.style(color = brandText(), fontWeight = FontWeight.Bold)
        )
    }
}

/** Dark / Light / System. */
@Composable
internal fun ThemeSelector(
    current: Theme,
    onSelect: (Theme) -> Unit,
) {
    val options = listOf(
        "Dark" to Theme.DARK,
        "Light" to Theme.LIGHT,
        "System" to Theme.AUTO,
    )
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .card(22.dp)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(painterResource(R.drawable.ws_theme), null, Modifier.size(22.dp), tint = UI.colors.pureInverse)
            Spacer(Modifier.width(14.dp))
            Text(
                text = "Theme",
                style = UI.typo.b2.style(fontWeight = FontWeight.Medium)
            )
        }
        Spacer(Modifier.height(12.dp))
        Row(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(50))
                .background(UI.colors.pure)
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            options.forEach { (label, theme) ->
                val selected = when (theme) {
                    Theme.DARK -> current == Theme.DARK || current == Theme.AMOLED_DARK
                    else -> current == theme
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(50))
                        .background(if (selected) Ivy else Color.Transparent)
                        .clickable { onSelect(theme) }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        style = UI.typo.b2.style(
                            color = if (selected) OnLime else UI.colors.pureInverse,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    )
                }
            }
        }
    }
}
