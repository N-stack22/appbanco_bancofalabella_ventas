package com.example.bancofalabellaventas.viewmodel

import androidx.lifecycle.ViewModel
import com.example.bancofalabellaventas.model.ClienteCartera
import com.example.bancofalabellaventas.model.Oficial
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CarteraUiState(
    val oficial: Oficial,
    val fecha: String,
    val clientes: List<ClienteCartera>
)

class CarteraViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        CarteraUiState(
            oficial = Oficial(
                codigo = "OF001",
                nombre = "Nathalie Rodriguez",
                cargo = "Oficial de Crédito"
            ),
            fecha = "15/05/2026",
            clientes = listOf(
                ClienteCartera(
                    nombre = "María Quispe",
                    dni = "74859621",
                    tipoGestion = "Renovación",
                    estado = "Pendiente",
                    direccion = "Av. Ferrocarril 1250"
                ),
                ClienteCartera(
                    nombre = "José Huamán",
                    dni = "70584219",
                    tipoGestion = "Nuevo crédito",
                    estado = "Pendiente",
                    direccion = "Jr. Lima 430"
                ),
                ClienteCartera(
                    nombre = "Ana Torres",
                    dni = "73215984",
                    tipoGestion = "Cobranza",
                    estado = "Visitado",
                    direccion = "Av. Real 890"
                ),
                ClienteCartera(
                    nombre = "Luis Ramos",
                    dni = "76124583",
                    tipoGestion = "Renovación",
                    estado = "Pendiente",
                    direccion = "Jr. Arequipa 212"
                ),
                ClienteCartera(
                    nombre = "Carmen Flores",
                    dni = "70984562",
                    tipoGestion = "Nuevo crédito",
                    estado = "Pendiente",
                    direccion = "Av. Giráldez 560"
                )
            )
        )
    )

    val uiState: StateFlow<CarteraUiState> = _uiState.asStateFlow()
}