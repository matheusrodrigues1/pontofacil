package com.example.pontoapp.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pontoapp.repository.PontoRepository

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repo = PontoRepository(this)
        setContent {
            MaterialTheme {
                val vm = MainViewModel(repo)
                TelaPonto(vm)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaPonto(vm: MainViewModel) {
    val usuarios by vm.usuarios.collectAsState()
    val ultimoPonto by vm.ultimoPonto.collectAsState()

    // Carrega os usuários da API uma única vez
    LaunchedEffect(Unit) {
        vm.carregarUsuarios()
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Ponto Fácil") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Button(
                onClick = { vm.registrarPonto("Entrada") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Marcar Entrada") }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { vm.registrarPonto("Saída") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Marcar Saída") }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { vm.registrarPonto("Volta") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Marcar Volta") }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Usuários da API:",
                style = MaterialTheme.typography.titleMedium
            )

            if (usuarios.isEmpty()) {
                Text("Carregando usuários...")
            } else {
                usuarios.forEach { nome ->
                    Text("- $nome")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (ultimoPonto != null) {
                Divider()
                Spacer(modifier = Modifier.height(8.dp))
                Text("Último ponto registrado:")
                Text("Usuário: ${ultimoPonto!!.usuario}")
                Text("Tipo: ${ultimoPonto!!.tipo}")
                Text("Horário: ${ultimoPonto!!.horario}")
            }
        }
    }
}
