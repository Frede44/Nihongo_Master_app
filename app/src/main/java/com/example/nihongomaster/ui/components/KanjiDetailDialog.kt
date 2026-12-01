package com.example.nihongomaster.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.nihongomaster.model.KanjiItem
import com.example.nihongomaster.ui.theme.*


@Composable
fun KanjiDetailDialog(
    item: KanjiItem,
    isMastered: Boolean,
    onToggleMastered: () -> Unit,
    onSpeak: (String) -> Unit,
    onDismiss: () -> Unit
) {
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
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(BgDark)
                        .border(
                            1.dp,
                            if (isMastered) EmeraldSuccess else GoldAccent.copy(alpha = 0.5f),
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
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = item.meaning,
                    color = GoldAccent,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                DetailBox(label = "Categoría", value = item.category.label)
                Spacer(modifier = Modifier.height(8.dp))
                DetailBox(label = "On'yomi (lectura china)", value = item.onyomi)
                Spacer(modifier = Modifier.height(8.dp))
                DetailBox(label = "Kun'yomi (lectura japonesa)", value = item.kunyomi)
                Spacer(modifier = Modifier.height(8.dp))
                DetailBox(label = "Ejemplo", value = item.example)
                Spacer(modifier = Modifier.height(18.dp))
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
                Spacer(modifier = Modifier.height(6.dp))
                TextButton(onClick = onDismiss) {
                    Text("Cerrar", color = TextSecondary)
                }
            }
        }
    }
}
@Composable
private fun DetailBox(label: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(BgDark)
            .padding(horizontal = 14.dp, vertical = 10.dp)
    ) {
        Text(text = label, color = TextSecondary, fontSize = 11.sp)
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = value, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
    }
}