package com.treinetic.productcatalog.ui.common

import androidx.annotation.StringRes
import com.treinetic.productcatalog.R
import java.io.IOException

/** Why loading failed, and the message to show for it. */
enum class DataError(@StringRes val messageRes: Int) {
    NO_INTERNET(R.string.error_no_internet),
    UNKNOWN(R.string.error_unknown),
}

fun Throwable.toDataError(): DataError =
    if (this is IOException) DataError.NO_INTERNET else DataError.UNKNOWN
