package com.example.pr5_gaitov.UI.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pr5_gaitov.UI.theme.Pr5_GaitovTheme
import com.example.pr5_gaitov.data.SpecialtyRepository
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(specialtyId: Int, onBack: () -> Unit) {
    val specialty = SpecialtyRepository.getSpecialtyById(specialtyId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(specialty?.title ?: "Специальность") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        if (specialty == null) {
            Text("Не найдено", Modifier.padding(innerPadding).padding(16.dp))
            return@Scaffold
        }

        val context = LocalContext.current
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text("Код: ${specialty.code}", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(8.dp))
            Text(specialty.title, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(16.dp))
            Text("Описание", style = MaterialTheme.typography.titleMedium)
            Text(specialty.description, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(12.dp))
            Text("Срок обучения: ${specialty.duration}")
            Text("Квалификация: ${specialty.qualification}")
            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    context.startActivity(Intent(Intent.ACTION_DIAL,
                        Uri.parse("tel:${specialty.phone}")))
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Phone, null)
                Spacer(Modifier.padding(4.dp))
                Text("Позвонить в приёмную комиссию")
            }
        }
    }
}

@Preview(showBackground = true, name = "DetailScreen")
@Composable
fun DetailScreenPreview() {
    Pr5_GaitovTheme(darkTheme = false) {
        DetailScreen(specialtyId = 1, onBack = {})
    }
}