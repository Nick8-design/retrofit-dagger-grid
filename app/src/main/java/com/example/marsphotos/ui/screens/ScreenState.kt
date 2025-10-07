package com.example.marsphotos.ui.screens

import com.example.marsphotos.model.MarsPhoto


data class ScreenState(
    val isLoading: Boolean = false,
    val photos: List<MarsPhoto> = emptyList(),
    val error: String? = null,

    )
