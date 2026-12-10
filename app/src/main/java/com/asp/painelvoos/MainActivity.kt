package com.asp.painelvoos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { FlightBoardApp() } }
    }
}

@Composable
fun FlightBoardApp() {
    var airport by remember { mutableStateOf(AirportCode.SJP) }
    var mode by remember { mutableStateOf(BoardMode.DEPARTURES) }
    val rows = remember(airport, mode) {
        FlightRepository.sampleFlights().filter { it.airport == airport && it.mode == mode }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_sjp_latam),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(listOf(Color(0x660B1726), Color(0xE60B1726)))
                )
        )
        Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                AirportCode.entries.forEach { item ->
                    FilterChip(
                        selected = item == airport,
                        onClick = { airport = item },
                        label = { Text(item.label, fontSize = 11.sp) }
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xCC1E73BE), RoundedCornerShape(8.dp))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${airport.name} / ${mode.title}",
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    BoardMode.entries.forEach { m ->
                        Text(
                            text = m.title,
                            color = if (m == mode) Color(0xFFF4E842) else Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { mode = m }
                        )
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xD91B2634), RoundedCornerShape(10.dp))
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(rows) { f ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0x882B3A4D), RoundedCornerShape(6.dp))
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${f.flightNo}  ${f.airline}  ${f.place}",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "${f.time}  P${f.gate}  ${f.status}",
                            color = Color(0xFFF4E842),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
