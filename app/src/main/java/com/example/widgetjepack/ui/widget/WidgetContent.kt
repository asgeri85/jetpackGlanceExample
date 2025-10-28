package com.example.widgetjepack.ui.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun WidgetContent() {
    val currentTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
    val currentDate = SimpleDateFormat("dd MMMM yyyy", Locale("en")).format(Date())

    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(color = Color.Red)
            .padding(16.dp)
            .cornerRadius(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = currentTime,
            style = TextStyle(
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
            )
        )

        Spacer(modifier = GlanceModifier.height(8.dp))

        Text(
            text = currentDate,
            style = TextStyle(
                fontSize = 16.sp,
            )
        )

        Spacer(modifier = GlanceModifier.height(16.dp))

        Text(
            text = "Fist Widget Test",
            style = TextStyle(
                fontSize = 16.sp,
            )
        )

    }
}