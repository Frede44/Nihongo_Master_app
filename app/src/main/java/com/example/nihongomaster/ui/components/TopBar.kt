package com.example.nihongomaster.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nihongomaster.ui.theme.BgHeader
import com.example.nihongomaster.ui.theme.BorderCard
import com.example.nihongomaster.ui.theme.CrimsonPrimary
import com.example.nihongomaster.ui.theme.OrangeGradient
import com.example.nihongomaster.ui.theme.TextPrimary

@Composable
fun TopBar(onLogoClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgHeader.copy(alpha = 0.92f))
            .statusBarsPadding() // Evita que se encime con el reloj y la batería
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 12.dp)
                .clickable { onLogoClick() },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(9.dp))
                    .background(
                        Brush.linearGradient(listOf(CrimsonPrimary, OrangeGradient))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "日",
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "NihongoMaster",
                color = TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
        HorizontalDivider(color = BorderCard, thickness = 1.dp)
    }
}