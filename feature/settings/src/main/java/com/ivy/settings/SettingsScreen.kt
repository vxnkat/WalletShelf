package com.ivy.settings

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraintsScope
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.ivy.base.legacy.Theme
import com.ivy.design.l0_system.UI
import com.ivy.design.l0_system.style
import com.ivy.legacy.rootScreen
import com.ivy.navigation.ExchangeRatesScreen
import com.ivy.navigation.ImportScreen
import com.ivy.navigation.navigation
import com.ivy.navigation.screenScopedViewModel
import com.ivy.ui.R
import com.ivy.wallet.domain.data.IvyCurrency
import com.ivy.wallet.ui.theme.Red
import com.ivy.wallet.ui.theme.components.IvyToolbar
import com.ivy.wallet.ui.theme.modal.ChooseStartDateOfMonthModal
import com.ivy.wallet.ui.theme.modal.CurrencyModal
import com.ivy.wallet.ui.theme.modal.DeleteModal
import com.ivy.wallet.ui.theme.modal.NameModal
import com.ivy.wallet.ui.theme.modal.ProgressModal
import java.util.Locale

@ExperimentalFoundationApi
@Composable
fun BoxWithConstraintsScope.SettingsScreen() {
    val viewModel: SettingsViewModel = screenScopedViewModel()
    val uiState = viewModel.uiState()
    val rootScreen = rootScreen()

    UI(
        currencyCode = uiState.currencyCode,
        theme = uiState.currentTheme,
        onSetTheme = { viewModel.onEvent(SettingsEvent.SetTheme(it)) },
        lockApp = uiState.lockApp,
        showNotifications = uiState.showNotifications,
        hideCurrentBalance = uiState.hideCurrentBalance,
        hideIncome = uiState.hideIncome,
        progressState = uiState.progressState,
        treatTransfersAsIncomeExpense = uiState.treatTransfersAsIncomeExpense,
        nameLocalAccount = uiState.name,
        startDateOfMonth = uiState.startDateOfMonth.toInt(),
        languageOptionVisible = uiState.languageOptionVisible,
        versionName = rootScreen.buildVersionName,
        versionCode = rootScreen.buildVersionCode,
        onOpenUrl = { rootScreen.openUrlInBrowser(it) },
        onSetCurrency = { viewModel.onEvent(SettingsEvent.SetCurrency(it)) },
        onSetName = { viewModel.onEvent(SettingsEvent.SetName(it)) },
        onBackupData = { viewModel.onEvent(SettingsEvent.BackupData(rootScreen)) },
        onExportToCSV = { viewModel.onEvent(SettingsEvent.ExportToCsv(rootScreen)) },
        onExportLast30Days = { viewModel.onEvent(SettingsEvent.ExportLast30Days(rootScreen)) },
        onSetLockApp = { viewModel.onEvent(SettingsEvent.SetLockApp(it)) },
        onSetShowNotifications = { viewModel.onEvent(SettingsEvent.SetShowNotifications(it)) },
        onSetHideCurrentBalance = { viewModel.onEvent(SettingsEvent.SetHideCurrentBalance(it)) },
        onSetHideIncome = { viewModel.onEvent(SettingsEvent.SetHideIncome(it)) },
        onSetStartDateOfMonth = { viewModel.onEvent(SettingsEvent.SetStartDateOfMonth(it)) },
        onSetTreatTransfersAsIncExp = { viewModel.onEvent(SettingsEvent.SetTransfersAsIncomeExpense(it)) },
        onDeleteAllUserData = { viewModel.onEvent(SettingsEvent.DeleteAllUserData) },
        onSwitchLanguage = { viewModel.onEvent(SettingsEvent.SwitchLanguage) },
    )
}

private data class LinkRequest(val what: String, val url: String)

@ExperimentalFoundationApi
@Composable
@Suppress("LongMethod", "LongParameterList")
private fun BoxWithConstraintsScope.UI(
    currencyCode: String,
    theme: Theme,
    onSetTheme: (Theme) -> Unit,
    lockApp: Boolean,
    nameLocalAccount: String?,
    languageOptionVisible: Boolean,
    versionName: String,
    versionCode: Int,
    onOpenUrl: (String) -> Unit,
    onSetCurrency: (String) -> Unit,
    startDateOfMonth: Int = 1,
    showNotifications: Boolean = true,
    hideCurrentBalance: Boolean = false,
    hideIncome: Boolean = false,
    progressState: Boolean = false,
    treatTransfersAsIncomeExpense: Boolean = false,
    onSetName: (String) -> Unit = {},
    onBackupData: () -> Unit = {},
    onExportToCSV: () -> Unit = {},
    onExportLast30Days: () -> Unit = {},
    onSetLockApp: (Boolean) -> Unit = {},
    onSetShowNotifications: (Boolean) -> Unit = {},
    onSetTreatTransfersAsIncExp: (Boolean) -> Unit = {},
    onSetHideCurrentBalance: (Boolean) -> Unit = {},
    onSetHideIncome: (Boolean) -> Unit = {},
    onSetStartDateOfMonth: (Int) -> Unit = {},
    onDeleteAllUserData: () -> Unit = {},
    onSwitchLanguage: () -> Unit = {}
) {
    var currencyModalVisible by remember { mutableStateOf(false) }
    var nameModalVisible by remember { mutableStateOf(false) }
    var chooseStartDateOfMonthVisible by remember { mutableStateOf(false) }
    var deleteAllDataModalVisible by remember { mutableStateOf(false) }
    var deleteAllDataModalFinalVisible by remember { mutableStateOf(false) }
    var aboutVisible by remember { mutableStateOf(false) }
    var tourVisible by remember { mutableStateOf(false) }
    var coffeeVisible by remember { mutableStateOf(false) }
    var linkRequest by remember { mutableStateOf<LinkRequest?>(null) }
    val nav = navigation()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("settings_lazy_column")
    ) {
        item {
            IvyToolbar(
                onBack = { nav.onBackPressed() },
            ) {
                Spacer(Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.settings),
                    style = UI.typo.h2.style(fontWeight = FontWeight.ExtraBold)
                )
            }
        }

        // App icon + name + Offline badge
        item {
            Spacer(Modifier.height(8.dp))
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .card(22.dp)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Image(
                    painter = painterResource(R.drawable.ws_app_icon),
                    contentDescription = "WalletShelf icon",
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(13.dp))
                )
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(
                        text = "WalletShelf",
                        style = UI.typo.b1.style(fontWeight = FontWeight.ExtraBold)
                    )
                    Spacer(Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OfflineBadge()
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "v$versionName",
                            style = UI.typo.c.style(color = UI.colors.gray, fontWeight = FontWeight.Medium)
                        )
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
        }

        // Theme selector, directly below the header
        item {
            ThemeSelector(current = theme, onSelect = onSetTheme)
        }

        item { SectionLabel("Wallet") }
        item {
            Panel {
                SettingRow(R.drawable.ic_accounts, "Your name", nameLocalAccount?.ifBlank { null }) {
                    nameModalVisible = true
                }
                SettingRow(R.drawable.ic_currency, stringResource(R.string.set_currency), currencyCode) {
                    currencyModalVisible = true
                }
                SettingRow(
                    R.drawable.ic_calendar, "Start date of month", startDateOfMonth.toString()
                ) { chooseStartDateOfMonthVisible = true }
                SettingRow(
                    R.drawable.ic_categories, stringResource(R.string.exchange_rates), "Manual",
                    divider = languageOptionVisible
                ) { nav.navigateTo(ExchangeRatesScreen) }
                if (languageOptionVisible) {
                    SettingRow(
                        R.drawable.ic_calendar, stringResource(R.string.language),
                        Locale.getDefault().displayName, divider = false
                    ) { onSwitchLanguage() }
                }
            }
        }

        item { SectionLabel("Privacy") }
        item {
            Panel {
                SwitchRow(
                    icon = R.drawable.ws_offline,
                    title = stringResource(R.string.lock_app),
                    checked = lockApp,
                    onChange = onSetLockApp
                )
                SwitchRow(
                    icon = R.drawable.ic_hide_m,
                    title = stringResource(R.string.hide_balance),
                    sub = stringResource(R.string.hide_balance_description),
                    checked = hideCurrentBalance,
                    onChange = onSetHideCurrentBalance
                )
                SwitchRow(
                    icon = R.drawable.ic_hide_m,
                    title = stringResource(R.string.hide_income),
                    sub = stringResource(R.string.hide_income_description),
                    checked = hideIncome,
                    onChange = onSetHideIncome
                )
                SwitchRow(
                    icon = R.drawable.ic_notification_m,
                    title = stringResource(R.string.show_notifications),
                    checked = showNotifications,
                    onChange = onSetShowNotifications
                )
                SwitchRow(
                    icon = R.drawable.ic_categories,
                    title = stringResource(R.string.transfers_as_income_expense),
                    sub = stringResource(R.string.transfers_as_income_expense_description),
                    checked = treatTransfersAsIncomeExpense,
                    divider = false,
                    onChange = onSetTreatTransfersAsIncExp
                )
            }
        }

        item { SectionLabel("Data") }
        item {
            Panel {
                SettingRow(R.drawable.ws_export, "Export last 30 days", "CSV") { onExportLast30Days() }
                SettingRow(R.drawable.ic_export_csv, stringResource(R.string.export_to_csv), "All") {
                    onExportToCSV()
                }
                SettingRow(R.drawable.ws_update, stringResource(R.string.backup_data), "ZIP") {
                    onBackupData()
                }
                SettingRow(R.drawable.ic_upload, stringResource(R.string.import_data), divider = false) {
                    nav.navigateTo(ImportScreen(launchedFromOnboarding = false))
                }
            }
        }

        // Same boxes and items as the Cove Up settings
        item { SectionLabel("Support") }
        item {
            Panel {
                SettingRow(R.drawable.ws_info, "About this app", "v$versionName") { aboutVisible = true }
                SettingRow(R.drawable.ws_code, "Source code", "vxnkat") {
                    linkRequest = LinkRequest("GitHub", SOURCE_URL)
                }
                SettingRow(R.drawable.ws_update, "Check for updates", "Releases") {
                    linkRequest = LinkRequest("the releases page", RELEASES_URL)
                }
                SettingRow(R.drawable.ws_tour, "App tour") { tourVisible = true }
                SettingRow(R.drawable.ws_coffee, "Buy me a coffee", divider = false) { coffeeVisible = true }
            }
        }

        item { SectionLabel(stringResource(R.string.danger_zone)) }
        item {
            Panel {
                SettingRow(
                    R.drawable.ic_delete, stringResource(R.string.delete_all_user_data),
                    divider = false, tint = Red, showChevron = false
                ) { deleteAllDataModalVisible = true }
            }
        }

        item {
            Spacer(Modifier.height(26.dp))
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                text = "Everything stays on this phone. No internet permission.",
                style = UI.typo.c.style(
                    color = UI.colors.gray,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Center
                )
            )
            Spacer(Modifier.height(120.dp)) // last item spacer
        }
    }

    CurrencyModal(
        title = stringResource(R.string.set_currency),
        initialCurrency = IvyCurrency.fromCode(currencyCode),
        visible = currencyModalVisible,
        dismiss = { currencyModalVisible = false }
    ) {
        onSetCurrency(it)
    }

    NameModal(
        visible = nameModalVisible,
        name = nameLocalAccount ?: "",
        dismiss = { nameModalVisible = false }
    ) {
        onSetName(it)
    }

    ChooseStartDateOfMonthModal(
        visible = chooseStartDateOfMonthVisible,
        selectedStartDateOfMonth = startDateOfMonth,
        dismiss = { chooseStartDateOfMonthVisible = false }
    ) {
        onSetStartDateOfMonth(it)
    }

    DeleteModal(
        title = stringResource(R.string.delete_all_user_data_question),
        description = stringResource(
            R.string.delete_all_user_data_warning,
            stringResource(R.string.your_account)
        ),
        visible = deleteAllDataModalVisible,
        dismiss = { deleteAllDataModalVisible = false },
        onDelete = {
            deleteAllDataModalVisible = false
            deleteAllDataModalFinalVisible = true
        }
    )

    DeleteModal(
        title = stringResource(
            R.string.confirm_all_userd_data_deletion,
            stringResource(R.string.all_of_your_data)
        ),
        description = stringResource(R.string.final_deletion_warning),
        visible = deleteAllDataModalFinalVisible,
        dismiss = { deleteAllDataModalFinalVisible = false },
        onDelete = {
            onDeleteAllUserData()
        }
    )

    ProgressModal(
        title = stringResource(R.string.exporting_data),
        description = stringResource(R.string.exporting_data_description),
        visible = progressState
    )

    linkRequest?.let { request ->
        OpenLinkDialog(
            what = request.what,
            url = request.url,
            onOpen = {
                linkRequest = null
                onOpenUrl(request.url)
            },
            onDismiss = { linkRequest = null }
        )
    }

    if (aboutVisible) {
        AboutDialog(
            versionName = versionName,
            versionCode = versionCode,
            onClose = { aboutVisible = false },
            onOpenSource = { linkRequest = LinkRequest("GitHub", SOURCE_URL) },
            onOpenReleases = { linkRequest = LinkRequest("the releases page", RELEASES_URL) },
            onCoffee = { coffeeVisible = true },
        )
    }

    if (tourVisible) {
        TourDialog(onFinish = { tourVisible = false })
    }

    if (coffeeVisible) {
        CoffeeDialog(
            onClose = { coffeeVisible = false },
            onOpenUpi = { onOpenUrl(it) }
        )
    }
}
