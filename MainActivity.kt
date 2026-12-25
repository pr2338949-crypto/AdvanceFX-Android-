package com.advancefx.editor

import android.content.Intent
import android.net.Uri
import org.json.JSONObject
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val bg = Color(0xFF090B13)
private val panel = Color(0xFF151A29)
private val purple = Color(0xFF886BFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AdvanceFxApp() }
    }
}

@Composable
fun AdvanceFxApp() {
    val context = androidx.compose.ui.platform.LocalContext.current
    var mediaUri by remember { mutableStateOf<Uri?>(null) }
    var mediaName by remember { mutableStateOf("No media imported") }
    var title by remember { mutableStateOf("ADVANCE FX") }
    var material by remember { mutableStateOf("CHROME") }
    var selected by remember { mutableStateOf("3D Text") }
    var scale by remember { mutableFloatStateOf(1f) }
    var glow by remember { mutableStateOf(true) }
    var blur by remember { mutableStateOf(false) }
    var vignette by remember { mutableStateOf(true) }
    var status by remember { mutableStateOf("Project ready · 1920 × 1080") }
    var presetName by remember { mutableStateOf("No preset imported") }
    val presetPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try {
                val raw = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() } ?: error("Cannot read preset")
                val json = JSONObject(raw)
                title = json.optString("text", title)
                material = json.optString("material", material).uppercase()
                scale = json.optDouble("scale", scale.toDouble()).toFloat().coerceIn(.5f, 1.6f)
                glow = json.optBoolean("glow", glow)
                blur = json.optBoolean("blur", blur)
                vignette = json.optBoolean("vignette", vignette)
                presetName = json.optString("name", "Imported AFX preset")
                status = "Preset applied: $presetName"
            } catch (e: Exception) {
                status = "Preset import failed: use a valid .afxpreset or JSON file"
            }
        }
    }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            mediaUri = uri
            mediaName = uri.lastPathSegment ?: "Imported media"
            status = "Media imported"
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = bg, surface = panel, primary = purple,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Column(Modifier.fillMaxSize().background(bg).padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text("ADVANCE FX", fontSize = 24.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                    Text("CINEMATIC EDITING STUDIO", fontSize = 10.sp, color = Color.LightGray, letterSpacing = 1.5.sp)
                }
                Text("BETA 0.1", color = Color(0xFF71D6A0), fontSize = 11.sp)
            }
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(onClick = { picker.launch(arrayOf("video/*", "image/*", "audio/*")) }, modifier = Modifier.weight(1f)) { Text("＋ Import Media") }
                OutlinedButton(onClick = { selected = "3D Text"; status = "3D text layer selected" }, modifier = Modifier.weight(1f)) { Text("＋ Text") }
            }
            OutlinedButton(onClick = { presetPicker.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }, modifier = Modifier.fillMaxWidth()) {
                Text("⇧ Import Preset  ·  $presetName")
            }
            Spacer(Modifier.height(12.dp))
            Box(
                Modifier.fillMaxWidth().weight(1f).background(
                    Brush.linearGradient(listOf(Color(0xFF202B47), Color(0xFF080A12))),
                    RoundedCornerShape(14.dp)
                ).border(1.dp, Color(0xFF343B54), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(18.dp)) {
                    Text(title.ifBlank { "YOUR TITLE" }, fontSize = (26 * scale).sp, fontWeight = FontWeight.Black,
                        color = when(material) { "GOLD" -> Color(0xFFFFD36B); "GLASS" -> Color(0xFFB9E9FF); "NEON" -> Color(0xFFBCA6FF); else -> Color(0xFFE7EDF8) },
                        letterSpacing = 2.sp)
                    Text(if (mediaUri == null) "PREVIEW CANVAS" else "MEDIA ADDED: $mediaName", color = Color.LightGray, fontSize = 10.sp)
                    if (glow) Text("✦ GLOW ENABLED", color = Color(0xFFB9A8FF), fontSize = 10.sp)
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(status, color = Color.LightGray, fontSize = 11.sp)
            Spacer(Modifier.height(12.dp))
            Text("TIMELINE  ·  00:00 — 00:15", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Spacer(Modifier.height(8.dp))
            listOf("VIDEO / IMAGE" to mediaName, "TEXT / GRAPHICS" to title, "AUDIO" to "Add audio in next build").forEach { (track, item) ->
                Row(Modifier.fillMaxWidth().padding(vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(track, modifier = Modifier.width(112.dp), fontSize = 9.sp, color = Color.LightGray)
                    Box(Modifier.weight(1f).height(30.dp).background(Color(0xFF25213D), RoundedCornerShape(6.dp)).border(1.dp, Color(0xFF57458D), RoundedCornerShape(6.dp)).padding(horizontal = 8.dp), contentAlignment = Alignment.CenterStart) {
                        Text(item.take(24), fontSize = 10.sp, color = Color.White)
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            Text("LAYER PROPERTIES", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Spacer(Modifier.height(6.dp))
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("3D Text") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                listOf("CHROME", "GOLD", "GLASS", "NEON").forEach { m ->
                    FilterChip(selected = material == m, onClick = { material = m }, label = { Text(m, fontSize = 9.sp) })
                }
            }
            Text("Text scale", fontSize = 11.sp)
            Slider(value = scale, onValueChange = { scale = it }, valueRange = .5f..1.6f)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Glow", modifier = Modifier.weight(1f))
                Switch(checked = glow, onCheckedChange = { glow = it })
                Text("Blur", modifier = Modifier.weight(1f))
                Switch(checked = blur, onCheckedChange = { blur = it })
                Text("Vignette", modifier = Modifier.weight(1f))
                Switch(checked = vignette, onCheckedChange = { vignette = it })
            }
            Button(onClick = { status = "Export engine is the next development milestone." }, modifier = Modifier.fillMaxWidth()) {
                Text("EXPORT VIDEO  ·  COMING IN NEXT BUILD")
            }
        }
    }
}
