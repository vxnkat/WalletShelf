package com.ivy.settings

import android.graphics.Bitmap
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import com.ivy.design.l0_system.UI
import com.ivy.design.l0_system.style
import com.ivy.ui.R
import com.ivy.wallet.ui.theme.Ivy
import com.ivy.wallet.ui.theme.OnLime
import kotlinx.coroutines.launch

internal const val DEVELOPER_NAME = "Vxnkat"
internal const val GITHUB_URL = "https://github.com/vxnkat"
internal const val SOURCE_URL = "https://github.com/vxnkat/WalletShelf"
internal const val RELEASES_URL = "https://github.com/vxnkat/WalletShelf/releases"
internal const val UPI_ID = "venkatraj.param@okhdfcbank"
private const val UPI_NAME = "Venkatraj"

/** "Open this link?" prompt, so nothing leaves the app without the user's say-so. */
@Composable
internal fun OpenLinkDialog(
    what: String,
    url: String,
    onOpen: () -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = UI.colors.medium,
        title = {
            Text("Open $what?", style = UI.typo.b1.style(fontWeight = FontWeight.Bold))
        },
        text = {
            Text(
                "Do you want to open it?\n\n$url",
                style = UI.typo.b2.style(color = UI.colors.gray, fontWeight = FontWeight.Normal)
            )
        },
        confirmButton = {
            TextButton(onClick = onOpen) {
                Text("Open", style = UI.typo.b2.style(color = brandText(), fontWeight = FontWeight.Bold))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", style = UI.typo.b2.style(fontWeight = FontWeight.Bold))
            }
        }
    )
}

@Composable
private fun FullScreenDialog(onDismiss: () -> Unit, content: @Composable () -> Unit) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = true)
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .background(UI.colors.pure)
                .statusBarsPadding()
                .navigationBarsPadding()
        ) { content() }
    }
}

@Composable
private fun DialogTopBar(title: String, onBack: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextButton(onClick = onBack) {
            Text("Close", style = UI.typo.b2.style(color = brandText(), fontWeight = FontWeight.Bold))
        }
        Spacer(Modifier.weight(1f))
        Text(title, style = UI.typo.b1.style(fontWeight = FontWeight.Bold))
        Spacer(Modifier.weight(1f))
        Spacer(Modifier.width(64.dp))
    }
}

@Composable
private fun AppIcon(size: androidx.compose.ui.unit.Dp) {
    Image(
        painter = painterResource(R.drawable.ws_app_icon),
        contentDescription = "WalletShelf icon",
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(size * 0.22f))
    )
}

@Composable
private fun Feature(icon: Int, title: String, sub: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 13.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(painterResource(icon), null, Modifier.size(22.dp), tint = UI.colors.pureInverse)
        Spacer(Modifier.width(14.dp))
        Column {
            Text(title, style = UI.typo.b2.style(fontWeight = FontWeight.SemiBold))
            Text(sub, style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Normal))
        }
    }
}

@Composable
internal fun AboutDialog(
    versionName: String,
    versionCode: Int,
    onClose: () -> Unit,
    onOpenSource: () -> Unit,
    onOpenReleases: () -> Unit,
    onCoffee: () -> Unit,
) {
    FullScreenDialog(onClose) {
        Column(Modifier.fillMaxSize()) {
            DialogTopBar("About this app", onClose)
            Column(
                Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(Modifier.height(10.dp))
                AppIcon(96.dp)
                Spacer(Modifier.height(16.dp))
                Text("WalletShelf", style = UI.typo.h2.style(fontWeight = FontWeight.ExtraBold))
                Text(
                    "Version $versionName  ·  Build $versionCode",
                    style = UI.typo.b2.style(color = UI.colors.gray, fontWeight = FontWeight.Normal)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    modifier = Modifier.padding(horizontal = 32.dp),
                    text = "A private, offline wallet for your accounts, income and spending.",
                    style = UI.typo.b2.style(
                        color = UI.colors.gray,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )
                )

                SectionLabelStart("What's in this build")
                Panel {
                    Feature(R.drawable.ws_offline, "100% offline", "No internet permission. Nothing is ever uploaded.")
                    Feature(R.drawable.ic_accounts, "Accounts & balances", "Create bank, cash and card accounts and track every balance.")
                    Feature(R.drawable.ic_analytics, "Analytics", "See spending by category and over time.")
                    Feature(R.drawable.ws_export, "Export", "Export the last 30 days, or everything, as CSV. Backup as ZIP.")
                    Feature(R.drawable.ic_categories, "Categories, budgets & loans", "Plan payments, set budgets and keep track of loans.")
                }

                SectionLabelStart("Open source")
                Panel {
                    SettingRow(R.drawable.ws_code, "Source on GitHub", "vxnkat") { onOpenSource() }
                    SettingRow(R.drawable.ws_update, "Check for updates", "Releases") { onOpenReleases() }
                    SettingRow(R.drawable.ws_coffee, "Buy me a coffee", divider = false) { onCoffee() }
                }
                Spacer(Modifier.height(18.dp))
                Text(
                    modifier = Modifier.padding(horizontal = 32.dp),
                    text = "Designed and developed by $DEVELOPER_NAME. Licensed under GPL-3.0.",
                    style = UI.typo.c.style(
                        color = UI.colors.gray,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )
                )
                Spacer(Modifier.height(30.dp))
            }
        }
    }
}

@Composable
private fun SectionLabelStart(text: String) {
    Column(Modifier.fillMaxWidth()) { SectionLabel(text) }
}

private class TourPage(val icon: Int?, val title: String, val body: String)

/** First-time guide. Swipe through, or skip. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun TourDialog(onFinish: () -> Unit) {
    val pages = remember {
        listOf(
            TourPage(null, "Welcome to WalletShelf", "Your money, on your phone. It works fully offline: nothing is ever uploaded."),
            TourPage(R.drawable.ic_accounts, "Add your accounts", "Open the Accounts tab and tap + to add a bank account, cash or card. Your balance is tracked for you."),
            TourPage(R.drawable.ic_add, "Record every move", "Tap the big + button to add an expense, an income or a transfer between accounts."),
            TourPage(R.drawable.ic_analytics, "See where it goes", "The Analytics tab shows your spending by category and over time, for 7 days up to 12 months."),
            TourPage(R.drawable.ws_export, "Yours to keep", "Export the last 30 days as CSV, or back everything up as a ZIP, from Settings."),
        )
    }
    val pager = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()

    FullScreenDialog(onFinish) {
        Column(Modifier.fillMaxSize()) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onFinish) {
                    Text("Skip", style = UI.typo.b2.style(fontWeight = FontWeight.Bold))
                }
            }
            HorizontalPager(
                state = pager,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) { index ->
                val page = pages[index]
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Box(
                        Modifier
                            .size(132.dp)
                            .clip(RoundedCornerShape(36.dp))
                            .background(UI.colors.medium),
                        contentAlignment = Alignment.Center,
                    ) {
                        if (page.icon == null) {
                            AppIcon(96.dp)
                        } else {
                            Icon(
                                painterResource(page.icon), null, Modifier.size(56.dp),
                                tint = brandText()
                            )
                        }
                    }
                    Spacer(Modifier.height(30.dp))
                    Text(
                        page.title,
                        style = UI.typo.h2.style(
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        page.body,
                        style = UI.typo.b2.style(
                            color = UI.colors.gray,
                            fontWeight = FontWeight.Normal,
                            textAlign = TextAlign.Center
                        )
                    )
                }
            }
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                for (i in pages.indices) {
                    Box(
                        Modifier
                            .padding(horizontal = 4.dp)
                            .size(if (i == pager.currentPage) 22.dp else 8.dp, 8.dp)
                            .clip(CircleShape)
                            .background(
                                if (i == pager.currentPage) Ivy else UI.colors.pureInverse.copy(alpha = 0.2f)
                            ),
                    )
                }
            }
            val last = pager.currentPage == pages.size - 1
            Button(
                onClick = {
                    if (last) {
                        onFinish()
                    } else {
                        scope.launch { pager.animateScrollToPage(pager.currentPage + 1) }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 16.dp)
                    .height(54.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = Ivy, contentColor = OnLime)
            ) {
                Text(
                    if (last) "Get Started" else "Next",
                    style = UI.typo.b2.style(color = OnLime, fontWeight = FontWeight.Bold)
                )
            }
        }
    }
}

@Composable
internal fun CoffeeDialog(
    onClose: () -> Unit,
    onOpenUpi: (String) -> Unit,
) {
    val upiLink = "upi://pay?pa=$UPI_ID&pn=$UPI_NAME&cu=INR&tn=WalletShelf"
    val qr = remember { makeQr(upiLink, 720) }
    val clipboard = LocalClipboardManager.current

    FullScreenDialog(onClose) {
        Column(Modifier.fillMaxSize()) {
            DialogTopBar("Buy me a coffee", onClose)
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(painterResource(R.drawable.ws_coffee), null, Modifier.size(40.dp), tint = brandText())
                Spacer(Modifier.height(10.dp))
                Text("Enjoying WalletShelf?", style = UI.typo.h2.style(fontWeight = FontWeight.ExtraBold))
                Spacer(Modifier.height(6.dp))
                Text(
                    "It's free and open source. If it helps you, scan this QR with any UPI app to buy me a coffee.",
                    style = UI.typo.b2.style(
                        color = UI.colors.gray,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )
                )
                Spacer(Modifier.height(22.dp))
                // QR code with the app icon in the middle
                Box(
                    Modifier
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.White)
                        .padding(18.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Image(
                        bitmap = qr.asImageBitmap(),
                        contentDescription = "UPI QR code",
                        modifier = Modifier.size(250.dp),
                        contentScale = ContentScale.Fit
                    )
                    Box(
                        Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.White)
                            .padding(3.dp),
                    ) {
                        AppIcon(48.dp)
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text(UPI_ID, style = UI.typo.b1.style(fontWeight = FontWeight.SemiBold))
                Text("UPI ID", style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Normal))
                Spacer(Modifier.height(20.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = { clipboard.setText(AnnotatedString(UPI_ID)) }) {
                        Text("Copy ID", style = UI.typo.b2.style(fontWeight = FontWeight.Bold))
                    }
                    Button(
                        onClick = { onOpenUpi(upiLink) },
                        colors = ButtonDefaults.buttonColors(containerColor = Ivy, contentColor = OnLime)
                    ) {
                        Text("Open UPI app", style = UI.typo.b2.style(color = OnLime, fontWeight = FontWeight.Bold))
                    }
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    "Payments happen in your own UPI app. WalletShelf itself never goes online.",
                    style = UI.typo.c.style(
                        color = UI.colors.gray,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )
                )
                Spacer(Modifier.height(30.dp))
            }
        }
    }
}

private fun makeQr(text: String, size: Int): Bitmap {
    // High error correction so the icon in the middle never stops the QR from scanning.
    val hints = mapOf<EncodeHintType, Any>(
        EncodeHintType.MARGIN to 1,
        EncodeHintType.CHARACTER_SET to "UTF-8",
        EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.H,
    )
    val matrix = QRCodeWriter().encode(text, BarcodeFormat.QR_CODE, size, size, hints)
    val pixels = IntArray(size * size)
    for (y in 0 until size) {
        for (x in 0 until size) {
            pixels[y * size + x] = if (matrix.get(x, y)) android.graphics.Color.BLACK else android.graphics.Color.WHITE
        }
    }
    return Bitmap.createBitmap(pixels, size, size, Bitmap.Config.ARGB_8888)
}
