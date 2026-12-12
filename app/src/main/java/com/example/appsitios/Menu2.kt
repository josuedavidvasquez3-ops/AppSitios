package com.example.appsitios

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun menu2(opcion: Int) {
    when (opcion) {
        0 -> inicioHonduras()
        1 -> listaSitios()
        2 -> detallesRoatan()
        else -> informacionPersonal()
    }
}

@Composable
fun inicioHonduras() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "¡Descubre la cultura hondureña!",
            color = Color(0xFF174D64),
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Naturaleza, tradiciones y aventura te esperan.",
            color = Color.DarkGray,
            fontSize = 14.sp
        )
        buscadorVisual()
        Image(
            painter = painterResource(R.drawable.roatan),
            contentDescription = "Paisaje de Honduras",
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp),
            contentScale = ContentScale.Crop
        )
        Text(
            text = "Honduras reúne playas caribeñas, sitios históricos mayas, montañas y paisajes llenos de vida. En Roatán puedes disfrutar de aguas turquesa, arena clara y arrecifes de coral; en Copán, conocer la historia de la civilización maya; y en el Lago de Yojoa, recorrer un entorno de montañas, aves y naturaleza. Esta aplicación reúne algunos de esos lugares para que conozcas la diversidad de Honduras.",
            color = Color.DarkGray,
            fontSize = 13.sp,
            textAlign = TextAlign.Justify
        )
        Text(
            text = "Destinos destacados",
            color = Color(0xFF174D64),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            lugarGaleria(
                imagen = R.drawable.roatan,
                titulo = "Roatán",
                descripcion = "Playas y arrecifes",
                modifier = Modifier.weight(1f)
            )
            lugarGaleria(
                imagen = R.drawable.copan_ruinas,
                titulo = "Copán Ruinas",
                descripcion = "Historia maya",
                modifier = Modifier.weight(1f)
            )
            lugarGaleria(
                imagen = R.drawable.lago_yojoa,
                titulo = "Lago de Yojoa",
                descripcion = "Naturaleza",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun listaSitios() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "SITIOS DE HONDURAS",
            color = Color(0xFF174D64),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Explora algunos de los mejores destinos turísticos del país.",
            color = Color.DarkGray,
            fontSize = 14.sp
        )
        buscadorVisual()
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            lugarGaleria(
                imagen = R.drawable.roatan,
                titulo = "Roatán",
                descripcion = "Islas de la Bahía. Playas de arena clara, aguas turquesa y arrecifes para practicar snorkel.",
                modifier = Modifier.weight(1f)
            )
            lugarGaleria(
                imagen = R.drawable.copan_ruinas,
                titulo = "Copán Ruinas",
                descripcion = "Departamento de Copán",
                modifier = Modifier.weight(1f)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            lugarGaleria(
                imagen = R.drawable.lago_yojoa,
                titulo = "Lago de Yojoa",
                descripcion = "Honduras",
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun detallesRoatan() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "DETALLES",
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFF174D64),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Image(
            painter = painterResource(R.drawable.roatan),
            contentDescription = "Roatán",
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp),
            contentScale = ContentScale.Crop
        )
        Text(
            text = "Roatán",
            color = Color(0xFF174D64),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Text(text = "Islas de la Bahía, Honduras", color = Color(0xFF087BB6), fontSize = 14.sp)
        Text(
            text = "Roatán es una isla del Caribe hondureño famosa por sus playas de arena clara y aguas cristalinas. Sus arrecifes forman parte del Sistema Arrecifal Mesoamericano, uno de los más importantes de la región. En la isla se puede nadar, practicar buceo y conocer comunidades como West End y West Bay.",
            color = Color.DarkGray,
            fontSize = 14.sp
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            // Foto de Axepineda, CC BY-SA 3.0: https://commons.wikimedia.org/wiki/File:Roatan_beach.JPG
            Image(
                painter = painterResource(R.drawable.roatan_detalle_1),
                contentDescription = "Playa de Roatán",
                modifier = Modifier
                    .weight(1f)
                    .height(145.dp),
                contentScale = ContentScale.Crop
            )
            // Foto de Americascities, CC BY-SA 4.0: https://commons.wikimedia.org/wiki/File:Roatan_Honduras.jpg
            Image(
                painter = painterResource(R.drawable.roatan_detalle_2),
                contentDescription = "Bahía de Roatán",
                modifier = Modifier
                    .weight(1f)
                    .height(145.dp),
                contentScale = ContentScale.Crop
            )
        }
        Text(
            text = "Las playas ofrecen espacios para descansar y disfrutar del mar. También se pueden realizar paseos en barco, snorkel y otras actividades acuáticas.",
            color = Color.DarkGray,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
fun informacionPersonal() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.perfil_josue),
            contentDescription = "Foto de Josue David Vasquez Hernandez",
            modifier = Modifier
                .height(150.dp)
                .fillMaxWidth(0.42f),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(18.dp))
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Sobre mí",
                color = Color(0xFF087BB6),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Josue David Vasquez Hernandez",
                color = Color(0xFF174D64),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Estudiante de Ingeniería en Sistemas en la Universidad Cristiana Evangélica Nuevo Milenio (UCENM), Santa Rosa de Copán.",
                color = Color.DarkGray,
                fontSize = 14.sp,
                textAlign = TextAlign.Justify
            )
            Spacer(modifier = Modifier.height(16.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                datoPerfil("Teléfono", "8876-9917")
                datoPerfil("Ubicación", "Santa Rosa de Copán, Honduras")
                datoPerfil("Universidad", "UCENM")
                datoPerfil("Carrera", "Ingeniería en Sistemas")
                datoPerfil("Año", "2026")
            }
        }
    }
}

@Composable
fun datoPerfil(titulo: String, valor: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = titulo,
            modifier = Modifier.weight(0.38f),
            color = Color(0xFF087BB6),
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = valor,
            modifier = Modifier.weight(0.62f),
            color = Color.DarkGray,
            fontSize = 13.sp
        )
    }
}

@Composable
fun buscadorVisual() {
    var textoBuscar by remember { mutableStateOf("") }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = textoBuscar,
            onValueChange = { textoBuscar = it },
            modifier = Modifier.weight(1f),
            singleLine = true,
            placeholder = { Text("Buscar lugar...") },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )
        Button(
            onClick = { },
            modifier = Modifier.height(56.dp)
        ) {
            Text(text = "🔍", fontSize = 18.sp)
        }
    }
}

@Composable
fun lugarGaleria(
    imagen: Int,
    titulo: String,
    descripcion: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        Image(
            painter = painterResource(imagen),
            contentDescription = titulo,
            modifier = Modifier
                .fillMaxWidth()
                .height(92.dp),
            contentScale = ContentScale.Crop
        )
        Text(
            text = titulo,
            modifier = Modifier.padding(top = 4.dp),
            color = Color(0xFF174D64),
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = descripcion,
            color = Color.DarkGray,
            fontSize = 11.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

