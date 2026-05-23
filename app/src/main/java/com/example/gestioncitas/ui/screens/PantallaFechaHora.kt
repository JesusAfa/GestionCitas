package com.example.gestioncitas.ui.screens

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gestioncitas.viewmodel.CitaViewModel
import java.util.*

import android.widget.Toast

@Composable
fun PantallaFechaHora(
    navController: NavController,
    viewModel: CitaViewModel,
    nombre: String,
    telefono: String
) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    var fecha by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }

    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            fecha = "$dayOfMonth/${month + 1}/$year"
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    val timePickerDialog = TimePickerDialog(
        context,
        { _, hourOfDay, minute ->
            hora = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute)
        },
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        true
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Agendar Cita",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        
        Text(
            text = "Para: $nombre",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        SelectorCard(
            label = "Fecha de la cita",
            value = fecha,
            icon = Icons.Default.CalendarToday,
            onClick = { datePickerDialog.show() }
        )

        Spacer(modifier = Modifier.height(16.dp))

        SelectorCard(
            label = "Hora de la cita",
            value = hora,
            icon = Icons.Default.Schedule,
            onClick = { timePickerDialog.show() }
        )

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = {
                if (fecha.isNotEmpty() && hora.isNotEmpty()) {
                    viewModel.agregarCita(nombre, telefono, fecha, hora)
                    
                    // Mostrar mensaje de éxito
                    Toast.makeText(context, "¡Cita agendada con éxito!", Toast.LENGTH_LONG).show()
                    
                    // Redirigir al inicio (Pantalla 1) y limpiar el historial
                    navController.navigate("pantalla1") {
                        popUpTo("pantalla1") { inclusive = true }
                    }
                }
            },
            enabled = fecha.isNotEmpty() && hora.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Confirmar Cita", style = MaterialTheme.typography.titleMedium)
        }
        
        TextButton(onClick = { navController.popBackStack() }) {
            Text("Regresar")
        }
    }
}

@Composable
fun SelectorCard(
    label: String,
    value: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    OutlinedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = if (value.isEmpty()) "Seleccionar..." else value,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = if (value.isEmpty()) FontWeight.Normal else FontWeight.Bold,
                    color = if (value.isEmpty()) MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f) else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
