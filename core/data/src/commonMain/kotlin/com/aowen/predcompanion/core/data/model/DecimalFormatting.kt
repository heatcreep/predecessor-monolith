package com.aowen.predcompanion.core.data.model

/** Formats with a `#.#` style pattern, always using a decimal point. */
expect fun Float?.toDecimal(pattern: String = "#.#"): String
