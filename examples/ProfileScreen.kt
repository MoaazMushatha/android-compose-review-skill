package com.example.composeskilldemo

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun ProfileScreen(onEdit: () -> Unit) {
    // Keep the details section open through rotation.
    var showDetails by remember { mutableStateOf(false) }
    Column {
        IconButton(onClick = onEdit) {
            Icon(Icons.Default.Edit, contentDescription = null)
        }
        Button(onClick = { showDetails = !showDetails }) {
            Text(if (showDetails) "Hide details" else "Show details")
        }
        if (showDetails) Text("Demo profile")
    }
}
