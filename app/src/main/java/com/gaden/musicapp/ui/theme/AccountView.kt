package com.gaden.musicapp.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.Colors
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.gaden.musicapp.R

@Composable
fun AccountView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceBetween,
//        ) {
//            Row {
//                Icon(
//                    modifier = Modifier.padding(end = 8.dp),
//                    imageVector = Icons.Default.AccountCircle,
//                    contentDescription = "Account",
//                )
//                Column() {
//                    Text("Thanh Tan")
//                    Text("@thanhtan273")
//                }
//            }
//            IconButton(
//                onClick = {}
//            ) {
//                Icon(
//                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
//                    contentDescription = "Next"
//                )
//            }
//        }
        OptionItem(
            icon = {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Account",
                )
            },
            content = {
                Column() {
                    Text("Thanh Tan")
                    Text("@thanhtan273")
                }
            },
            onClick = {}
        )
//        Row(
//            modifier = Modifier
//                .fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceBetween,
//        ) {
//            Row {
//                Icon(
//                    painter = painterResource(
//                        R.drawable.ic_outline_music_note_2_24
//                    ),
//                    contentDescription = "My music",
//                    modifier = Modifier.padding(end = 8.dp)
//                )
//                Text("My music")
//            }
//        }
        OptionItem(
            icon = {
                Icon(
                    painter = painterResource(
                        R.drawable.ic_outline_music_note_2_24
                    ),
                    contentDescription = "My music",
                )
            },
            content = {
                Text("My music")
            },
            onClick = {}
        )
    }
}

@Composable
fun OptionItem(
    content: @Composable () -> Unit,
    icon: @Composable () -> Unit,
    onClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .padding(vertical = 0.dp)
//            .background(Color.Gray)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                icon.invoke()
                Spacer( modifier = Modifier.width(8.dp) )
                content.invoke()
            }
            IconButton(
                onClick
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Next"
                )
            }
        }
        HorizontalDivider(
            modifier = Modifier.padding(0.dp)
        )
    }
}