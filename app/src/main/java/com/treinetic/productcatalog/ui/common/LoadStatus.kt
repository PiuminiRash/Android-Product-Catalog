package com.treinetic.productcatalog.ui.common

/** Progress of the latest API refresh. */
data class LoadStatus(
    val isLoading: Boolean = true,
    val error: DataError? = null,
)
