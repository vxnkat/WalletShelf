package com.ivy.legacy.utils

import android.util.Log

private const val TAG = "WalletShelf"

/** WalletShelf is fully offline: errors are only written to the local log, never sent anywhere. */
fun sendToCrashlytics(
    msg: String
) {
    DeveloperException(msg).sendToCrashlytics(msg)
}

fun Exception.sendToCrashlytics(
    clarification: String? = null
) {
    clarification?.let {
        logToCrashlytics("Log: $it")
    }
    Log.w(TAG, message.orEmpty(), this)
}

fun logToCrashlytics(msg: String) {
    Log.w(TAG, msg)
}

class DeveloperException(msg: String) : Exception(msg)
