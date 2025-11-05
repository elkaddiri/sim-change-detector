package com.terragonlabs.familytree.presentation.common.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Shapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),     // Photos, cards
    medium = RoundedCornerShape(12.dp),   // Cards, buttons
    large = RoundedCornerShape(16.dp),    // Bottom sheets
    extraLarge = RoundedCornerShape(24.dp) // Dialogs
)
