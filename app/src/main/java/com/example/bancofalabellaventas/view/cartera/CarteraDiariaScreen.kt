package com.example.bancofalabellaventas.view.cartera

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bancofalabellaventas.R
import com.example.bancofalabellaventas.model.ClienteCartera
import com.example.bancofalabellaventas.ui.theme.AmarilloBanco
import com.example.bancofalabellaventas.ui.theme.AzulEstado
import com.example.bancofalabellaventas.ui.theme.Blanco
import com.example.bancofalabellaventas.ui.theme.FondoCard
import com.example.bancofalabellaventas.ui.theme.FondoOscuro
import com.example.bancofalabellaventas.ui.theme.RojoBanco
import com.example.bancofalabellaventas.ui.theme.TextoPrincipal
import com.example.bancofalabellaventas.ui.theme.TextoSecundario
import com.example.bancofalabellaventas.ui.theme.VerdeFalabella
import com.example.bancofalabellaventas.ui.theme.VerdeOscuro
import com.example.bancofalabellaventas.viewmodel.CarteraViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarteraDiariaScreen(
    onLogout: () -> Unit,
    viewModel: CarteraViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    val totalVisitas = uiState.clientes.size
    val visitados = uiState.clientes.count {
        it.estado.equals("Visitado", ignoreCase = true)
    }
    val pendientes = uiState.clientes.count {
        it.estado.equals("Pendiente", ignoreCase = true)
    }
    val renovaciones = uiState.clientes.count {
        it.tipoGestion.equals("Renovación", ignoreCase = true)
    }
    val nuevosCreditos = uiState.clientes.count {
        it.tipoGestion.equals("Nuevo crédito", ignoreCase = true)
    }
    val avance = if (totalVisitas > 0) {
        visitados.toFloat() / totalVisitas.toFloat()
    } else {
        0f
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Panel de ventas",
                            color = Blanco,
                            fontWeight = FontWeight.Bold,
                            fontSize = 19.sp
                        )
                        Text(
                            text = "Banco Falabella",
                            color = Blanco.copy(alpha = 0.78f),
                            fontSize = 12.sp
                        )
                    }
                },
                actions = {
                    TextButton(onClick = onLogout) {
                        Text(
                            text = "Salir",
                            color = Blanco,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = FondoOscuro
                )
            )
        },
        containerColor = FondoOscuro
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            FondoOscuro,
                            Color(0xFF0B1D14),
                            Color(0xFF07130D)
                        )
                    )
                )
                .padding(paddingValues),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                HeaderCorporativo(
                    nombre = uiState.oficial.nombre,
                    cargo = uiState.oficial.cargo,
                    codigo = uiState.oficial.codigo,
                    fecha = uiState.fecha
                )
            }

            item {
                ResumenGeneralCard(
                    total = totalVisitas,
                    visitados = visitados,
                    pendientes = pendientes,
                    avance = avance
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MiniMetricCard(
                        modifier = Modifier.weight(1f),
                        titulo = "Renovaciones",
                        valor = renovaciones.toString(),
                        descripcion = "Clientes activos",
                        color = VerdeFalabella
                    )

                    MiniMetricCard(
                        modifier = Modifier.weight(1f),
                        titulo = "Nuevos",
                        valor = nuevosCreditos.toString(),
                        descripcion = "Prospectos",
                        color = AzulEstado
                    )
                }
            }

            item {
                SectionHeader(
                    titulo = "Cartera asignada",
                    subtitulo = "$totalVisitas visitas programadas para hoy"
                )
            }

            items(uiState.clientes) { cliente ->
                ClienteProfesionalCard(cliente = cliente)
            }

            item {
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun HeaderCorporativo(
    nombre: String,
    cargo: String,
    codigo: String,
    fecha: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = FondoCard.copy(alpha = 0.96f)
        ),
        border = BorderStroke(
            width = 1.dp,
            color = Blanco.copy(alpha = 0.08f)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    modifier = Modifier
                        .width(112.dp)
                        .height(48.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Blanco
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.logo_banco_falabella),
                            contentDescription = "Logo Banco Falabella",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Fuerza de Ventas",
                        color = TextoPrincipal,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Text(
                        text = "Gestión diaria de clientes",
                        color = TextoSecundario,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(58.dp)
                        .height(58.dp)
                        .clip(CircleShape)
                        .background(VerdeFalabella),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = obtenerIniciales(nombre),
                        color = Blanco,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = nombre,
                        color = TextoPrincipal,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = cargo,
                        color = TextoSecundario,
                        fontSize = 13.sp
                    )

                    Text(
                        text = "Código: $codigo",
                        color = TextoSecundario,
                        fontSize = 13.sp
                    )
                }

                Surface(
                    color = VerdeFalabella.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50.dp),
                    border = BorderStroke(
                        width = 1.dp,
                        color = VerdeFalabella.copy(alpha = 0.45f)
                    )
                ) {
                    Text(
                        text = fecha,
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 7.dp
                        ),
                        color = VerdeFalabella,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun ResumenGeneralCard(
    total: Int,
    visitados: Int,
    pendientes: Int,
    avance: Float
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = VerdeFalabella
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(22.dp)
        ) {
            Text(
                text = "Resumen operativo",
                color = Blanco,
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = "Avance de visitas programadas",
                color = Blanco.copy(alpha = 0.82f),
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IndicadorResumen(
                    titulo = "Total",
                    valor = total.toString()
                )

                IndicadorResumen(
                    titulo = "Visitados",
                    valor = visitados.toString()
                )

                IndicadorResumen(
                    titulo = "Pendientes",
                    valor = pendientes.toString()
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            LinearProgressIndicator(
                progress = { avance },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(9.dp)
                    .clip(RoundedCornerShape(50.dp)),
                color = Blanco,
                trackColor = Blanco.copy(alpha = 0.25f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${(avance * 100).toInt()}% de avance del día",
                color = Blanco.copy(alpha = 0.9f),
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun IndicadorResumen(
    titulo: String,
    valor: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = valor,
            color = Blanco,
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Text(
            text = titulo,
            color = Blanco.copy(alpha = 0.82f),
            fontSize = 12.sp
        )
    }
}

@Composable
private fun MiniMetricCard(
    modifier: Modifier = Modifier,
    titulo: String,
    valor: String,
    descripcion: String,
    color: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = FondoCard.copy(alpha = 0.96f)
        ),
        border = BorderStroke(
            width = 1.dp,
            color = Blanco.copy(alpha = 0.08f)
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Surface(
                color = color.copy(alpha = 0.18f),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text(
                    text = titulo,
                    modifier = Modifier.padding(
                        horizontal = 10.dp,
                        vertical = 5.dp
                    ),
                    color = color,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = valor,
                color = TextoPrincipal,
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = descripcion,
                color = TextoSecundario,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun SectionHeader(
    titulo: String,
    subtitulo: String
) {
    Column {
        Text(
            text = titulo,
            color = TextoPrincipal,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Text(
            text = subtitulo,
            color = TextoSecundario,
            fontSize = 13.sp
        )
    }
}

@Composable
private fun ClienteProfesionalCard(
    cliente: ClienteCartera
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = FondoCard.copy(alpha = 0.96f)
        ),
        border = BorderStroke(
            width = 1.dp,
            color = Blanco.copy(alpha = 0.08f)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(50.dp)
                        .height(50.dp)
                        .clip(CircleShape)
                        .background(colorPorGestion(cliente.tipoGestion)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = cliente.nombre.take(1).uppercase(),
                        color = Blanco,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = cliente.nombre,
                        color = TextoPrincipal,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Text(
                        text = "DNI ${cliente.dni}",
                        color = TextoSecundario,
                        fontSize = 13.sp
                    )
                }

                EstadoChip(estado = cliente.estado)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                InfoTag(
                    modifier = Modifier.weight(1f),
                    titulo = "Gestión",
                    valor = cliente.tipoGestion
                )

                InfoTag(
                    modifier = Modifier.weight(1f),
                    titulo = "Prioridad",
                    valor = prioridadPorGestion(cliente.tipoGestion)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Dirección",
                color = TextoSecundario,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = cliente.direccion,
                color = TextoPrincipal,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun InfoTag(
    modifier: Modifier = Modifier,
    titulo: String,
    valor: String
) {
    Surface(
        modifier = modifier,
        color = Color(0xFF111827),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            width = 1.dp,
            color = Blanco.copy(alpha = 0.07f)
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = titulo,
                color = TextoSecundario,
                fontSize = 11.sp
            )

            Text(
                text = valor,
                color = TextoPrincipal,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun EstadoChip(
    estado: String
) {
    val visitado = estado.equals("Visitado", ignoreCase = true)

    val color = if (visitado) {
        VerdeFalabella
    } else {
        AmarilloBanco
    }

    val textColor = if (visitado) {
        Blanco
    } else {
        Color(0xFF1F2933)
    }

    Surface(
        color = color,
        shape = RoundedCornerShape(50.dp)
    ) {
        Text(
            text = estado,
            modifier = Modifier.padding(
                horizontal = 11.dp,
                vertical = 6.dp
            ),
            color = textColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

private fun colorPorGestion(
    tipoGestion: String
): Color {
    return when (tipoGestion.lowercase()) {
        "renovación" -> VerdeFalabella
        "nuevo crédito" -> AzulEstado
        "cobranza" -> RojoBanco
        else -> VerdeOscuro
    }
}

private fun prioridadPorGestion(
    tipoGestion: String
): String {
    return when (tipoGestion.lowercase()) {
        "renovación" -> "Alta"
        "nuevo crédito" -> "Media"
        "cobranza" -> "Crítica"
        else -> "Normal"
    }
}

private fun obtenerIniciales(
    nombre: String
): String {
    val partes = nombre.trim().split(" ")

    return if (partes.size >= 2) {
        "${partes[0].take(1)}${partes[1].take(1)}".uppercase()
    } else {
        nombre.take(2).uppercase()
    }
}