package com.sonypanel.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF080D16)
private val Panel = Color(0xFF151F30)
private val Muted = Color(0xFF9EACC1)
private val Mint = Color(0xFF76E0B2)
private val Blue = Color(0xFF79B9FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SonyBudsApp() }
    }
}

@Composable
fun SonyBudsApp() {
    var popupVisible by remember { mutableStateOf(true) }
    var demoMode by remember { mutableStateOf(true) }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Night, surface = Panel, primary = Mint,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Night) {
            Box(Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color(0xFF101D31), Night, Color(0xFF080B12)))
            )) {
                Column(
                    Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()
                        .padding(horizontal = 22.dp, vertical = 18.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(42.dp).background(Color(0xFF1E3850), CircleShape), contentAlignment = Alignment.Center) {
                            Text("S", color = Blue, fontWeight = FontWeight.Black, fontSize = 23.sp)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("SONY BUDS", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                            Text("Panel", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.weight(1f))
                        DemoPill()
                    }
                    Spacer(Modifier.height(30.dp))
                    Text("YOUR AUDIO,", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("at a glance.", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    Text("A clean battery panel for your\nSony WF-1000XM5.", color = Muted, fontSize = 15.sp, lineHeight = 22.sp)
                    Spacer(Modifier.height(26.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("CONNECTION PREVIEW", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                            Text("Earbuds status card", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Switch(checked = popupVisible, onCheckedChange = { popupVisible = it })
                    }
                    AnimatedVisibility(visible = popupVisible) {
                        EarbudsCard(demoMode)
                    }
                    if (!popupVisible) {
                        Box(Modifier.fillMaxWidth().height(170.dp).border(1.dp, Color(0xFF29384B), RoundedCornerShape(24.dp)), contentAlignment = Alignment.Center) {
                            Text("Panel hidden · turn the switch on to preview", color = Muted, textAlign = TextAlign.Center)
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("DEMO DATA", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                            Text("Illustrative values · not read from headset", color = Muted, fontSize = 11.sp)
                        }
                        Switch(checked = demoMode, onCheckedChange = { demoMode = it })
                    }
                    Spacer(Modifier.weight(1f))
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(7.dp).background(Mint, CircleShape))
                        Spacer(Modifier.width(8.dp))
                        Text("Visual prototype", color = Muted, fontSize = 12.sp)
                        Spacer(Modifier.weight(1f))
                        Text("v0.2.0", color = Muted, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun DemoPill() {
    Row(Modifier.background(Color(0xFF263B38), CircleShape).padding(horizontal = 11.dp, vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(6.dp).background(Mint, CircleShape))
        Spacer(Modifier.width(6.dp))
        Text("PREVIEW", color = Mint, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
    }
}

@Composable
fun EarbudsCard(demoMode: Boolean) {
    val transition = rememberInfiniteTransition(label = "glow")
    val pulse by transition.animateFloat(
        initialValue = 0.72f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1300), RepeatMode.Reverse),
        label = "pulse"
    )
    Column(
        Modifier.fillMaxWidth()
            .border(1.dp, Color(0xFF33465F), RoundedCornerShape(28.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF1D3047), Color(0xFF111B2B))), RoundedCornerShape(28.dp))
            .padding(19.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(44.dp).background(Color(0xFF29435B), CircleShape), contentAlignment = Alignment.Center) {
                Text("♫", color = Blue, fontSize = 24.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("SONY", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Text("WF-1000XM5", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text("Connected · sample state", color = Mint, fontSize = 11.sp)
            }
            Box(Modifier.size(9.dp).scale(pulse).alpha(pulse).background(Mint, CircleShape))
        }
        Spacer(Modifier.height(23.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
            BatteryTile("LEFT", if (demoMode) "96%" else "—", if (demoMode) 0.96f else 0f, Modifier.weight(1f))
            BatteryTile("CASE", "—", 0f, Modifier.weight(1f), unknown = true)
            BatteryTile("RIGHT", if (demoMode) "94%" else "—", if (demoMode) 0.94f else 0f, Modifier.weight(1f))
        }
        Spacer(Modifier.height(15.dp))
        Text("Case level unavailable in this preview", color = Muted, fontSize = 10.sp)
    }
}

@Composable
fun BatteryTile(label: String, value: String, fraction: Float, modifier: Modifier = Modifier, unknown: Boolean = false) {
    Column(
        modifier.background(Color(0xFF26364B), RoundedCornerShape(18.dp)).padding(horizontal = 9.dp, vertical = 15.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(label, color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Spacer(Modifier.height(7.dp))
        Text(value, color = if (unknown) Muted else Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        LinearProgressIndicator(
            progress = { fraction }, modifier = Modifier.fillMaxWidth().height(4.dp),
            color = Mint, trackColor = Color(0xFF42516A)
        )
    }
}
