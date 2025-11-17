package com.pconil.exposed

import com.fasterxml.jackson.annotation.JsonTypeName
import jakarta.validation.Valid

data class UIApi(
    val name: String,
    val sandboxNames: @Valid List<String> = emptyList(),
    val routes: List<String> = emptyList(),
)
