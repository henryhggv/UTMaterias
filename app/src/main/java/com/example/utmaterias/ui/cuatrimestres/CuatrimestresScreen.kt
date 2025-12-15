package com.example.utmaterias.ui.cuatrimestres

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CuatrimestresScreen(onSelect: () -> Unit) {

    Column(modifier = Modifier.padding(16.dp)) {

        Row {
            CuatrimestreItem("1er Cuatrimestre", onSelect)
            Spacer(modifier = Modifier.width(8.dp))
            CuatrimestreItem("2do Cuatrimestre", onSelect)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            CuatrimestreItem("3er Cuatrimestre", onSelect)
            Spacer(modifier = Modifier.width(8.dp))
            CuatrimestreItem("4to Cuatrimestre", onSelect)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            CuatrimestreItem("5to Cuatrimestre", onSelect)
        }
    }
}

@Composable
fun CuatrimestreItem(text: String, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .fillMaxWidth(0.48f)
            .height(120.dp),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text)
        }
    }
}
