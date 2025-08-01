package com.example.treeapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.treeapp.models.Node

@Composable
fun NodeListScreen(
    currentNode: Node,
    onNodeClick: (Node) -> Unit,
    onAddNode: () -> Unit,
    onDeleteNode: (Node) -> Unit
) {
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        Text(
            text = "📂 ${currentNode.name}",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = onAddNode) {
                Text(text = "➕ Add Child")
            }

            Spacer(modifier = Modifier.width(16.dp))

            // لا تحذف الجذر
            if (currentNode.parentId != null) {
                Button(
                    onClick = { onDeleteNode(currentNode) },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("🗑 Delete", color = MaterialTheme.colorScheme.onError)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (currentNode.children.isEmpty()) {
            Text("No children")
        } else {
            currentNode.children.forEach { child ->
                Text(
                    text = "👉 ${child.name}",
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNodeClick(child) }
                        .padding(vertical = 8.dp)
                )
            }
        }
    }
}
