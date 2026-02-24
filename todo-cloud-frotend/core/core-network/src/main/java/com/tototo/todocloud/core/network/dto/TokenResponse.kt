package com.tototo.todocloud.core.network.dto

data class TokenResponse(
    val accessToken: String,
    val refreshToken: String
)
