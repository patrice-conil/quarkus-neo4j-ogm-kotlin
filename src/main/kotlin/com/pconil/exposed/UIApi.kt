package com.pconil.exposed

import com.fasterxml.jackson.annotation.JsonTypeName
import jakarta.validation.Valid

@JsonTypeName("UIApi")
data class UIApi(
    val name: String,
    val sandboxNames: @Valid List<String> = emptyList(),
)
