package com.example.sentryapp.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sentryapp.ui.theme.SentryAppTheme

@Composable
fun SentryScreen(
    innerPadding: PaddingValues,
    onSpinClick: (String) -> Unit = { },
    onDisconnect: () -> Unit = {  },
    onConnect: () -> Boolean = { false },
    estado: Int = 0
){
    val colors = MaterialTheme.colorScheme
    var isOn by remember {
        mutableStateOf(false)
    }
    var isConnected by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8CBD6)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier
                .padding(top = 30.dp),
            text = "Sentry",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Detector de movimiento",
            color = Color.DarkGray.copy(alpha = 0.8f)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Column(
                modifier = Modifier
                    .padding(top = 20.dp)
                    .size(200.dp)
                    .clip(CircleShape)
                    .background(if(isOn) Color.Red else Color.Gray),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

            }
        }
        Text(
            modifier = Modifier
                .padding(top = 10.dp),
            text = "LED rojo",
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .padding(top = 10.dp)
                .shadow(
                    elevation = 5.dp,
                    shape = RoundedCornerShape(20.dp)
                )
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .padding(horizontal = 15.dp, vertical = 20.dp)
        ) {

            Column {

                Text(
                    text = "Estado:"
                )

                Text(
                    text =
                        if (isOn && estado == 1)
                            "MOVIMIENTO DETECTADO"
                        else
                            "Sin movimiento",

                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,

                    color =
                        if (isOn && estado == 1)
                            Color.Red
                        else
                            Color(0xFF029A02)
                )
            }
        }
        Button(
            modifier = Modifier
                .padding(top = 30.dp)
                .size(width = 200.dp, height = 50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if(isOn) Color(0xFFBC192F) else Color(0xFF113A69),
            )
,
            onClick = {
                isOn = !isOn
                if (isOn) onSpinClick("1") else onSpinClick("0")
            }
        ){
            Text(
                text = if(isOn) "Desactivar" else "Activar alarma",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            modifier = Modifier
                .padding(top = 60.dp),
            text = if(isConnected) "Conectado" else "Desconectado",
        )
        Button(
            modifier = Modifier
                .padding(top = 30.dp),
            onClick = {
                if (isConnected) {
                    onDisconnect()
                } else {
                    onConnect()
                }
                isConnected = !isConnected
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = if(isConnected) Color.Black else Color.White,
                contentColor = if(isConnected) Color.White else Color.Black
            )
        ){
            Text(
                text = if(isConnected) "Desconectar" else "Conectar",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun SentScreenPreview(){
    SentryAppTheme{
        SentryScreen(innerPadding = PaddingValues())
    }
}