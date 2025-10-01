package com.example.avatar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.avatar.ui.theme.AvatarTheme

val MagentaPink = Color(0xFFE30D94)
val LightPinkBackground = Color(0xFFAD789D)
val OrangePeel = Color(0xFFFF9800)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AvatarTheme {
                AvatarScreen()
            }
        }
    }
}

@Composable
fun AvatarScreen() {
    var showBrow by remember { mutableStateOf(true) }
    var showEye by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightPinkBackground),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MagentaPink)
                .padding(16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "Avatar Cewe",
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.face_0004),
                contentDescription = "Base Face",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Fit
            )
            if (showMouth) {
                Image(
                    painter = painterResource(id = R.drawable.face_0000),
                    contentDescription = "Mouth",
                    modifier = Modifier
                        .fillMaxSize(0.25f)
                        .align(Alignment.Center)
                        .offset(y = 97.dp),
                    contentScale = ContentScale.Fit
                )
            }
            if (showBrow) {
                Image(
                    painter = painterResource(id = R.drawable.face_0001),
                    contentDescription = "Brow",
                    modifier = Modifier
                        .fillMaxSize(0.65f)
                        .align(Alignment.Center)
                        .offset(y = -30.dp),
                    contentScale = ContentScale.Fit
                )
            }
            if (showNose) {
                Image(
                    painter = painterResource(id = R.drawable.face_0002),
                    contentDescription = "Nose",
                    modifier = Modifier
                        .fillMaxSize(0.13f)
                        .align(Alignment.Center)
                        .offset(y = 47.dp),
                    contentScale = ContentScale.Fit
                )
            }
            if (showEye) {
                Image(
                    painter = painterResource(id = R.drawable.face_0003),
                    contentDescription = "Eye",
                    modifier = Modifier
                        .fillMaxSize(0.6f)
                        .align(Alignment.Center)
                        .offset(y = 7.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            PartCheckbox(label = "Brow", checked = showBrow, onCheckedChange = { showBrow = it })
            PartCheckbox(label = "Eye", checked = showEye, onCheckedChange = { showEye = it })
            PartCheckbox(label = "Nose", checked = showNose, onCheckedChange = { showNose = it })
            PartCheckbox(label = "Mouth", checked = showMouth, onCheckedChange = { showMouth = it })
        }
    }
}

@Composable
fun PartCheckbox(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = OrangePeel,
                uncheckedColor = OrangePeel
            )
        )
        Text(text = label)
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    AvatarTheme {
        AvatarScreen()
    }
}