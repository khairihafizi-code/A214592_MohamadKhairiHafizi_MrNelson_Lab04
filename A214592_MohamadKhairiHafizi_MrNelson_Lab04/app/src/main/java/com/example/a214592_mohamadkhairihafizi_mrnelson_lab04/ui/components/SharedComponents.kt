package com.example.a214592_mohamadkhairihafizi_mrnelson_lab04.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatusBadge(status: String) {
    // 💡 Determine colors based on your custom Theme!
    val (textColor, backgroundColor) = when {
        status.contains("SAHIH", ignoreCase = true) ->
            Pair(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primaryContainer)
        status.contains("PALSU", ignoreCase = true) ->
            Pair(MaterialTheme.colorScheme.error, MaterialTheme.colorScheme.errorContainer)
        else ->
            Pair(MaterialTheme.colorScheme.secondary, MaterialTheme.colorScheme.secondaryContainer)
    }

    Text(
        text = status,
        color = textColor,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 12.sp,
        letterSpacing = 0.5.sp,
        modifier = Modifier
            .background(backgroundColor, RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}