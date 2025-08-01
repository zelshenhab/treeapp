package com.example.treeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.compose.rememberNavController
import com.example.treeapp.data.TreeRepository
import com.example.treeapp.models.Node
import com.example.treeapp.navigation.NavGraph
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val context = this

        setContent {
            var rootNode by remember {
                mutableStateOf(
                    TreeRepository.loadTree(context) ?: Node(
                        id = UUID.randomUUID().toString(),
                        name = "Root",
                        parentId = null
                    )
                )
            }

            val navController = rememberNavController()

            // ⛑️ استخدم دالة لتحديث وإعادة تحميل الشجرة
            fun updateTree() {
                TreeRepository.saveTree(context, rootNode)
                rootNode = TreeRepository.loadTree(context) ?: rootNode
            }

            NavGraph(
                navController = navController,
                rootNode = rootNode,
                getNodeById = { id -> findNodeById(rootNode, id) },
                onTreeChanged = { updateTree() }
            )
        }
    }
}

// 🔍 للبحث داخل الشجرة
fun findNodeById(current: Node, id: String?): Node? {
    if (current.id == id) return current
    for (child in current.children) {
        val result = findNodeById(child, id)
        if (result != null) return result
    }
    return null
}
