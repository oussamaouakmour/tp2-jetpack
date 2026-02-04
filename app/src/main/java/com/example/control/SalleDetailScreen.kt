package com.example.control



import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalleDetailScreen(
    viewModel: SalleViewModel,
    salle: Salle?,
    onBack: () -> Unit
) {
    var numero by remember { mutableStateOf(salle?.numero?.toString() ?: "") }
    var taille by remember { mutableStateOf(salle?.taille?.toString() ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (salle == null) "Ajouter une salle" else "Modifier la salle") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    OutlinedTextField(
                        value = numero,
                        onValueChange = { numero = it },
                        label = { Text("Numéro de salle") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = taille,
                        onValueChange = { taille = it },
                        label = { Text("Taille (places)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            val num = numero.toIntOrNull()
                            val tai = taille.toIntOrNull()

                            if (num != null && tai != null) {
                                if (salle == null) {
                                    viewModel.ajouterSalle(num, tai)
                                } else {
                                    viewModel.modifierSalle(salle.id, num, tai)
                                }
                                onBack()
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = numero.isNotBlank() && taille.isNotBlank()
                    ) {
                        Text(if (salle == null) "Ajouter" else "Modifier")
                    }
                }
            }
        }
    }
}