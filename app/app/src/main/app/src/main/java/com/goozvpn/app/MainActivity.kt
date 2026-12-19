
package com.goozvpn.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF081525)
private val Panel = Color(0xFF12243A)
private val Cyan = Color(0xFF42D9D0)
private val Muted = Color(0xFF9BAFC4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GoozVpnScreen()
        }
    }
}

@Composable
fun GoozVpnScreen() {
    var showInfo by remember { mutableStateOf(false) }
    var selectedRegion by remember {
        mutableStateOf("انتخاب سرور")
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Cyan,
            background = Navy,
            surface = Panel,
            onPrimary = Navy
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF102A43),
                            Navy,
                            Color(0xFF050C16)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "GOOZ VPN",
                            fontSize = 23.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            "SECURE • PRIVATE • PREMIUM",
                            fontSize = 10.sp,
                            color = Cyan
                        )
                    }

                    Icon(
                        Icons.Default.Security,
                        contentDescription = null,
                        tint = Cyan
                    )
                }

                Spacer(Modifier.height(38.dp))

                Box(
                    modifier = Modifier
                        .size(190.dp)
                        .border(1.dp, Cyan.copy(alpha = .35f), CircleShape)
                        .padding(12.dp)
                        .border(1.dp, Cyan.copy(alpha = .18f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Security,
                        contentDescription = null,
                        tint = Cyan,
                        modifier = Modifier.size(80.dp)
                    )
                }

                Spacer(Modifier.height(25.dp))

                Text(
                    "اتصال امن و خصوصی",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    "برای شروع، یک سرور انتخاب کنید",
                    color = Muted,
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(25.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Panel
                    ),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Public,
                            contentDescription = null,
                            tint = Cyan
                        )

                        Spacer(Modifier.width(12.dp))

                        Column(Modifier.weight(1f)) {
                            Text("موقعیت سرور", color = Muted)
                            Text(selectedRegion, color = Color.White)
                        }

                        TextButton(
                            onClick = { showInfo = true }
                        ) {
                            Text("انتخاب", color = Cyan)
                        }
                    }
                }

                Spacer(Modifier.height(18.dp))

                Button(
                    onClick = { showInfo = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Cyan
                    )
                ) {
                    Text(
                        "اتصال",
                        color = Navy,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.height(25.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    InfoItem(Icons.Default.Speed, "سرعت", "—")
                    InfoItem(Icons.Default.Security, "وضعیت", "آماده‌سازی")
                    InfoItem(Icons.Default.Public, "سرورها", "به‌زودی")
                }

                Spacer(Modifier.weight(1f))

                Text(
                    "GOOZ VPN • VERSION 1.0.0",
                    color = Muted,
                    fontSize = 10.sp
                )
            }
        }

        if (showInfo) {
            AlertDialog(
                onDismissRequest = { showInfo = false },
                title = { Text("سرور هنوز آماده نیست") },
                text = {
                    Text(
                        "سرویس Gooz VPN هنوز در مرحله راه‌اندازی است."
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = { showInfo = false }
                    ) {
                        Text("متوجه شدم")
                    }
                }
            )
        }
    }
}

@Composable
fun InfoItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = null, tint = Cyan)
        Text(title, color = Muted, fontSize = 10.sp)
        Text(value, color = Color.White, fontSize = 12.sp)
    }
}
