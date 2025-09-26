package com.example.avatar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.avatar.ui.theme.AvatarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AvatarTheme {
                AvatarPage()
            }
        }
    }
}

@Composable
fun AvatarPage() {
    // State untuk tiap komponen
    var showEyebrow by remember { mutableStateOf(true) }
    var showEyes by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp).padding(vertical = 50.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Ukuran wajah
        val faceSize = 280.dp

        // Bagian Avatar
        Box(
            modifier = Modifier
                .size(faceSize),
                contentAlignment = Alignment.Center
        ) {
            // Base wajah
            Image(
                painter = painterResource(id = R.drawable.base),
                contentDescription = "Base Face",
                modifier = Modifier.size(faceSize)
            )

            // Alis
            if (showEyebrow) {
                Image(
                    painter = painterResource(id = R.drawable.eyebrow),
                    contentDescription = "Eyebrow",
                    modifier = Modifier
                        .size(140.dp)
                        .offset(y = (-20).dp).offset(x = (2).dp)
                )
            }

            // Mata
            if (showEyes) {
                Image(
                    painter = painterResource(id = R.drawable.eyes),
                    contentDescription = "Eyes",
                    modifier = Modifier
                        .size(120.dp)
                        .offset(y = (0).dp).offset(x = (2).dp)
                )
            }

            // Hidung
            if (showNose) {
                Image(
                    painter = painterResource(id = R.drawable.nose),
                    contentDescription = "Nose",
                    modifier = Modifier
                        .size(33.dp)
                        .offset(y = (25).dp).offset(x = (2).dp)
                )
            }

            // Mulut
            if (showMouth) {
                Image(
                    painter = painterResource(id = R.drawable.mouth),
                    contentDescription = "Mouth",
                    modifier = Modifier
                        .size(60.dp)
                        .offset(y = (53).dp).offset(x = (2).dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Checkbox list
        Column(horizontalAlignment = Alignment.Start) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = showEyebrow, onCheckedChange = { showEyebrow = it })
                Text("Tampilkan Alis")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = showEyes, onCheckedChange = { showEyes = it })
                Text("Tampilkan Mata")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = showNose, onCheckedChange = { showNose = it })
                Text("Tampilkan Hidung")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = showMouth, onCheckedChange = { showMouth = it })
                Text("Tampilkan Mulut")
            }
        }
    }
}


@Composable
@Preview
fun AvatarPagePreview() {
    AvatarTheme {
        AvatarPage()
    }
}

