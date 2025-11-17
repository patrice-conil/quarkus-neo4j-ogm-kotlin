package com.pconil.exposed

import jakarta.validation.Valid

data class UIApi(
    val name: String,
    val sandboxNames: @Valid List<String> = emptyList()
)
