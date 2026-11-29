package com.sonypanel.app

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.content.Intent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    private val requestPermissions = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= 31) requestPermissions.launch(arrayOf(Manifest.permission.BLUETOOTH_CONNECT, Manifest.permission.BLUETOOTH_SCAN))
        setContent { PanelScreen(this) }
    }
}

@Composable
fun PanelScreen(context: Context) {
    var overlayGranted by remember { mutableStateOf(Settings.canDrawOverlays(context)) }
    val cardAlpha by animateFloatAsState(1f, animationSpec = spring(), label = "intro")
    MaterialTheme(colorScheme = darkColorScheme()) {
        Surface(Modifier.fillMaxSize(), color = Color(0xFF080B10)) {
            Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
                Text("SonyBudsPanel", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text("Independent companion for WF-1000XM5", color = Color(0xFF9BA7B8), modifier = Modifier.padding(top = 6.dp, bottom = 28.dp))
                PopupCard(Modifier.alpha(cardAlpha), 96, null, 96)
                Spacer(Modifier.height(20.dp))
                Text("Preview uses illustrative battery values. Real left/right and case readings require validation against the headset and phone Bluetooth stack.", color = Color(0xFF9BA7B8), fontSize = 13.sp)
                Spacer(Modifier.height(24.dp))
                Button(onClick = {
                    if (!Settings.canDrawOverlays(context)) {
                        context.startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION).apply { data = android.net.Uri.parse("package:${context.packageName}") })
                    }
                    overlayGranted = Settings.canDrawOverlays(context)
                }, modifier = Modifier.fillMaxWidth()) { Text(if (overlayGranted) "Overlay permission enabled" else "Allow display over apps") }
            }
        }
    }
}

@Composable
fun PopupCard(modifier: Modifier = Modifier, left: Int?, case: Int?, right: Int?) {
    Column(modifier.fillMaxWidth().background(Color(0xFF171D27), RoundedCornerShape(28.dp)).padding(18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("SONY", color = Color(0xFF9DAFC7), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("WF-1000XM5", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
                Text("Bluetooth connected", color = Color(0xFF9DAFC7), fontSize = 12.sp)
            }
            Text("⌁", color = Color(0xFF78B8FF), fontSize = 30.sp)
        }
        Spacer(Modifier.height(20.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            BatteryTile("LEFT", left, Modifier.weight(1f))
            BatteryTile("CASE", case, Modifier.weight(1f))
            BatteryTile("RIGHT", right, Modifier.weight(1f))
        }
    }
}

@Composable
fun BatteryTile(label: String, value: Int?, modifier: Modifier = Modifier) {
    Column(modifier.background(Color(0xFF252E3B), RoundedCornerShape(20.dp)).padding(vertical = 16.dp, horizontal = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, color = Color(0xFF9DAFC7), fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Text(value?.let { "$it%" } ?: "—", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 8.dp))
        LinearProgressIndicator(progress = { (value ?: 0) / 100f }, color = Color(0xFF65D69A), trackColor = Color(0xFF414B5A), modifier = Modifier.fillMaxWidth())
    }
}
