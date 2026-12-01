package com.example.nihongomaster.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.nihongomaster.model.KanaItem
import com.example.nihongomaster.ui.theme.BgDark
import com.example.nihongomaster.ui.theme.BorderCard
import com.example.nihongomaster.ui.theme.CrimsonPrimary
import com.example.nihongomaster.ui.theme.EmeraldSuccess
import com.example.nihongomaster.ui.theme.GoldAccent
import com.example.nihongomaster.ui.theme.SurfaceCard
import com.example.nihongomaster.ui.theme.TextPrimary
import com.example.nihongomaster.ui.theme.TextSecondary

@Composable
fun KanaDetailDialog(
    item: KanaItem,
    isMastered: Boolean,
    onToggleMastered: () -> Unit,
    onSpeak: (String) -> Unit,
    onDismiss: () -> Unit
){
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceCard),
            border = BorderStroke(1.dp, if (isMastered) EmeraldSuccess else BorderCard)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Carácter grande en recuadro
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(BgDark)
                        .border(
                            1.dp,
                            if (isMastered) EmeraldSuccess else BorderCard,
                            RoundedCornerShape(20.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item.character,
                        color = TextPrimary,
                        fontSize = 54.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                // Lectura Romaji en dorado
                Text(
                    text = item.romaji,
                    color = GoldAccent,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(16.dp))
                // Detalles igual que en tu modal web
                InfoRow(label = "Categoría", value = "${item.type.title} (${item.group.label})")
                Spacer(modifier = Modifier.height(8.dp))
                InfoRow(label = "Fila", value = item.rowName)
                Spacer(modifier = Modifier.height(8.dp))
                InfoRow(label = "Romanización", value = item.romaji)
                Spacer(modifier = Modifier.height(18.dp))
                // Botón para escuchar pronunciación japonesa real
                OutlinedButton(
                    onClick = { onSpeak(item.character) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, BorderCard),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary)
                ) {
                    Text("🔊 Escuchar pronunciación", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
                Spacer(modifier = Modifier.height(10.dp))
                // Botón "⭐ Marcar como dominado" / "✓ Dominado"
                Button(
                    onClick = onToggleMastered,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isMastered) EmeraldSuccess else CrimsonPrimary
                    )
                ) {
                    Text(
                        text = if (isMastered) "✓ Dominado" else "⭐ Marcar como dominado",
                        color = if (isMastered) BgDark else TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                TextButton(onClick = onDismiss) {
                    Text("Cerrar", color = TextSecondary)
                }
            }
        }
    } 
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(BgDark)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = TextSecondary, fontSize = 13.sp)
        Text(text = value, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
    }
}