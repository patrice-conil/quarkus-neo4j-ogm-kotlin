package com.pconil.exposed

import com.fasterxml.jackson.annotation.JsonTypeName
import jakarta.validation.Valid
import java.net.URL

@JsonTypeName("UISandbox")
data class UISandbox(
    val name: String,
    val entrypoint: URL,
    val apiNames: @Valid List<String> = emptyList(),
)
